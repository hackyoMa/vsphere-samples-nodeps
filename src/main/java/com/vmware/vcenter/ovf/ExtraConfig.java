package com.vmware.vcenter.ovf;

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

public final class ExtraConfig implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String key;
   private String value;
   private String virtualSystemId;
   protected final StructValue __dynamicStructureFields;

   public ExtraConfig() {
      this(createEmptyStructValue());
   }

   protected ExtraConfig(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getKey() {
      return this.key;
   }

   public void setKey(String key) {
      this.key = key;
   }

   public String getValue() {
      return this.value;
   }

   public void setValue(String value) {
      this.value = value;
   }

   public String getVirtualSystemId() {
      return this.virtualSystemId;
   }

   public void setVirtualSystemId(String virtualSystemId) {
      this.virtualSystemId = virtualSystemId;
   }

   public StructType _getType() {
      return StructDefinitions.extraConfig;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("key", BindingsUtil.toDataValue(this.key, this._getType().getField("key")));
      structValue.setField("value", BindingsUtil.toDataValue(this.value, this._getType().getField("value")));
      structValue.setField("virtual_system_id", BindingsUtil.toDataValue(this.virtualSystemId, this._getType().getField("virtual_system_id")));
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
      return StructDefinitions.extraConfig;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static ExtraConfig _newInstance(StructValue structValue) {
      return new ExtraConfig(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.extraConfig.getName());
   }

   public static final class Builder {
      private String key;
      private String value;
      private String virtualSystemId;

      public ExtraConfig.Builder setKey(String key) {
         this.key = key;
         return this;
      }

      public ExtraConfig.Builder setValue(String value) {
         this.value = value;
         return this;
      }

      public ExtraConfig.Builder setVirtualSystemId(String virtualSystemId) {
         this.virtualSystemId = virtualSystemId;
         return this;
      }

      public ExtraConfig build() {
         ExtraConfig result = new ExtraConfig();
         result.setKey(this.key);
         result.setValue(this.value);
         result.setVirtualSystemId(this.virtualSystemId);
         return result;
      }
   }
}
