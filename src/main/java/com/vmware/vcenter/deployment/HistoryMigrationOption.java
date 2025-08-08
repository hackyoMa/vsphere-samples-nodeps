package com.vmware.vcenter.deployment;

import com.vmware.vapi.bindings.ApiEnumeration;
import java.util.Map;

public final class HistoryMigrationOption extends ApiEnumeration<HistoryMigrationOption> {
   public static final HistoryMigrationOption EVENTS_TASKS = new HistoryMigrationOption("EVENTS_TASKS");
   public static final HistoryMigrationOption ALL = new HistoryMigrationOption("ALL");
   private static final long serialVersionUID = 1L;
   private static final HistoryMigrationOption[] $VALUES;
   private static final Map<String, HistoryMigrationOption> $NAME_TO_VALUE_MAP;

   private HistoryMigrationOption() {
      super(HistoryMigrationOption.Values._UNKNOWN.name());
   }

   private HistoryMigrationOption(String name) {
      super(name);
   }

   public static HistoryMigrationOption[] values() {
      return (HistoryMigrationOption[])$VALUES.clone();
   }

   public static HistoryMigrationOption valueOf(String name) {
      if (name == null) {
         throw new NullPointerException();
      } else {
         HistoryMigrationOption predefined = (HistoryMigrationOption)$NAME_TO_VALUE_MAP.get(name);
         return predefined != null ? predefined : new HistoryMigrationOption(name);
      }
   }

   public boolean isUnknown() {
      return this.getEnumValue() == HistoryMigrationOption.Values._UNKNOWN;
   }

   public HistoryMigrationOption.Values getEnumValue() {
      try {
         return HistoryMigrationOption.Values.valueOf(this.name());
      } catch (IllegalArgumentException var2) {
         return HistoryMigrationOption.Values._UNKNOWN;
      }
   }

   private Object readResolve() {
      return valueOf(this.name());
   }

   static {
      $VALUES = new HistoryMigrationOption[]{EVENTS_TASKS, ALL};
      $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
   }

   public static enum Values {
      EVENTS_TASKS,
      ALL,
      _UNKNOWN;
   }
}
