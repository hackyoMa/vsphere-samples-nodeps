package com.vmware.appliance.health;

import com.vmware.vapi.bindings.ApiEnumeration;
import java.util.Map;

public interface StorageTypes {
   public static final class HealthLevel extends ApiEnumeration<StorageTypes.HealthLevel> {
      public static final StorageTypes.HealthLevel orange = new StorageTypes.HealthLevel("orange");
      public static final StorageTypes.HealthLevel gray = new StorageTypes.HealthLevel("gray");
      public static final StorageTypes.HealthLevel green = new StorageTypes.HealthLevel("green");
      public static final StorageTypes.HealthLevel red = new StorageTypes.HealthLevel("red");
      public static final StorageTypes.HealthLevel yellow = new StorageTypes.HealthLevel("yellow");
      private static final long serialVersionUID = 1L;
      private static final StorageTypes.HealthLevel[] $VALUES;
      private static final Map<String, StorageTypes.HealthLevel> $NAME_TO_VALUE_MAP;

      private HealthLevel() {
         super(StorageTypes.HealthLevel.Values._UNKNOWN.name());
      }

      private HealthLevel(String name) {
         super(name);
      }

      public static StorageTypes.HealthLevel[] values() {
         return (StorageTypes.HealthLevel[])$VALUES.clone();
      }

      public static StorageTypes.HealthLevel valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            StorageTypes.HealthLevel predefined = (StorageTypes.HealthLevel)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new StorageTypes.HealthLevel(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == StorageTypes.HealthLevel.Values._UNKNOWN;
      }

      public StorageTypes.HealthLevel.Values getEnumValue() {
         try {
            return StorageTypes.HealthLevel.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return StorageTypes.HealthLevel.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new StorageTypes.HealthLevel[]{orange, gray, green, red, yellow};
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
