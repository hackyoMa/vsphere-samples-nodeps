package com.vmware.vcenter.deployment;

import com.vmware.vapi.bindings.ApiEnumeration;
import java.util.Map;

public final class VerificationMode extends ApiEnumeration<VerificationMode> {
   public static final VerificationMode NONE = new VerificationMode("NONE");
   public static final VerificationMode THUMBPRINT = new VerificationMode("THUMBPRINT");
   private static final long serialVersionUID = 1L;
   private static final VerificationMode[] $VALUES;
   private static final Map<String, VerificationMode> $NAME_TO_VALUE_MAP;

   private VerificationMode() {
      super(VerificationMode.Values._UNKNOWN.name());
   }

   private VerificationMode(String name) {
      super(name);
   }

   public static VerificationMode[] values() {
      return (VerificationMode[])$VALUES.clone();
   }

   public static VerificationMode valueOf(String name) {
      if (name == null) {
         throw new NullPointerException();
      } else {
         VerificationMode predefined = (VerificationMode)$NAME_TO_VALUE_MAP.get(name);
         return predefined != null ? predefined : new VerificationMode(name);
      }
   }

   public boolean isUnknown() {
      return this.getEnumValue() == VerificationMode.Values._UNKNOWN;
   }

   public VerificationMode.Values getEnumValue() {
      try {
         return VerificationMode.Values.valueOf(this.name());
      } catch (IllegalArgumentException var2) {
         return VerificationMode.Values._UNKNOWN;
      }
   }

   private Object readResolve() {
      return valueOf(this.name());
   }

   static {
      $VALUES = new VerificationMode[]{NONE, THUMBPRINT};
      $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
   }

   public static enum Values {
      NONE,
      THUMBPRINT,
      _UNKNOWN;
   }
}
