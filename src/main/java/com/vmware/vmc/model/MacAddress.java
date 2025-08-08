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

public final class MacAddress implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private Long edgeVmHaIndex;
   private String value;
   protected final StructValue __dynamicStructureFields;

   public MacAddress() {
      this(createEmptyStructValue());
   }

   protected MacAddress(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public Long getEdgeVmHaIndex() {
      return this.edgeVmHaIndex;
   }

   public void setEdgeVmHaIndex(Long edgeVmHaIndex) {
      this.edgeVmHaIndex = edgeVmHaIndex;
   }

   public String getValue() {
      return this.value;
   }

   public void setValue(String value) {
      this.value = value;
   }

   public StructType _getType() {
      return StructDefinitions.macAddress;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("edgeVmHaIndex", BindingsUtil.toDataValue(this.edgeVmHaIndex, this._getType().getField("edgeVmHaIndex")));
      structValue.setField("value", BindingsUtil.toDataValue(this.value, this._getType().getField("value")));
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
      return StructDefinitions.macAddress;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static MacAddress _newInstance(StructValue structValue) {
      return new MacAddress(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.macAddress.getName());
   }

   public static final class Builder {
      private Long edgeVmHaIndex;
      private String value;

      public MacAddress.Builder setEdgeVmHaIndex(Long edgeVmHaIndex) {
         this.edgeVmHaIndex = edgeVmHaIndex;
         return this;
      }

      public MacAddress.Builder setValue(String value) {
         this.value = value;
         return this;
      }

      public MacAddress build() {
         MacAddress result = new MacAddress();
         result.setEdgeVmHaIndex(this.edgeVmHaIndex);
         result.setValue(this.value);
         return result;
      }
   }
}
