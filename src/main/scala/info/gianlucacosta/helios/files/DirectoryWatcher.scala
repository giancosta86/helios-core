package info.gianlucacosta.helios.files

import java.io.IOException
import java.nio.file.{Files, Path}
import java.time.Duration
import scala.collection.JavaConversions._

abstract class DirectoryWatcher(
                      directory: Path,
                      pollInterval: Duration,
                      filter: Path => Boolean =
                        _ => true
                      ) {
  private var _snapshot: List[Path] =
    Nil

  def snapshot: List[Path] =
    _snapshot

  private val activeLock =
    new Object

  private var _active: Boolean =
    false

  def active: Boolean =
    _active

  def start(): Unit = {
    activeLock.synchronized {
      if (_active) {
        return
      }

      _active =
        true

      activeLock.notifyAll()
    }
  }

  def stop(): Unit = {
    activeLock.synchronized {
      if (!_active) {
        return
      }

      _active =
        false
    }
  }

  private def refreshList(): Unit = {
    val updatedList: List[Path] =
      try {
        Files
          .list(directory)
          .iterator()
          .filter(filter)
          .toList
      } catch {
        case _: IOException =>
          Nil
      }

    if (updatedList != _snapshot) {
      onListChanged(updatedList)

      _snapshot =
        updatedList
    }
  }

  protected def onListChanged(updatedList: List[Path]): Unit

  new Thread {
    setDaemon(true)

    start()

    override def run(): Unit = {
      while (true) {
        activeLock.synchronized {
          while (!_active) {
            activeLock.wait()
          }
        }

        refreshList()

        Thread.sleep(pollInterval.toMillis)
      }
    }
  }
}
