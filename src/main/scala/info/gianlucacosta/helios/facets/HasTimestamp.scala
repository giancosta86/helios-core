package info.gianlucacosta.helios.facets

import info.gianlucacosta.helios.time.Timestamp

/**
 * Facet providing the timestamp for the current instance.
 */
trait HasTimestamp extends Facet {
  def timestamp: Timestamp

  /**
   * Returns whether the timestamp of the current instance
   * is greater (and, consequently, «newer») than the timestamp of the other instance.
   */
  def isNewerThan(other: HasTimestamp): Boolean =
    timestamp > other.timestamp
}

