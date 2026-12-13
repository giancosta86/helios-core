package info.gianlucacosta.helios

import scala.reflect.{ClassTag, classTag}

package object reflection {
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

  implicit class AnyRefExtensions(self: AnyRef) {
    /**
     * Tries to convert the current instance to the given type argument - which is NOT erased at runtime;
     * if the cast if possible, returns Some with the cast instance - or None otherwise.
     */
    def safeAs[T: ClassTag]: Option[T] =
      if (classTag[T].runtimeClass.isInstance(self))
        Some(self.asInstanceOf[T])
      else
        None
  }
}
