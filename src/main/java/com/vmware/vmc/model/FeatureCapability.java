package com.vmware.vmc.model;

import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.util.List;
import java.util.Set;
import org.apache.commons.lang.Validate;

public final class FeatureCapability implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private List<KeyValueAttributes> configurationLimits;
   private Boolean isSupported;
   private String service;
   private LicenceAclPermissions permission;
   protected final StructValue __dynamicStructureFields;

   public FeatureCapability() {
      this(createEmptyStructValue());
   }

   protected FeatureCapability(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public List<KeyValueAttributes> getConfigurationLimits() {
      return this.configurationLimits;
   }

   public void setConfigurationLimits(List<KeyValueAttributes> configurationLimits) {
      this.configurationLimits = configurationLimits;
   }

   public Boolean getIsSupported() {
      return this.isSupported;
   }

   public void setIsSupported(Boolean isSupported) {
      this.isSupported = isSupported;
   }

   public String getService() {
      return this.service;
   }

   public void setService(String service) {
      this.service = service;
   }

   public LicenceAclPermissions getPermission() {
      return this.permission;
   }

   public void setPermission(LicenceAclPermissions permission) {
      this.permission = permission;
   }

   public StructType _getType() {
      return StructDefinitions.featureCapability;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("configurationLimits", BindingsUtil.toDataValue(this.configurationLimits, this._getType().getField("configurationLimits")));
      structValue.setField("isSupported", BindingsUtil.toDataValue(this.isSupported, this._getType().getField("isSupported")));
      structValue.setField("service", BindingsUtil.toDataValue(this.service, this._getType().getField("service")));
      structValue.setField("permission", BindingsUtil.toDataValue(this.permission, this._getType().getField("permission")));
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
      return StructDefinitions.featureCapability;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static FeatureCapability _newInstance(StructValue structValue) {
      return new FeatureCapability(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.featureCapability.getName());
   }

   public static final class Builder {
      private List<KeyValueAttributes> configurationLimits;
      private Boolean isSupported;
      private String service;
      private LicenceAclPermissions permission;

      public FeatureCapability.Builder setConfigurationLimits(List<KeyValueAttributes> configurationLimits) {
         this.configurationLimits = configurationLimits;
         return this;
      }

      public FeatureCapability.Builder setIsSupported(Boolean isSupported) {
         this.isSupported = isSupported;
         return this;
      }

      public FeatureCapability.Builder setService(String service) {
         this.service = service;
         return this;
      }

      public FeatureCapability.Builder setPermission(LicenceAclPermissions permission) {
         this.permission = permission;
         return this;
      }

      public FeatureCapability build() {
         FeatureCapability result = new FeatureCapability();
         result.setConfigurationLimits(this.configurationLimits);
         result.setIsSupported(this.isSupported);
         result.setService(this.service);
         result.setPermission(this.permission);
         return result;
      }
   }
}
