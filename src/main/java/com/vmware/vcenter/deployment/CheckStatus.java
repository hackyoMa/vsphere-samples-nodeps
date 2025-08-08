package com.vmware.vcenter.deployment;

import com.vmware.vapi.bindings.ApiEnumeration;
import java.util.Map;

public final class CheckStatus extends ApiEnumeration<CheckStatus> {
   public static final CheckStatus SUCCESS = new CheckStatus("SUCCESS");
   public static final CheckStatus FAILED = new CheckStatus("FAILED");
   private static final long serialVersionUID = 1L;
   private static final CheckStatus[] $VALUES;
   private static final Map<String, CheckStatus> $NAME_TO_VALUE_MAP;

   private CheckStatus() {
      super(CheckStatus.Values._UNKNOWN.name());
   }

   private CheckStatus(String name) {
      super(name);
   }

   public static CheckStatus[] values() {
      return (CheckStatus[])$VALUES.clone();
   }

   public static CheckStatus valueOf(String name) {
      if (name == null) {
         throw new NullPointerException();
      } else {
         CheckStatus predefined = (CheckStatus)$NAME_TO_VALUE_MAP.get(name);
         return predefined != null ? predefined : new CheckStatus(name);
      }
   }

   public boolean isUnknown() {
      return this.getEnumValue() == CheckStatus.Values._UNKNOWN;
   }

   public CheckStatus.Values getEnumValue() {
      try {
         return CheckStatus.Values.valueOf(this.name());
      } catch (IllegalArgumentException var2) {
         return CheckStatus.Values._UNKNOWN;
      }
   }

   private Object readResolve() {
      return valueOf(this.name());
   }

   static {
      $VALUES = new CheckStatus[]{SUCCESS, FAILED};
      $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
   }

   public static enum Values {
      SUCCESS,
      FAILED,
      _UNKNOWN;
   }
}
