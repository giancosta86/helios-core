package info.gianlucacosta.helios.artifact

/**
 * Provides information about an artifact - such as an app or a library.
 */
trait ArtifactInfo {
  val name: String

  val version: String

  val title: String =
    s"${name} ${version}"

  val copyrightYears: String

  val copyrightHolder: String

  val license: String

  val website: String

  val release: Boolean =
    !version.endsWith("-SNAPSHOT")
}
