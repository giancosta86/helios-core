package info.gianlucacosta.helios.collections

object CollectionsSmartFormat {
  implicit class SmartFormatForSeq[T](self: Seq[T]) {
    /**
     * Formats the given seq with the following format: [X1, X2, ..., Xn]
     */
    def toSmartString: String =
      self.mkString(
        start="[",
        sep=", ",
        end="]"
      )
  }

  implicit class SmartFormatForSet[T](self: Set[T]) {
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
