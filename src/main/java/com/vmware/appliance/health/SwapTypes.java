package com.vmware.appliance.health;

import com.vmware.vapi.bindings.ApiEnumeration;
import java.util.Map;

public interface SwapTypes {
   public static final class HealthLevel extends ApiEnumeration<SwapTypes.HealthLevel> {
      public static final SwapTypes.HealthLevel orange = new SwapTypes.HealthLevel("orange");
      public static final SwapTypes.HealthLevel gray = new SwapTypes.HealthLevel("gray");
      public static final SwapTypes.HealthLevel green = new SwapTypes.HealthLevel("green");
      public static final SwapTypes.HealthLevel red = new SwapTypes.HealthLevel("red");
      public static final SwapTypes.HealthLevel yellow = new SwapTypes.HealthLevel("yellow");
      private static final long serialVersionUID = 1L;
      private static final SwapTypes.HealthLevel[] $VALUES;
      private static final Map<String, SwapTypes.HealthLevel> $NAME_TO_VALUE_MAP;

      private HealthLevel() {
         super(SwapTypes.HealthLevel.Values._UNKNOWN.name());
      }

      private HealthLevel(String name) {
         super(name);
      }

      public static SwapTypes.HealthLevel[] values() {
         return (SwapTypes.HealthLevel[])$VALUES.clone();
      }

      public static SwapTypes.HealthLevel valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            SwapTypes.HealthLevel predefined = (SwapTypes.HealthLevel)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new SwapTypes.HealthLevel(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == SwapTypes.HealthLevel.Values._UNKNOWN;
      }

      public SwapTypes.HealthLevel.Values getEnumValue() {
         try {
            return SwapTypes.HealthLevel.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return SwapTypes.HealthLevel.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new SwapTypes.HealthLevel[]{orange, gray, green, red, yellow};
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
