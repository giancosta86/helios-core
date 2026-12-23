package info.gianlucacosta.helios.collections

object SetOps {
  implicit class SetSmartFormatExtensions[T](self: Set[T]) {
    /**
     * Formats the given set with the following format: {X1, X2, ..., Xn}
     */
    def toSmartString: String =
      self
        .toList
        .mkString(
          start="{",
          sep=", ",
          end="}"
        )
  }
}
