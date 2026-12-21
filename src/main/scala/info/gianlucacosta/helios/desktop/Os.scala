package info.gianlucacosta.helios.desktop

/**
  * Provides information about the operating system
  */
object Os {
  private lazy val os =
    System.getProperty("os.name")
      .toLowerCase()

  lazy val isWindows: Boolean =
    os.contains("windows")

  lazy val isLinux: Boolean =
    os.contains("linux")

  lazy val isMac: Boolean =
    os.contains("mac")
}
