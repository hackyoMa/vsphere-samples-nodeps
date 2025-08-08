package com.vmware.vcenter.deployment;

import com.vmware.vapi.bindings.ApiEnumeration;
import java.util.Map;

public final class ApplianceState extends ApiEnumeration<ApplianceState> {
   public static final ApplianceState NOT_INITIALIZED = new ApplianceState("NOT_INITIALIZED");
   public static final ApplianceState INITIALIZED = new ApplianceState("INITIALIZED");
   public static final ApplianceState CONFIG_IN_PROGRESS = new ApplianceState("CONFIG_IN_PROGRESS");
   public static final ApplianceState QUESTION_RAISED = new ApplianceState("QUESTION_RAISED");
   public static final ApplianceState FAILED = new ApplianceState("FAILED");
   public static final ApplianceState CONFIGURED = new ApplianceState("CONFIGURED");
   private static final long serialVersionUID = 1L;
   private static final ApplianceState[] $VALUES;
   private static final Map<String, ApplianceState> $NAME_TO_VALUE_MAP;

   private ApplianceState() {
      super(ApplianceState.Values._UNKNOWN.name());
   }

   private ApplianceState(String name) {
      super(name);
   }

   public static ApplianceState[] values() {
      return (ApplianceState[])$VALUES.clone();
   }

   public static ApplianceState valueOf(String name) {
      if (name == null) {
         throw new NullPointerException();
      } else {
         ApplianceState predefined = (ApplianceState)$NAME_TO_VALUE_MAP.get(name);
         return predefined != null ? predefined : new ApplianceState(name);
      }
   }

   public boolean isUnknown() {
      return this.getEnumValue() == ApplianceState.Values._UNKNOWN;
   }

   public ApplianceState.Values getEnumValue() {
      try {
         return ApplianceState.Values.valueOf(this.name());
      } catch (IllegalArgumentException var2) {
         return ApplianceState.Values._UNKNOWN;
      }
   }

   private Object readResolve() {
      return valueOf(this.name());
   }

   static {
      $VALUES = new ApplianceState[]{NOT_INITIALIZED, INITIALIZED, CONFIG_IN_PROGRESS, QUESTION_RAISED, FAILED, CONFIGURED};
      $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
   }

   public static enum Values {
      NOT_INITIALIZED,
      INITIALIZED,
      CONFIG_IN_PROGRESS,
      QUESTION_RAISED,
      FAILED,
      CONFIGURED,
      _UNKNOWN;
   }
}
