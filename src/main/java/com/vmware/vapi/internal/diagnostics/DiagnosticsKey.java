package com.vmware.vapi.internal.diagnostics;

public class DiagnosticsKey {
   private final String componentId;
   private String[] counters;
   private String diagnosticsKey;

   public DiagnosticsKey(String componentId) {
      this(componentId, new String[0]);
   }

   public DiagnosticsKey(String componentId, String[] counters) {
      this.counters = null;
      this.componentId = componentId;
      this.counters = counters;
      this.initializeKey();
   }

   private void initializeKey() {
      this.diagnosticsKey = this.componentId;
      String[] arr$ = this.counters;
      int len$ = arr$.length;

      for(int i$ = 0; i$ < len$; ++i$) {
         String componentCategory = arr$[i$];
         this.diagnosticsKey = this.diagnosticsKey + ":" + componentCategory;
      }

   }

   public String[] getComponentCounters() {
      return this.counters;
   }

   public boolean equals(Object obj) {
      if (this == obj) {
         return true;
      } else {
         return !(obj instanceof DiagnosticsKey) ? false : this.diagnosticsKey.equals(((DiagnosticsKey)obj).diagnosticsKey);
      }
   }

   public int hashCode() {
      return this.diagnosticsKey.hashCode();
   }

   public String getComponentId() {
      return this.componentId;
   }

   public String toString() {
      return this.diagnosticsKey;
   }
}
