package com.vmware.appliance.health;

import com.vmware.vapi.bindings.ApiEnumeration;
import java.util.Map;

public interface DatabasestorageTypes {
   public static final class HealthLevel extends ApiEnumeration<DatabasestorageTypes.HealthLevel> {
      public static final DatabasestorageTypes.HealthLevel orange = new DatabasestorageTypes.HealthLevel("orange");
      public static final DatabasestorageTypes.HealthLevel gray = new DatabasestorageTypes.HealthLevel("gray");
      public static final DatabasestorageTypes.HealthLevel green = new DatabasestorageTypes.HealthLevel("green");
      public static final DatabasestorageTypes.HealthLevel red = new DatabasestorageTypes.HealthLevel("red");
      public static final DatabasestorageTypes.HealthLevel yellow = new DatabasestorageTypes.HealthLevel("yellow");
      private static final long serialVersionUID = 1L;
      private static final DatabasestorageTypes.HealthLevel[] $VALUES;
      private static final Map<String, DatabasestorageTypes.HealthLevel> $NAME_TO_VALUE_MAP;

      private HealthLevel() {
         super(DatabasestorageTypes.HealthLevel.Values._UNKNOWN.name());
      }

      private HealthLevel(String name) {
         super(name);
      }

      public static DatabasestorageTypes.HealthLevel[] values() {
         return (DatabasestorageTypes.HealthLevel[])$VALUES.clone();
      }

      public static DatabasestorageTypes.HealthLevel valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            DatabasestorageTypes.HealthLevel predefined = (DatabasestorageTypes.HealthLevel)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new DatabasestorageTypes.HealthLevel(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == DatabasestorageTypes.HealthLevel.Values._UNKNOWN;
      }

      public DatabasestorageTypes.HealthLevel.Values getEnumValue() {
         try {
            return DatabasestorageTypes.HealthLevel.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return DatabasestorageTypes.HealthLevel.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new DatabasestorageTypes.HealthLevel[]{orange, gray, green, red, yellow};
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
