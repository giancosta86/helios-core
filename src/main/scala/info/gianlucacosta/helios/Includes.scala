package info.gianlucacosta.helios

import info.gianlucacosta.helios.time.DurationExtensions

import java.time.Duration
import scala.language.implicitConversions


/**
  * Central point containing all the extensions provided by the library
  */
object Includes {
  implicit def toDurationExtensions(duration: Duration): DurationExtensions =
    DurationExtensions(duration)

  implicit def toDuration(durationExtensions: DurationExtensions): Duration =
    durationExtensions.duration
}
