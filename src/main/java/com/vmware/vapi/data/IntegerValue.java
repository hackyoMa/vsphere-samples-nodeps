package com.vmware.vapi.data;

public class IntegerValue implements DataValue {
   private static final long serialVersionUID = 1L;
   private final long value;

   public IntegerValue(long value) {
      this.value = value;
   }

   public DataType getType() {
      return DataType.INTEGER;
   }

   public long getValue() {
      return this.value;
   }

   public boolean equals(Object o) {
      if (o instanceof IntegerValue) {
         IntegerValue intVal = (IntegerValue)o;
         return this.value == intVal.value;
      } else {
         return false;
      }
   }

   public int hashCode() {
      return Long.valueOf(this.value).hashCode();
   }

   public String toString() {
      return Long.toString(this.value);
   }

   public void accept(ValueVisitor visitor) {
      visitor.visit(this);
   }

   public IntegerValue copy() {
      return this;
   }
}
