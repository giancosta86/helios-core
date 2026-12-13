package info.gianlucacosta.helios.facets

import scala.reflect.{ClassTag, classTag}

/**
 * A facet is merely an interface - extending the `Facet` flag interface -
 * having a name starting with "Has" and declaring a getter named after the facet:
 * for example, the `HasName` facet should extend Facet
 * and expose just a single getter - `name`; of course, it can also include other members.
 *
 * The described convention is the cornerstone of the entire Facet API,
 * accessible from the Facet and [[SettableFacet]]  objects.
 *
 * <strong>Please, note:</strong> a facet could include `Optional` in its name -
 * for example, describing a property of type Option - and such modifier won't
 * be taken into account when inferring the name of the getter: for example,
 * the facet `HasOptionalCode` should merely expose the `hasCode` method, which
 * should be of the Option type (or any other similar type - no check is performed on this).
 */
trait Facet

object Facet {
  private val Prefix: String =
    "Has"

  private val OptionalModifier: String =
    "Optional"

  implicit class FacetInterfaceExtensions(self: Class[_]) {
    /**
     * Returns true if the given class object is an interface extending Facet
     * and with a name starting with "Has" - no checks are performed on its getter.
     */
    def isFacet: Boolean = {
      self.isInterface &&
        classOf[Facet].isAssignableFrom(self) &&
        self.getSimpleName.startsWith(Prefix)
    }
  }

  implicit class FacetExtensions(self: Class[_ <: Facet]) {
    require(self.isFacet)

    /**
     * Returns the name of the property embodied by the facet.
     *
     * For example, given `HasName`, it will return `Name`;
     * similarly, for `HasOptionalCode`, it will return just `Code`
     *
     * It also applies to [[SettableFacet]] - stripping the required suffix - so that
     * for `HasNameSettable` it will just return `Name`.
     */
    def property: String =
      self
        .getSimpleName
        .stripPrefix(Prefix)
        .stripPrefix(OptionalModifier)
        .stripSuffix(SettableFacet.Suffix)

    /**
     * Returns the expected name of the getter for the facet.
     *
     * For example:
     *
     * <ul>
     * <li>`HasName` -> `name`</li>
     * <li>`HasOptionalCode` -> `code`</li>
     * </ul>
     */
    def getterName: String = {
      val propertyName =
        self.property

      propertyName.charAt(0).toLower + propertyName.substring(1)
    }

    /**
     * If the given `source` implements the current facet,
     * the value of the related getter will be read and passed to
     * the `consumer` function; otherwise, nothing will happen.
     */
    def tryGet(source: AnyRef)(consumer: (Any) => Unit): Unit = {
      if (self.isAssignableFrom(source.getClass)) {
        val getter =
          source
            .getClass
            .getMethod(getterName)

        val value =
          getter.invoke(source)

        consumer(value)
      }
    }
  }
}
