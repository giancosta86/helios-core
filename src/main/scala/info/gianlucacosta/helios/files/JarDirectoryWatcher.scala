package info.gianlucacosta.helios.files

import java.nio.file.Path
import java.time.Duration

abstract class JarDirectoryWatcher(directory: Path, pollInterval: Duration)
  extends DirectoryWatcher(
    directory =
      directory,
    pollInterval =
      pollInterval,
    filter =
      _
        .getFileName
        .toString
        .endsWith(".jar")
  )

