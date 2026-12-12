package info.gianlucacosta.helios.entities

/**
 * Entity whose id is an auto-generated Int.
 *
 * <strong>Please, note:</strong> the id-generator will be shared by all the entities implementing this interface,
 * so be sure to use this trait wisely, taking into account the number and the lifespan of your entities.
 */
trait IntBasedEntity extends Entity {
  override type Id =
    Int

  val id: Id =
    IntBasedEntity.nextId
}

object IntBasedEntity {
  private var _nextId: IntBasedEntity#Id =
    0

  private def nextId: IntBasedEntity#Id = {
    val result =
      _nextId

    _nextId +=
      1

    result
  }
}


