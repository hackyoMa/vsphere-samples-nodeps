package com.vmware.appliance.health;

import com.vmware.vapi.bindings.ApiEnumeration;
import java.util.Map;

public interface SystemTypes {
   public static final class HealthLevel extends ApiEnumeration<SystemTypes.HealthLevel> {
      public static final SystemTypes.HealthLevel orange = new SystemTypes.HealthLevel("orange");
      public static final SystemTypes.HealthLevel gray = new SystemTypes.HealthLevel("gray");
      public static final SystemTypes.HealthLevel green = new SystemTypes.HealthLevel("green");
      public static final SystemTypes.HealthLevel red = new SystemTypes.HealthLevel("red");
      public static final SystemTypes.HealthLevel yellow = new SystemTypes.HealthLevel("yellow");
      private static final long serialVersionUID = 1L;
      private static final SystemTypes.HealthLevel[] $VALUES;
      private static final Map<String, SystemTypes.HealthLevel> $NAME_TO_VALUE_MAP;

      private HealthLevel() {
         super(SystemTypes.HealthLevel.Values._UNKNOWN.name());
      }

      private HealthLevel(String name) {
         super(name);
      }

      public static SystemTypes.HealthLevel[] values() {
         return (SystemTypes.HealthLevel[])$VALUES.clone();
      }

      public static SystemTypes.HealthLevel valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            SystemTypes.HealthLevel predefined = (SystemTypes.HealthLevel)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new SystemTypes.HealthLevel(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == SystemTypes.HealthLevel.Values._UNKNOWN;
      }

      public SystemTypes.HealthLevel.Values getEnumValue() {
         try {
            return SystemTypes.HealthLevel.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return SystemTypes.HealthLevel.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new SystemTypes.HealthLevel[]{orange, gray, green, red, yellow};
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
