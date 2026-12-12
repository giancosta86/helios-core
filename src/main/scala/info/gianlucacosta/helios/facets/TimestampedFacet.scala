package info.gianlucacosta.helios.facets

/**
 * SettableFacet designed to be added to a prototype with a timestamp;
 * this is particularly useful in timestamp-based domain objects.
 */
trait TimestampedFacet extends TimestampedPrototype with SettableFacet
