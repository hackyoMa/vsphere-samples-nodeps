package com.vmware.appliance.health;

import com.vmware.vapi.bindings.ApiEnumeration;
import java.util.Map;

public interface MemTypes {
   public static final class HealthLevel extends ApiEnumeration<MemTypes.HealthLevel> {
      public static final MemTypes.HealthLevel orange = new MemTypes.HealthLevel("orange");
      public static final MemTypes.HealthLevel gray = new MemTypes.HealthLevel("gray");
      public static final MemTypes.HealthLevel green = new MemTypes.HealthLevel("green");
      public static final MemTypes.HealthLevel red = new MemTypes.HealthLevel("red");
      public static final MemTypes.HealthLevel yellow = new MemTypes.HealthLevel("yellow");
      private static final long serialVersionUID = 1L;
      private static final MemTypes.HealthLevel[] $VALUES;
      private static final Map<String, MemTypes.HealthLevel> $NAME_TO_VALUE_MAP;

      private HealthLevel() {
         super(MemTypes.HealthLevel.Values._UNKNOWN.name());
      }

      private HealthLevel(String name) {
         super(name);
      }

      public static MemTypes.HealthLevel[] values() {
         return (MemTypes.HealthLevel[])$VALUES.clone();
      }

      public static MemTypes.HealthLevel valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            MemTypes.HealthLevel predefined = (MemTypes.HealthLevel)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new MemTypes.HealthLevel(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == MemTypes.HealthLevel.Values._UNKNOWN;
      }

      public MemTypes.HealthLevel.Values getEnumValue() {
         try {
            return MemTypes.HealthLevel.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return MemTypes.HealthLevel.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new MemTypes.HealthLevel[]{orange, gray, green, red, yellow};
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
