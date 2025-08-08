package com.vmware.vcenter.deployment;

import com.vmware.vapi.bindings.ApiEnumeration;
import java.util.Map;

public final class Operation extends ApiEnumeration<Operation> {
   public static final Operation INSTALL = new Operation("INSTALL");
   public static final Operation UPGRADE = new Operation("UPGRADE");
   public static final Operation MIGRATE = new Operation("MIGRATE");
   public static final Operation RESTORE = new Operation("RESTORE");
   public static final Operation ROLLBACK = new Operation("ROLLBACK");
   private static final long serialVersionUID = 1L;
   private static final Operation[] $VALUES;
   private static final Map<String, Operation> $NAME_TO_VALUE_MAP;

   private Operation() {
      super(Operation.Values._UNKNOWN.name());
   }

   private Operation(String name) {
      super(name);
   }

   public static Operation[] values() {
      return (Operation[])$VALUES.clone();
   }

   public static Operation valueOf(String name) {
      if (name == null) {
         throw new NullPointerException();
      } else {
         Operation predefined = (Operation)$NAME_TO_VALUE_MAP.get(name);
         return predefined != null ? predefined : new Operation(name);
      }
   }

   public boolean isUnknown() {
      return this.getEnumValue() == Operation.Values._UNKNOWN;
   }

   public Operation.Values getEnumValue() {
      try {
         return Operation.Values.valueOf(this.name());
      } catch (IllegalArgumentException var2) {
         return Operation.Values._UNKNOWN;
      }
   }

   private Object readResolve() {
      return valueOf(this.name());
   }

   static {
      $VALUES = new Operation[]{INSTALL, UPGRADE, MIGRATE, RESTORE, ROLLBACK};
      $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
   }

   public static enum Values {
      INSTALL,
      UPGRADE,
      MIGRATE,
      RESTORE,
      ROLLBACK,
      _UNKNOWN;
   }
}
