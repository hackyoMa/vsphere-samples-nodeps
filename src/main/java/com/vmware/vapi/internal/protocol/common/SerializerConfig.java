package com.vmware.vapi.internal.protocol.common;

public class SerializerConfig {
   private final boolean prettyPrint;
   private final boolean closeRequired;

   public SerializerConfig(boolean prettyPrint) {
      this(prettyPrint, true);
   }

   public SerializerConfig(boolean prettyPrint, boolean closeRequired) {
      this.prettyPrint = prettyPrint;
      this.closeRequired = closeRequired;
   }

   public boolean isPrettyPrint() {
      return this.prettyPrint;
   }

   public boolean isCloseRequired() {
      return this.closeRequired;
   }
}
