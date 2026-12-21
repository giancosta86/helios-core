package info.gianlucacosta.helios.desktop

import java.awt.Desktop
import java.net.URI
import java.nio.file.{Path, Paths}

/**
  * Desktop utilities
  */
object DesktopUtils {
  /**
    * Invoked when an exception occurs
    */
  type ExceptionCallback =
    (Exception) => Unit

  private val EmptyExceptionCallBack: ExceptionCallback =
    (_: Exception) => {}

  private def runInThread(
                           action: (Desktop) => Unit,
                           exceptionCallback: ExceptionCallback
                         ): Unit = {
    val externalThread = new Thread() {
      override def run(): Unit = {
        try {
          val desktop = Desktop.getDesktop

          if (desktop == null) {
            throw new UnsupportedOperationException("Desktop not available")
          }

          action(desktop)
        } catch {
          case ex: Exception =>
            exceptionCallback(ex)
        }
      }
    }

    externalThread.start()
  }

  /**
    * Opens the given URL in a browser, without freezing the app.
    *
    * @param url               The url to open
    * @param exceptionCallback Callback invoked in case of exception
    */
  def openBrowser(url: String, exceptionCallback: ExceptionCallback = EmptyExceptionCallBack): Unit =
    runInThread(
      desktop =>
        desktop.browse(new URI(url)),
      exceptionCallback
    )

  /**
    * Opens the given file using the user's desktop environment settings, without freezing the app.
    *
    * @param file              The file to open
    * @param exceptionCallback Callback invoked in case of exception
    */
  def openFile(
                file: Path,
                exceptionCallback: ExceptionCallback =
                  EmptyExceptionCallBack
              ): Unit =
    runInThread(
      desktop =>
        desktop.open(file.toFile),
      exceptionCallback
    )

  /**
    * Returns the user's home directory, if available
    *
    * @return Some(user home directory) or None
    */
  def homeDirectory: Option[Path] =
      Option(System.getProperty("user.home"))
        .map(Paths.get(_))
}
