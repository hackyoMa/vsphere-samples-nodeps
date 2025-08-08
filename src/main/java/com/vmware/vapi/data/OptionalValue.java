package com.vmware.vapi.data;

import com.vmware.vapi.CoreException;

public final class OptionalValue implements DataValue {
   public static final OptionalValue UNSET = new OptionalValue();
   private static final long serialVersionUID = 1L;
   private DataValue value;

   private void init(DataValue value) {
      this.value = value;
   }

   public OptionalValue() {
      this.init((DataValue)null);
   }

   public OptionalValue(DataValue value) {
      this.init(value);
   }

   public OptionalValue(boolean value) {
      this.init(BooleanValue.getInstance(value));
   }

   public OptionalValue(long value) {
      this.init(new IntegerValue(value));
   }

   public OptionalValue(double value) {
      this.init(new DoubleValue(value));
   }

   public OptionalValue(String value) {
      if (value == null) {
         this.init((DataValue)null);
      } else {
         this.init(new StringValue(value));
      }

   }

   public OptionalValue(char[] value) {
      if (value == null) {
         this.init((DataValue)null);
      } else {
         this.init(new SecretValue(value));
      }

   }

   public OptionalValue(Boolean value) {
      if (value == null) {
         this.init((DataValue)null);
      } else {
         this.init(BooleanValue.getInstance(value));
      }

   }

   public OptionalValue(Long value) {
      if (value == null) {
         this.init((DataValue)null);
      } else {
         this.init(new IntegerValue(value));
      }

   }

   public OptionalValue(Double value) {
      if (value == null) {
         this.init((DataValue)null);
      } else {
         this.init(new DoubleValue(value));
      }

   }

   public DataType getType() {
      return DataType.OPTIONAL;
   }

   public boolean isSet() {
      return this.value != null;
   }

   public DataValue getValue() {
      return this.value;
   }

   public boolean equals(Object o) {
      if (o instanceof OptionalValue) {
         OptionalValue opt = (OptionalValue)o;
         if (this.isSet() && opt.isSet()) {
            return this.value.equals(opt.value);
         }

         if (!this.isSet() && !opt.isSet()) {
            return true;
         }
      }

      return false;
   }

   public int hashCode() {
      return this.value != null ? this.value.hashCode() : 0;
   }

   public String toString() {
      return this.value == null ? "<unset>" : this.value.toString();
   }

   private long getIntegerInternal(boolean throwOnUnset, long orElse) {
      DataValue value = this.getValue();
      if (this.isSet()) {
         if (value instanceof IntegerValue) {
            IntegerValue tmp = (IntegerValue)value;
            return tmp.getValue();
         } else {
            throw new CoreException("vapi.data.optional.getvalue.mismatch", new String[]{"Integer", value.getType().toString()});
         }
      } else if (throwOnUnset) {
         throw new CoreException("vapi.data.optional.getvalue.unset", new String[0]);
      } else {
         return orElse;
      }
   }

   public long getInteger() {
      return this.getIntegerInternal(true, 0L);
   }

   public long getIntegerOrElse(long orElse) {
      return this.getIntegerInternal(false, orElse);
   }

   public Long getIntegerOrNull() {
      return this.isSet() ? new Long(this.getInteger()) : null;
   }

   private double getDoubleInternal(boolean throwOnUnset, double orElse) {
      DataValue value = this.getValue();
      if (this.isSet()) {
         if (value instanceof DoubleValue) {
            DoubleValue tmp = (DoubleValue)value;
            return tmp.getValue();
         } else {
            throw new CoreException("vapi.data.optional.getvalue.mismatch", new String[]{"Double", value.getType().toString()});
         }
      } else if (throwOnUnset) {
         throw new CoreException("vapi.data.optional.getvalue.unset", new String[0]);
      } else {
         return orElse;
      }
   }

   public double getDouble() {
      return this.getDoubleInternal(true, 0.0D);
   }

   public double getDoubleOrElse(double orElse) {
      return this.getDoubleInternal(false, orElse);
   }

