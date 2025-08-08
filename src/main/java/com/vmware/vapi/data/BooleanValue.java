package com.vmware.vapi.data;

public final class BooleanValue implements DataValue {
   private static final long serialVersionUID = 1L;
   private final boolean value;
   public static final BooleanValue TRUE = new BooleanValue(true);
   public static final BooleanValue FALSE = new BooleanValue(false);

   private BooleanValue(boolean value) {
      this.value = value;
   }

   public DataType getType() {
      return DataType.BOOLEAN;
   }

   public boolean getValue() {
      return this.value;
   }

   public static BooleanValue getInstance(boolean bool) {
      return bool ? TRUE : FALSE;
   }

   public String toString() {
      return Boolean.toString(this.value);
   }

   public void accept(ValueVisitor visitor) {
      visitor.visit(this);
   }

   public BooleanValue copy() {
      return this;
   }

   Object readResolve() {
      return getInstance(this.value);
   }
}
