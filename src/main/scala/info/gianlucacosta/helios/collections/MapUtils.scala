package info.gianlucacosta.helios.collections

object MapUtils {
  implicit class MapOfListsExtensions[K, V](self: Map[K, List[V]]) {
    /**
     * In a Map[K, List[V]], prepends the given V to the list associated with the given K,
     * creating such list if necessary.
     */
    def safePrepend(entry: (K, V)): Map[K, List[V]] = {
      val (key, value) =
        entry

      val listToUpdate =
        self.getOrElse(key, Nil)

      val updatedList =
        value :: listToUpdate

      self +
        (key -> updatedList)
    }

    /**
     * In a Map[K, List[V]], appends the given V to the list associated with the given K,
     * creating such list if necessary.
     */
    def safeAppend(entry: (K, V)): Map[K, List[V]] = {
      val (key, value) =
        entry

      val listToUpdate =
        self.getOrElse(key, Nil)

      val updatedList =
        listToUpdate :+ value

      self +
        (key -> updatedList)
    }
  }

  implicit class MapOfSetExtensions[K, V](self: Map[K, Set[V]]) {
    /**
     * In a Map[K, Set[V]], adds the given V to the set associated with the given K,
     * creating such list if necessary.
     */
    def safeAdd(entry: (K, V)): Map[K, Set[V]] = {
      val (key, value) =
        entry

      val setToUpdate =
        self.getOrElse(key, Set())

      val updatedSet =
        setToUpdate + value

      self +
        (key -> updatedSet)
    }
  }
}
