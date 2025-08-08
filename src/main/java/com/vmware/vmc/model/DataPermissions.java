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

public final class DataPermissions implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private Boolean savePermission;
   private Boolean publishPermission;
   protected final StructValue __dynamicStructureFields;

   public DataPermissions() {
      this(createEmptyStructValue());
   }

   protected DataPermissions(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public Boolean getSavePermission() {
      return this.savePermission;
   }

   public void setSavePermission(Boolean savePermission) {
      this.savePermission = savePermission;
   }

   public Boolean getPublishPermission() {
      return this.publishPermission;
   }

   public void setPublishPermission(Boolean publishPermission) {
      this.publishPermission = publishPermission;
   }

   public StructType _getType() {
      return StructDefinitions.dataPermissions;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("savePermission", BindingsUtil.toDataValue(this.savePermission, this._getType().getField("savePermission")));
      structValue.setField("publishPermission", BindingsUtil.toDataValue(this.publishPermission, this._getType().getField("publishPermission")));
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
      return StructDefinitions.dataPermissions;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static DataPermissions _newInstance(StructValue structValue) {
      return new DataPermissions(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.dataPermissions.getName());
   }

   public static final class Builder {
      private Boolean savePermission;
      private Boolean publishPermission;

      public DataPermissions.Builder setSavePermission(Boolean savePermission) {
         this.savePermission = savePermission;
         return this;
      }

      public DataPermissions.Builder setPublishPermission(Boolean publishPermission) {
         this.publishPermission = publishPermission;
         return this;
      }

      public DataPermissions build() {
         DataPermissions result = new DataPermissions();
         result.setSavePermission(this.savePermission);
         result.setPublishPermission(this.publishPermission);
         return result;
      }
   }
}
