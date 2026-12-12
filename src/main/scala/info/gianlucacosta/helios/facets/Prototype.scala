package info.gianlucacosta.helios.facets

/**
 * This class is required by various Scala versions to support calling clone() from within a concrete trait method,
 * but also provide a convenient clone() method returning "this.type".
 */
class Prototype extends Cloneable {
  /**
   * Clones the object, but also return `this.type`.
   */
  override def clone(): this.type =
    super
      .clone()
      .asInstanceOf[this.type]
}