   public Double getDoubleOrNull() {
      return this.isSet() ? new Double(this.getDouble()) : null;
   }

   private boolean getBooleanInternal(boolean throwOnUnset, boolean orElse) {
      DataValue value = this.getValue();
      if (this.isSet()) {
         if (value instanceof BooleanValue) {
            BooleanValue tmp = (BooleanValue)value;
            return tmp.getValue();
         } else {
            throw new CoreException("vapi.data.optional.getvalue.mismatch", new String[]{"Boolean", value.getType().toString()});
         }
      } else if (throwOnUnset) {
         throw new CoreException("vapi.data.optional.getvalue.unset", new String[0]);
      } else {
         return orElse;
      }
   }

   public boolean getBoolean() {
      return this.getBooleanInternal(true, true);
   }

   public boolean getBooleanOrElse(boolean orElse) {
      return this.getBooleanInternal(false, orElse);
   }

   public Boolean getBooleanOrNull() {
      return this.isSet() ? this.getBoolean() : null;
   }

   private String getStringInternal(boolean throwOnUnset, String orElse) {
      DataValue value = this.getValue();
      if (this.isSet()) {
         if (value instanceof StringValue) {
            return ((StringValue)value).getValue();
         } else {
            throw new CoreException("vapi.data.optional.getvalue.mismatch", new String[]{"String", value.getType().toString()});
         }
      } else if (throwOnUnset) {
         throw new CoreException("vapi.data.optional.getvalue.unset", new String[0]);
      } else {
         return orElse;
      }
   }

   public String getString() {
      return this.getStringInternal(true, "");
   }

   public String getStringOrElse(String orElse) {
      return this.getStringInternal(false, orElse);
   }

   public String getStringOrNull() {
      return this.getStringOrElse((String)null);
   }

   private char[] getSecretInternal(boolean throwOnUnset, char[] orElse) {
      DataValue value = this.getValue();
      if (this.isSet()) {
         if (value instanceof SecretValue) {
            return ((SecretValue)value).getValue();
         } else {
            throw new CoreException("vapi.data.optional.getvalue.mismatch", new String[]{"Secret", value.getType().toString()});
         }
      } else if (throwOnUnset) {
         throw new CoreException("vapi.data.optional.getvalue.unset", new String[0]);
      } else {
         return orElse;
      }
   }

   public char[] getSecret() {
      return this.getSecretInternal(true, new char[0]);
   }

   public char[] getSecretOrElse(char[] orElse) {
      return this.getSecretInternal(false, orElse);
   }

   public char[] getSecretOrNull() {
      return this.getSecretOrElse((char[])null);
   }

   public OptionalValue getOptional() {
      DataValue value = this.getValue();
      if (!this.isSet()) {
         throw new CoreException("vapi.data.optional.getvalue.unset", new String[0]);
      } else if (value instanceof OptionalValue) {
         return (OptionalValue)value;
      } else {
         throw new CoreException("vapi.data.optional.getvalue.mismatch", new String[]{"Optional", value.getType().toString()});
      }
   }

   public ListValue getList() {
      DataValue value = this.getValue();
      if (!this.isSet()) {
         throw new CoreException("vapi.data.optional.getvalue.unset", new String[0]);
      } else if (value instanceof ListValue) {
         return (ListValue)value;
      } else {
         throw new CoreException("vapi.data.optional.getvalue.mismatch", new String[]{"List", value.getType().toString()});
      }
   }

   public StructValue getStruct() {
      DataValue value = this.getValue();
      if (!this.isSet()) {
         throw new CoreException("vapi.data.optional.getvalue.unset", new String[0]);
      } else if (value instanceof StructValue) {
         return (StructValue)value;
      } else {
         throw new CoreException("vapi.data.optional.getvalue.mismatch", new String[]{"Struct", value.getType().toString()});
      }
   }

   public void accept(ValueVisitor visitor) {
      visitor.visit(this);
   }

   public OptionalValue copy() {
      return this.value == null ? this : new OptionalValue(this.value.copy());
   }

   private Object readResolve() {
      return this.value == null ? UNSET : this;
   }
}
