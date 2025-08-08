package com.vmware.vapi.data;

public final class DoubleValue implements DataValue {
   private static final long serialVersionUID = 1L;
   private final double value;

   public DoubleValue(double value) {
      this.value = value;
   }

   public DataType getType() {
      return DataType.DOUBLE;
   }

   public double getValue() {
      return this.value;
   }

   public boolean equals(Object o) {
      if (o instanceof DoubleValue) {
         DoubleValue doub = (DoubleValue)o;
         return Double.valueOf(this.value).equals(doub.value);
      } else {
         return false;
      }
   }

   public int hashCode() {
      return Double.valueOf(this.value).hashCode();
   }

   public String toString() {
      return Double.toString(this.value);
   }

   public void accept(ValueVisitor visitor) {
      visitor.visit(this);
   }

   public DoubleValue copy() {
      return this;
   }
}
