package com.vmware.vmc.model;

import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.util.Set;
import org.apache.commons.lang.Validate;

public final class KeyValueAttributes implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String value;
   private String key;
   protected final StructValue __dynamicStructureFields;

   public KeyValueAttributes() {
      this(createEmptyStructValue());
   }

   protected KeyValueAttributes(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getValue() {
      return this.value;
   }

   public void setValue(String value) {
      this.value = value;
   }

   public String getKey() {
      return this.key;
   }

   public void setKey(String key) {
      this.key = key;
   }

   public StructType _getType() {
      return StructDefinitions.keyValueAttributes;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("value", BindingsUtil.toDataValue(this.value, this._getType().getField("value")));
      structValue.setField("key", BindingsUtil.toDataValue(this.key, this._getType().getField("key")));
   }

   public void _validate() {
      this._getType().validate(this._getDataValue());
   }

   public boolean equals(Object obj) {
      return BindingsUtil.areEqual(this, obj);
   }

   public int hashCode() {
      return BindingsUtil.computeHashCode(this);
   }

   public String toString() {
      return BindingsUtil.convertToString(this, this.__dynamicStructureFields);
   }

   public boolean _hasTypeNameOf(Class<? extends Structure> clazz) {
      return BindingsUtil.hasTypeNameOf(this.__dynamicStructureFields, clazz);
   }

   public <T extends Structure> T _convertTo(Class<T> clazz) {
      return BindingsUtil.convertTo(this, clazz);
   }

   public void _setDynamicField(String fieldName, DataValue fieldValue) {
      if (this._getType().getFieldNames().contains(fieldName)) {
         throw new BindingsException("The structure contains static field with name " + fieldName);
      } else {
         this.__dynamicStructureFields.setField(fieldName, fieldValue);
      }
   }

   public DataValue _getDynamicField(String fieldName) {
      if (!this.__dynamicStructureFields.getFieldNames().contains(fieldName)) {
         throw new BindingsException("The structure doesn't contain dynamic field with name " + fieldName);
      } else {
         return this.__dynamicStructureFields.getField(fieldName);
      }
   }

   public Set<String> _getDynamicFieldNames() {
      return this.__dynamicStructureFields.getFieldNames();
   }

   public static StructType _getClassType() {
      return StructDefinitions.keyValueAttributes;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static KeyValueAttributes _newInstance(StructValue structValue) {
      return new KeyValueAttributes(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.keyValueAttributes.getName());
   }

   public static final class Builder {
      private String value;
      private String key;

      public KeyValueAttributes.Builder setValue(String value) {
         this.value = value;
         return this;
      }

      public KeyValueAttributes.Builder setKey(String key) {
         this.key = key;
         return this;
      }

      public KeyValueAttributes build() {
         KeyValueAttributes result = new KeyValueAttributes();
         result.setValue(this.value);
         result.setKey(this.key);
         return result;
      }
   }
}
