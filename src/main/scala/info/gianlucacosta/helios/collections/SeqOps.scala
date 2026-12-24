package info.gianlucacosta.helios.collections

object SeqOps {
  implicit class SeqSmartFormatExtensions[T](self: Seq[T]) {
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
}
