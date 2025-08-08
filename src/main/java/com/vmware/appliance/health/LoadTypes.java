package com.vmware.appliance.health;

import com.vmware.vapi.bindings.ApiEnumeration;
import java.util.Map;

public interface LoadTypes {
   public static final class HealthLevel extends ApiEnumeration<LoadTypes.HealthLevel> {
      public static final LoadTypes.HealthLevel orange = new LoadTypes.HealthLevel("orange");
      public static final LoadTypes.HealthLevel gray = new LoadTypes.HealthLevel("gray");
      public static final LoadTypes.HealthLevel green = new LoadTypes.HealthLevel("green");
      public static final LoadTypes.HealthLevel red = new LoadTypes.HealthLevel("red");
      public static final LoadTypes.HealthLevel yellow = new LoadTypes.HealthLevel("yellow");
      private static final long serialVersionUID = 1L;
      private static final LoadTypes.HealthLevel[] $VALUES;
      private static final Map<String, LoadTypes.HealthLevel> $NAME_TO_VALUE_MAP;

      private HealthLevel() {
         super(LoadTypes.HealthLevel.Values._UNKNOWN.name());
      }

      private HealthLevel(String name) {
         super(name);
      }

      public static LoadTypes.HealthLevel[] values() {
         return (LoadTypes.HealthLevel[])$VALUES.clone();
      }

      public static LoadTypes.HealthLevel valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            LoadTypes.HealthLevel predefined = (LoadTypes.HealthLevel)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new LoadTypes.HealthLevel(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == LoadTypes.HealthLevel.Values._UNKNOWN;
      }

      public LoadTypes.HealthLevel.Values getEnumValue() {
         try {
            return LoadTypes.HealthLevel.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return LoadTypes.HealthLevel.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new LoadTypes.HealthLevel[]{orange, gray, green, red, yellow};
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
