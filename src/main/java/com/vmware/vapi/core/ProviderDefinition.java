package com.vmware.vapi.core;

import org.apache.commons.lang.Validate;

public class ProviderDefinition {
   private final String id;
   private final String checkSum;

   public ProviderDefinition(String id, String checkSum) {
      Validate.notNull(id);
      Validate.notNull(checkSum);
      this.id = id;
      this.checkSum = checkSum;
   }

   public String getIdentifier() {
      return this.id;
   }

   public String getCheckSum() {
      return this.checkSum;
   }

   public String toString() {
      return "Provider id: " + this.id;
   }

   public boolean equals(Object obj) {
      if (this == obj) {
         return true;
      } else if (!(obj instanceof ProviderDefinition)) {
         return false;
      } else {
         ProviderDefinition other = (ProviderDefinition)obj;
         return this.getIdentifier().equals(other.getIdentifier()) && this.getCheckSum().equals(other.getCheckSum());
      }
   }

   public int hashCode() {
      return this.getIdentifier().hashCode();
   }
}
