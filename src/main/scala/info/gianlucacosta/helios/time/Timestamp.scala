package info.gianlucacosta.helios.time

object Timestamp {
  /**
   * Returns the timestamp provided by System.nanoTime().
   */
  def now: Timestamp =
    System.nanoTime()
}
