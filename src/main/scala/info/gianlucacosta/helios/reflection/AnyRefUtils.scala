package info.gianlucacosta.helios.reflection

import scala.reflect.{ClassTag, classTag}

object AnyRefUtils {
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
