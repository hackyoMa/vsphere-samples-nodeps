package com.vmware.vapi.metadata.metamodel;

import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.util.Set;
import org.apache.commons.lang.Validate;

public final class UserDefinedType implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String resourceType;
   private String resourceId;
   protected final StructValue __dynamicStructureFields;

   public UserDefinedType() {
      this(createEmptyStructValue());
   }

   protected UserDefinedType(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getResourceType() {
      return this.resourceType;
   }

   public void setResourceType(String resourceType) {
      this.resourceType = resourceType;
   }

   public String getResourceId() {
      return this.resourceId;
   }

   public void setResourceId(String resourceId) {
      this.resourceId = resourceId;
   }

   public StructType _getType() {
      return StructDefinitions.userDefinedType;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("resource_type", BindingsUtil.toDataValue(this.resourceType, this._getType().getField("resource_type")));
      structValue.setField("resource_id", BindingsUtil.toDataValue(this.resourceId, this._getType().getField("resource_id")));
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

   public boolean _hasTypeNameOf(Class<? extends com.vmware.vapi.bindings.Structure> clazz) {
      return BindingsUtil.hasTypeNameOf(this.__dynamicStructureFields, clazz);
   }

   public <T extends com.vmware.vapi.bindings.Structure> T _convertTo(Class<T> clazz) {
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
      return StructDefinitions.userDefinedType;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static UserDefinedType _newInstance(StructValue structValue) {
      return new UserDefinedType(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.userDefinedType.getName());
   }

   public static final class Builder {
      private String resourceType;
      private String resourceId;

      public Builder(String resourceType, String resourceId) {
         this.resourceType = resourceType;
         this.resourceId = resourceId;
      }

      public UserDefinedType build() {
         UserDefinedType result = new UserDefinedType();
         result.setResourceType(this.resourceType);
         result.setResourceId(this.resourceId);
         return result;
      }
   }
}
