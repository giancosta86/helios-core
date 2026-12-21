package info.gianlucacosta.helios.files

import java.io.IOException
import java.nio.file.{FileVisitResult, Files, Path, SimpleFileVisitor}
import java.nio.file.attribute.BasicFileAttributes

private class DeltreeVisitor extends SimpleFileVisitor[Path] {
  private var _errorsFound =
    false

  def errorsFound: Boolean =
    _errorsFound

  override def visitFile(file: Path, attrs: BasicFileAttributes): FileVisitResult = {
    try {
      Files.delete(file)
      FileVisitResult.CONTINUE
    } catch {
      case _: Exception =>
        _errorsFound =
          true
        FileVisitResult.TERMINATE
    }
  }

  override def postVisitDirectory(dir: Path, exc: IOException): FileVisitResult = {
    try {
      Files.delete(dir)
      FileVisitResult.CONTINUE
    } catch {
      case _: Exception =>
        _errorsFound =
          true
        FileVisitResult.TERMINATE
    }
  }
}
