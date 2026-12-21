package se.fk.rimfrost.adapter.referensdata.model;

import org.immutables.value.Value;
import java.util.UUID;

/**
 * Domain model representing a single referensdata entry.
 */
@Value.Immutable
public interface Referensdata
{

   /** Unique identifier. */
   UUID id();

   /** Short code with a 1-to-1 relation to the ID. */
   String kod();

   /** Full display name. */
   String namn();
}
