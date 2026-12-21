package info.gianlucacosta.helios.files

import java.nio.file.{Files, Path}

/**
  * File-related utilities
  */
object PathUtils {
  implicit class PathExtensions(self: Path) {
    /**
     * Deletes the given directory and its subtree
     *
     * @return Returns true if the directory did not exist or was successfully deleted
     */
    def deltree(): Boolean = {
      if (!Files.exists(self)) {
        return true
      }

      require(Files.isDirectory(self))

      val visitor =
        new DeltreeVisitor

      Files.walkFileTree(self, visitor)

      !visitor.errorsFound
    }
  }
}
