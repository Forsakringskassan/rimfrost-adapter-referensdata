package se.fk.rimfrost.adapter.referensdata.model;

import org.immutables.value.Value;

/**
 * Domain model representing a single referensdata entry.
 */
@Value.Immutable
public interface Referensdata
{

   /** Unique identifier. */
   String id();

   /** Short code with a 1-to-1 relation to the ID. */
   String kod();

   /** Full display name. */
   String namn();
}
