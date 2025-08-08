package com.vmware.appliance.health;

import com.vmware.vapi.bindings.ApiEnumeration;
import java.util.Map;

public interface SoftwarepackagesTypes {
   public static final class HealthLevel extends ApiEnumeration<SoftwarepackagesTypes.HealthLevel> {
      public static final SoftwarepackagesTypes.HealthLevel orange = new SoftwarepackagesTypes.HealthLevel("orange");
      public static final SoftwarepackagesTypes.HealthLevel gray = new SoftwarepackagesTypes.HealthLevel("gray");
      public static final SoftwarepackagesTypes.HealthLevel green = new SoftwarepackagesTypes.HealthLevel("green");
      public static final SoftwarepackagesTypes.HealthLevel red = new SoftwarepackagesTypes.HealthLevel("red");
      public static final SoftwarepackagesTypes.HealthLevel yellow = new SoftwarepackagesTypes.HealthLevel("yellow");
      private static final long serialVersionUID = 1L;
      private static final SoftwarepackagesTypes.HealthLevel[] $VALUES;
      private static final Map<String, SoftwarepackagesTypes.HealthLevel> $NAME_TO_VALUE_MAP;

      private HealthLevel() {
         super(SoftwarepackagesTypes.HealthLevel.Values._UNKNOWN.name());
      }

      private HealthLevel(String name) {
         super(name);
      }

      public static SoftwarepackagesTypes.HealthLevel[] values() {
         return (SoftwarepackagesTypes.HealthLevel[])$VALUES.clone();
      }

      public static SoftwarepackagesTypes.HealthLevel valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            SoftwarepackagesTypes.HealthLevel predefined = (SoftwarepackagesTypes.HealthLevel)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new SoftwarepackagesTypes.HealthLevel(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == SoftwarepackagesTypes.HealthLevel.Values._UNKNOWN;
      }

      public SoftwarepackagesTypes.HealthLevel.Values getEnumValue() {
         try {
            return SoftwarepackagesTypes.HealthLevel.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return SoftwarepackagesTypes.HealthLevel.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new SoftwarepackagesTypes.HealthLevel[]{orange, gray, green, red, yellow};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         orange,
         gray,
         green,
         red,
         yellow,
         _UNKNOWN;
      }
   }
}
