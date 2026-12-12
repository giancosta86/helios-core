package info.gianlucacosta.helios.facets

import info.gianlucacosta.helios.time.Timestamp

/**
 * Class that sets its get-only timestamp when created; also, upon cloning,
 * updates the timestamp of the new instance.
 */
class TimestampedPrototype extends Prototype with HasTimestamp {
  private var _timestamp: Timestamp =
    Timestamp.now

  override def timestamp: Timestamp =
    _timestamp

  /**
   * Clones the object, updating the timestamp of the copy.
   */
  override def clone(): this.type = {
    val result =
      super.clone()

    result._timestamp =
      Timestamp.now

    result
  }
}

