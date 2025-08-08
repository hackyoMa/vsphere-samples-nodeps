package com.vmware.cis.task;

import com.vmware.vapi.bindings.ApiEnumeration;
import java.util.Map;

public final class Status extends ApiEnumeration<Status> {
   public static final Status PENDING = new Status("PENDING");
   public static final Status RUNNING = new Status("RUNNING");
   public static final Status BLOCKED = new Status("BLOCKED");
   public static final Status SUCCEEDED = new Status("SUCCEEDED");
   public static final Status FAILED = new Status("FAILED");
   private static final long serialVersionUID = 1L;
   private static final Status[] $VALUES;
   private static final Map<String, Status> $NAME_TO_VALUE_MAP;

   private Status() {
      super(Status.Values._UNKNOWN.name());
   }

   private Status(String name) {
      super(name);
   }

   public static Status[] values() {
      return (Status[])$VALUES.clone();
   }

   public static Status valueOf(String name) {
      if (name == null) {
         throw new NullPointerException();
      } else {
         Status predefined = (Status)$NAME_TO_VALUE_MAP.get(name);
         return predefined != null ? predefined : new Status(name);
      }
   }

   public boolean isUnknown() {
      return this.getEnumValue() == Status.Values._UNKNOWN;
   }

   public Status.Values getEnumValue() {
      try {
         return Status.Values.valueOf(this.name());
      } catch (IllegalArgumentException var2) {
         return Status.Values._UNKNOWN;
      }
   }

   private Object readResolve() {
      return valueOf(this.name());
   }

   static {
      $VALUES = new Status[]{PENDING, RUNNING, BLOCKED, SUCCEEDED, FAILED};
      $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
   }

   public static enum Values {
      PENDING,
      RUNNING,
      BLOCKED,
      SUCCEEDED,
      FAILED,
      _UNKNOWN;
   }
}
