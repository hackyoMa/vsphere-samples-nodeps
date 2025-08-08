package com.vmware.vapi.data;

public final class VoidValue implements DataValue {
   public static final String STRING_REPRESENTATION = "<void>";
   private static final long serialVersionUID = 1L;
   private static final VoidValue instance = new VoidValue();

   private VoidValue() {
   }

   public static VoidValue getInstance() {
      return instance;
   }

   public DataType getType() {
      return DataType.VOID;
   }

   public String toString() {
      return "<void>";
   }

   public void accept(ValueVisitor visitor) {
      visitor.visit(this);
   }

   public VoidValue copy() {
      return instance;
   }

   private Object readResolve() {
      return instance;
   }
}
