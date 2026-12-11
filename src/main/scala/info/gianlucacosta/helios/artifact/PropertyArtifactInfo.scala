package info.gianlucacosta.helios.artifact

import java.util.Properties

/**
 * Provides artifact information after reading it from
 * a <b>ArtifactInfo.properties</b> file
 * located in the same package as the concrete class.
 */
abstract class PropertyArtifactInfo extends ArtifactInfo {
  private val properties =
    new Properties() {
      load(
        getClass.getResourceAsStream("ArtifactInfo.properties")
      )
    }

  val name: String =
    properties.getProperty("name")

  val version: String =
    properties.getProperty("version")

  val copyrightYears: String =
    properties.getProperty("copyrightYears")

  val copyrightHolder: String =
    properties.getProperty("copyrightHolder")

  val license: String =
    properties.getProperty("license")

  val website: String =
    properties.getProperty("website")
}