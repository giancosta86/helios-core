package info.gianlucacosta.helios.maths

import java.text.NumberFormat
import java.util.Locale

/**
  * Number-related utilities
  */
object DoubleOps {
  private val defaultFormatter =
    NumberFormat.getNumberInstance(Locale.ENGLISH)
  defaultFormatter.setMaximumFractionDigits(2)
  defaultFormatter.setGroupingUsed(false)

  implicit class DoubleExtensions(self: Double) {
    /**
     * Tries to convert a Double to a Long - succeeding only if the Double
     * actually contains a Long value.
     *
     * @return Some(Long value) if the test succeeded, None otherwise
     */
    def asLong: Option[Long] = {
      val roundedValue: Long =
        math.round(self)

      if (self - roundedValue == 0) {
        Some(roundedValue)
      } else {
        None
      }
    }

    /**
     * Prints a double in a user-friendly way:
     * <ul>
     * <li>If the fraction digits are all 0, do not print them</li>
     * <li>Otherwise, print at most the given number of fraction digits</li>
     * </ul>
     *
     * @param maxFractionDigits The maximum number of fraction digits
     * @return A user-friendly string representation
     */
    def toSmartString(maxFractionDigits: Int): String = {
      val formatter =
        NumberFormat.getNumberInstance(Locale.ENGLISH)

      formatter.setMaximumFractionDigits(maxFractionDigits)
      formatter.setGroupingUsed(false)

      formatter.format(self)
    }

    /**
     * Prints a double in a user-friendly way:
     * <ul>
     * <li>If the fraction digits are all 0, do not print them</li>
     * <li>Otherwise, print at most 2 fraction digits</li>
     * </ul>
     *
     * @return A user-friendly string representation
     */
    def toSmartString: String =
      defaultFormatter.format(self)
  }
}
