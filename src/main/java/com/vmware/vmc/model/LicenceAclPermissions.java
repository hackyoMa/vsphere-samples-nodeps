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

public final class LicenceAclPermissions implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private DataPermissions dataPermission;
   private Boolean isLicensed;
   private InteractionPermissions accessPermission;
   protected final StructValue __dynamicStructureFields;

   public LicenceAclPermissions() {
      this(createEmptyStructValue());
   }

   protected LicenceAclPermissions(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public DataPermissions getDataPermission() {
      return this.dataPermission;
   }

   public void setDataPermission(DataPermissions dataPermission) {
      this.dataPermission = dataPermission;
   }

   public Boolean getIsLicensed() {
      return this.isLicensed;
   }

   public void setIsLicensed(Boolean isLicensed) {
      this.isLicensed = isLicensed;
   }

   public InteractionPermissions getAccessPermission() {
      return this.accessPermission;
   }

   public void setAccessPermission(InteractionPermissions accessPermission) {
      this.accessPermission = accessPermission;
   }

   public StructType _getType() {
      return StructDefinitions.licenceAclPermissions;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("dataPermission", BindingsUtil.toDataValue(this.dataPermission, this._getType().getField("dataPermission")));
      structValue.setField("isLicensed", BindingsUtil.toDataValue(this.isLicensed, this._getType().getField("isLicensed")));
      structValue.setField("accessPermission", BindingsUtil.toDataValue(this.accessPermission, this._getType().getField("accessPermission")));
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
      return StructDefinitions.licenceAclPermissions;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static LicenceAclPermissions _newInstance(StructValue structValue) {
      return new LicenceAclPermissions(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.licenceAclPermissions.getName());
   }

   public static final class Builder {
      private DataPermissions dataPermission;
      private Boolean isLicensed;
      private InteractionPermissions accessPermission;

      public LicenceAclPermissions.Builder setDataPermission(DataPermissions dataPermission) {
         this.dataPermission = dataPermission;
         return this;
      }

      public LicenceAclPermissions.Builder setIsLicensed(Boolean isLicensed) {
         this.isLicensed = isLicensed;
         return this;
      }

      public LicenceAclPermissions.Builder setAccessPermission(InteractionPermissions accessPermission) {
         this.accessPermission = accessPermission;
         return this;
      }

      public LicenceAclPermissions build() {
         LicenceAclPermissions result = new LicenceAclPermissions();
         result.setDataPermission(this.dataPermission);
         result.setIsLicensed(this.isLicensed);
         result.setAccessPermission(this.accessPermission);
         return result;
      }
   }
}
