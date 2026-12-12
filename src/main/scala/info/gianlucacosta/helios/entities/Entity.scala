package info.gianlucacosta.helios.entities

/**
 * Class whose identity only depends on its id; in other words, two instances having most fields with different values,
 * but the same id, will be considered equal, especially by the standard collections.
 */
trait Entity {
  type Id

  val id: Id

  final override def equals(obj: Any): Boolean =
    obj match {
      case other: Entity =>
        id == other.id

      case _ =>
        false
    }

  final override def hashCode(): Int =
    id.hashCode()
}

object Entity {
  implicit class EntityExtensions[E <: Entity](self: E) {
    /**
     * If this instance has the same id as `updated`, returns the latter; otherwise, returns the former.
     */
    def update(updated: E): E =
      if (self == updated)
        updated
      else
        self
  }

  implicit class EntityListExtensions[E <: Entity](self: List[E]) {
    /**
     * Replaces all the instances having the same id as the updated entity.
     */
    def update(updated: E): List[E] =
      self.map(_.update(updated))

    /**
     * Removes any instance having the same id as the given entity.
     */
    def remove(entity: E): List[E] =
      self
        .filter(_ != entity)
  }

  implicit class EntitySetExtensions[E <: Entity](self: Set[E]) {
    /**
     * If the set contains an instance having the same id as the given entity,
     * replaces the former with the latter.
     */
    def update(updated: E): Set[E] = {
      if (self.contains(updated))
        self - updated + updated
      else
        self
    }
  }

  implicit class EntityPairExtensions[E <: Entity](self: (E, E)) {
    /**
     * If any of the entities in the pair has the same id as the given entity,
     * it will be replaced by the updated one.
     */
    def update(updated: E): (E, E) =
      (
        self._1.update(updated),
        self._2.update(updated)
      )
  }
}