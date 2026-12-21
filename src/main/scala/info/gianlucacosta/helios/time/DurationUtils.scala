package info.gianlucacosta.helios.time

import java.time.Duration

object DurationUtils {
  /**
   * Simple and useful extensions for Duration - in particular:
   * <ul>
   * <li>
   * <i>+</i> and <i>-</i> operators
   * </li>
   *
   * <li>
   * comparison operators
   * </li>
   *
   * <li>
   * a <i>digitalFormat</i> method, for elegant formatting
   * </li>
   * </ul>
   */
  implicit class DurationExtensions(self: Duration) extends Ordered[Duration] {
    def +(that: Duration): DurationExtensions =
      DurationExtensions(self.plus(that))

    def -(that: Duration): DurationExtensions =
      DurationExtensions(self.minus(that))

    override def compare(that: Duration): Int =
      self.compareTo(that)

    def digitalFormat: String = {
      val hours =
        self.toHours

      val minutes =
        self.toMinutes % 60

      val seconds =
        self.getSeconds % 60

      if (hours > 0)
        f"${hours}%02d:${minutes}%02d:${seconds}%02d"
      else
        f"${minutes}%02d:${seconds}%02d"
    }
  }
}