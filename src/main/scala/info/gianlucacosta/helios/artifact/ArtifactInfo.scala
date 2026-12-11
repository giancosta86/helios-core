package info.gianlucacosta.helios.artifact

/**
 * Provides information about an artifact - such as an app or a library.
 */
trait ArtifactInfo {
  def name: String

  def version: String

  def title: String =
    s"${name} ${version}"

  def copyrightYears: String

  def copyrightHolder: String

  def license: String

  def website: String

  def release: Boolean =
    !version.endsWith("-SNAPSHOT")
}
