package info.gianlucacosta.helios.reflection

object ClassUtils {
  implicit class ClassExtensions(self: Class[_]) {
    /**
     * Returns the set of all the interfaces implemented - directed or indirectly - by this class.
     *
     * If called on a null class, just returns an empty set.
     */
    def allTraits: Set[Class[_]] = {
      if (self == null)
        Set()
      else {
        val declaredInterfaces =
          self.getInterfaces.toSet

        val parentsOfDeclaredInterfaces =
          declaredInterfaces.flatMap(_.allTraits)

        val inheritedInterfaces =
          self.getSuperclass.allTraits

        declaredInterfaces ++ parentsOfDeclaredInterfaces ++ inheritedInterfaces
      }
    }
  }
}
