package com.vmware.vapi.std;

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

public final class DynamicID implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String type;
   private String id;
   protected final StructValue __dynamicStructureFields;

   public DynamicID(String type, String id) {
      this(createEmptyStructValue(), type, id);
   }

   public DynamicID() {
      this(createEmptyStructValue());
   }

   protected DynamicID(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   protected DynamicID(StructValue __dynamicStructureFields, String type, String id) {
      this(__dynamicStructureFields);
      this.type = type;
      this.id = id;
   }

   public String getType() {
      return this.type;
   }

   public void setType(String type) {
      this.type = type;
   }

   public String getId() {
      return this.id;
   }

   public void setId(String id) {
      this.id = id;
   }

   public StructType _getType() {
      return StructDefinitions.dynamicID;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
      structValue.setField("id", BindingsUtil.toDataValue(this.id, this._getType().getField("id")));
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
      return StructDefinitions.dynamicID;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static DynamicID _newInstance(StructValue structValue) {
      return new DynamicID(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.dynamicID.getName());
   }

   public static final class Builder {
      private String type;
      private String id;

      public Builder(String type, String id) {
         this.type = type;
         this.id = id;
      }

      public DynamicID build() {
         DynamicID result = new DynamicID();
         result.setType(this.type);
         result.setId(this.id);
         return result;
      }
   }
}
