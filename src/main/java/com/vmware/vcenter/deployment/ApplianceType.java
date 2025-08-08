package com.vmware.vcenter.deployment;

import com.vmware.vapi.bindings.ApiEnumeration;
import java.util.Map;

public final class ApplianceType extends ApiEnumeration<ApplianceType> {
   public static final ApplianceType VCSA_EMBEDDED = new ApplianceType("VCSA_EMBEDDED");
   public static final ApplianceType VCSA_EXTERNAL = new ApplianceType("VCSA_EXTERNAL");
   public static final ApplianceType PSC_EXTERNAL = new ApplianceType("PSC_EXTERNAL");
   private static final long serialVersionUID = 1L;
   private static final ApplianceType[] $VALUES;
   private static final Map<String, ApplianceType> $NAME_TO_VALUE_MAP;

   private ApplianceType() {
      super(ApplianceType.Values._UNKNOWN.name());
   }

   private ApplianceType(String name) {
      super(name);
   }

   public static ApplianceType[] values() {
      return (ApplianceType[])$VALUES.clone();
   }

   public static ApplianceType valueOf(String name) {
      if (name == null) {
         throw new NullPointerException();
      } else {
         ApplianceType predefined = (ApplianceType)$NAME_TO_VALUE_MAP.get(name);
         return predefined != null ? predefined : new ApplianceType(name);
      }
   }

   public boolean isUnknown() {
      return this.getEnumValue() == ApplianceType.Values._UNKNOWN;
   }

   public ApplianceType.Values getEnumValue() {
      try {
         return ApplianceType.Values.valueOf(this.name());
      } catch (IllegalArgumentException var2) {
         return ApplianceType.Values._UNKNOWN;
      }
   }

   private Object readResolve() {
      return valueOf(this.name());
   }

   static {
      $VALUES = new ApplianceType[]{VCSA_EMBEDDED, VCSA_EXTERNAL, PSC_EXTERNAL};
      $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
   }

   public static enum Values {
      VCSA_EMBEDDED,
      VCSA_EXTERNAL,
      PSC_EXTERNAL,
      _UNKNOWN;
   }
}
