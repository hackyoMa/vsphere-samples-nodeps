package com.vmware.vapi.data;

import com.vmware.vapi.CoreException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;

public class StructValue implements DataValue {
   private static final long serialVersionUID = 1L;
   private final HashMap<String, DataValue> fields;
   private final String name;

   public StructValue(String name) {
      Validate.notNull(name);
      this.name = name;
      this.fields = new HashMap();
   }

   public DataType getType() {
      return DataType.STRUCTURE;
   }

   public String getName() {
      return this.name;
   }

   public Set<String> getFieldNames() {
      return this.fields.keySet();
   }

   public boolean hasField(String field) {
      return this.fields.containsKey(field);
   }

   public DataValue getField(String field) {
      if (this.fields.containsKey(field)) {
         return (DataValue)this.fields.get(field);
      } else {
         throw new CoreException("vapi.data.structure.getfield.unknown", new String[]{field});
      }
   }

   public Map<String, DataValue> getFields() {
      return Collections.unmodifiableMap(this.fields);
   }

   public long getInteger(String field) {
      DataValue value = this.getField(field);
      if (value instanceof IntegerValue) {
         IntegerValue tmp = (IntegerValue)value;
         return tmp.getValue();
      } else {
         throw new CoreException("vapi.data.structure.getfield.mismatch", new String[]{field, "Integer", value.getType().toString()});
      }
   }

   public double getDouble(String field) {
      DataValue value = this.getField(field);
      if (value instanceof DoubleValue) {
         DoubleValue tmp = (DoubleValue)value;
         return tmp.getValue();
      } else {
         throw new CoreException("vapi.data.structure.getfield.mismatch", new String[]{field, "Double", value.getType().toString()});
      }
   }

   public boolean getBoolean(String field) {
      DataValue value = this.getField(field);
      if (value instanceof BooleanValue) {
         BooleanValue tmp = (BooleanValue)value;
         return tmp.getValue();
      } else {
         throw new CoreException("vapi.data.structure.getfield.mismatch", new String[]{field, "Boolean", value.getType().toString()});
      }
   }

   public String getString(String fieldName) {
      DataValue value = this.getField(fieldName);
      if (value instanceof StringValue) {
         return ((StringValue)value).getValue();
      } else {
         throw new CoreException("vapi.data.structure.getfield.mismatch", new String[]{fieldName, "String", value.getType().toString()});
      }
   }

   public char[] getSecret(String field) {
      DataValue value = this.getField(field);
      if (value instanceof SecretValue) {
         return ((SecretValue)value).getValue();
      } else {
         throw new CoreException("vapi.data.structure.getfield.mismatch", new String[]{field, "Secret", value.getType().toString()});
      }
   }

   public OptionalValue getOptional(String field) {
      DataValue value = this.getField(field);
      if (value instanceof OptionalValue) {
         return (OptionalValue)value;
      } else {
         throw new CoreException("vapi.data.structure.getfield.mismatch", new String[]{field, "Optional", value.getType().toString()});
      }
   }

   public ListValue getList(String field) {
      DataValue value = this.getField(field);
      if (value instanceof ListValue) {
         return (ListValue)value;
      } else {
         throw new CoreException("vapi.data.structure.getfield.mismatch", new String[]{field, "List", value.getType().toString()});
      }
   }

   public StructValue getStruct(String field) {
      DataValue value = this.getField(field);
      if (value instanceof StructValue) {
         return (StructValue)value;
      } else {
         throw new CoreException("vapi.data.structure.getfield.mismatch", new String[]{field, "Struct", value.getType().toString()});
      }
   }

   public void setField(String field, DataValue value) {
      if (field != null && value != null) {
         this.fields.put(field, value);
      } else {
         throw new CoreException("vapi.data.structure.setfield.null", new String[]{field});
      }
   }

   public void setField(String field, long value) {
      this.setField(field, (DataValue)(new IntegerValue(value)));
   }

   public void setField(String field, boolean value) {
      this.setField(field, (DataValue)BooleanValue.getInstance(value));
   }

   public void setField(String field, double value) {
      this.setField(field, (DataValue)(new DoubleValue(value)));
   }

   public void setField(String field, String value) {
      this.setField(field, (DataValue)(new StringValue(value)));
   }

   public void setField(String field, char[] value) {
      this.setField(field, (DataValue)(new SecretValue(value)));
   }

   public void setOptionalField(String field, Long value) {
      this.setField(field, (DataValue)(new OptionalValue(value)));
   }

   public void setOptionalField(String field, Boolean value) {
      this.setField(field, (DataValue)(new OptionalValue(value)));
   }

   public void setOptionalField(String field, Double value) {
      this.setField(field, (DataValue)(new OptionalValue(value)));
   }

   public void setOptionalField(String field, String value) {
      this.setField(field, (DataValue)(new OptionalValue(value)));
   }

   public void setOptionalField(String field, long value) {
      this.setField(field, (DataValue)(new OptionalValue(value)));
   }

   public void setOptionalField(String field, boolean value) {
      this.setField(field, (DataValue)(new OptionalValue(value)));
   }

   public void setOptionalField(String field, double value) {
      this.setField(field, (DataValue)(new OptionalValue(value)));
   }

   public boolean equals(Object other) {
      if (!StructValue.class.isInstance(other)) {
         return false;
      } else {
         StructValue strOther = (StructValue)other;
         return !strOther.name.equals(this.name) ? false : this.fields.equals(strOther.fields);
      }
   }

   public int hashCode() {
      int hash = 17 + this.name.hashCode();
      hash = hash * 31 + this.fields.hashCode();
      return hash;
   }

   public String toString() {
      return this.name + " => " + this.fields.toString();
   }

   public void accept(ValueVisitor visitor) {
      visitor.visit(this);
   }

   public StructValue copy() {
      StructValue result = new StructValue(this.name);
      Iterator i$ = this.fields.keySet().iterator();

      while(i$.hasNext()) {
         String field = (String)i$.next();
         result.setField(field, this.getField(field).copy());
      }

      return result;
   }
}
