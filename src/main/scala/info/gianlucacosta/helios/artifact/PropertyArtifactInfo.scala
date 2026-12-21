package info.gianlucacosta.helios.artifact

import java.util.Properties

/**
 * Provides artifact information after reading it from
 * an <b>ArtifactInfo.properties</b> file
 * located in the same package as the concrete class.
 */
trait PropertyArtifactInfo extends ArtifactInfo {
  private lazy val properties =
    new Properties() {
      load(
        PropertyArtifactInfo.this
          .getClass
          .getResourceAsStream(
            "ArtifactInfo.properties"
          )
      )
    }

  lazy val name: String =
    properties.getProperty("name")

  lazy val version: String =
    properties.getProperty("version")

  lazy val copyrightYears: String =
    properties.getProperty("copyrightYears")

  lazy val copyrightHolder: String =
    properties.getProperty("copyrightHolder")

  lazy val license: String =
    properties.getProperty("license")

  lazy val website: String =
    properties.getProperty("website")
}