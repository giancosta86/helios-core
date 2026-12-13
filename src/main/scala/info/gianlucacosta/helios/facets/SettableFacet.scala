package info.gianlucacosta.helios.facets

import info.gianlucacosta.helios.facets.Facet.{FacetExtensions, FacetInterfaceExtensions}
import info.gianlucacosta.helios.reflection.ClassUtils.ClassExtensions

/**
 * SettableFacet extends [[Facet]] and its protocol with a few additional rules:
 *
 * <ul>
 *   <li>the settable facet interface name must extend `SettableFacet` (or a subtrait, like `TimestampedFacet`)
 *   and possibly its related read-only facet; also, its name must end with `Settable` - and the `Òptional` modifier
 *   is supported, too, as in `HasOptionalCodeSettable`.</li>
 *   <li>it must also expose a `set` method returning either a <strong>clone</strong> of the object,
 *       with just a single changed property - the one of the facet - or <strong>the object itself</strong>,
 *       if the property hasn't actually changed: this architecture can be usually achieved
 *       by keeping a private var in the trait itself, referenced by the getter expected by the Facet
 *       protocol, as well as by the setter, which should return `this.type` and check whether the new value
 *       is different from the old value.</li>
 * </ul>
 */
trait SettableFacet extends Prototype with Facet

object SettableFacet {
  private [facets] val Suffix: String =
    "Settable"

  implicit class SettableFacetInterfaceExtensions(self: Class[_]) {
    /**
     * Returns true if the given class object is a Facet, with a name ending with "Settable";
     * no other protocol checks are performed here.
     */
    def isSettableFacet: Boolean =
      self.isFacet &&
        self.getSimpleName.endsWith(Suffix)
  }

  implicit class SettableFacetExtensions(self: Class[_ <: SettableFacet]) {
    require(self.isSettableFacet)

    /**
     * Returns the Facet interface corresponding to the current SettableFacet;
     * for example, in the case of `HasNameSettable`, it will return `HasName`.
     */
    def dualReadable: Class[_ <: Facet] = {
      val readableFacetSimpleName =
        self
          .getSimpleName
          .stripSuffix(Suffix)

      val readableFacetName =
        self.getPackage.getName + "." + readableFacetSimpleName

      self
        .getClassLoader
        .loadClass(readableFacetName)
        .asInstanceOf[Class[_ <: Facet]]
    }

    /**
     * Returns the name of the setter expected for this facet.
     */
    def setterName: String =
      "set" + self.property

    /**
     * Invokes the setter for this facet on the given target,
     * passing the given value and returning the cloned object with the related property changed.
     *
     * Method overloads are supported when they are based on the number of arguments - but not on the argument type.
     *
     * Any exception will be propagated.
     *
     * @return The cloned object, having the same type as `target`, thus supporting method chaining.
     */
    def set[T <: AnyRef](target: T, value: Any): T = {
      val setter =
        self
          .getMethods
          .filter(_.getName == setterName)
          .filter(_.getParameterCount == 1)
          .head

      setter
        .invoke(
          target,
          value.asInstanceOf[AnyRef]
        )
        .asInstanceOf[T]
    }
  }

  implicit class AnyRefExtensions[T <: AnyRef](self: T) {
    /**
     * Returns the set of all the [[SettableFacet]] facets implemented - directly or indirectly -
     * by the given instance.
     */
    def settableFacets: Set[Class[_ <: SettableFacet]] =
      self
        .getClass
        .allTraits
        .filter(_.isSettableFacet)
        .map(_.asSubclass(classOf[SettableFacet]))

    /**
     * For every [[SettableFacet]] implemented by the current ("target") instance,
     * if the given `source` implements the related read-only [[Facet]],
     * reads such value from the source and sets it on a clone of the target instance.
     *
     * @param source The source, which should implement as many read-only facets as possible
     * @param includedFacets The settable facets that should be altered in the target instance;
     *                       if empty, all the settable facets will be taken into account.
     * @param excludedFacets The settable facets that should always be ignored by the copying process,
     *                       no matter what `includedFacets` contains.
     * @return A clone of the current instance, with as many properties changed as possible.
     */
    def copyFacetsFrom(
                        source: AnyRef,
                        includedFacets: Set[Class[_ <: SettableFacet]] =
                        Set(),
                        excludedFacets: Set[Class[_ <: SettableFacet]] =
                        Set()
                      ): T = {
      val actualSettableFacets =
        (
          if (includedFacets.nonEmpty)
            self.settableFacets & includedFacets
          else
            self.settableFacets
        ) -- excludedFacets

      actualSettableFacets.foldLeft(self)((cumulatedResult, settableFacet) => {
        var currentResult =
          cumulatedResult

        settableFacet
          .dualReadable
          .tryGet(source) {sourceValue =>
            currentResult =
              settableFacet.set(
                currentResult,
                sourceValue
              )
          }

        currentResult
      })
    }
  }
}