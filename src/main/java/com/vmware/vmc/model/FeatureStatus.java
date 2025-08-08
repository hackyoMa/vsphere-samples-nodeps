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

public final class FeatureStatus implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String status;
   private Boolean configured;
   private String serverStatus;
   private String publishStatus;
   private String service;
   protected final StructValue __dynamicStructureFields;

   public FeatureStatus() {
      this(createEmptyStructValue());
   }

   protected FeatureStatus(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getStatus() {
      return this.status;
   }

   public void setStatus(String status) {
      this.status = status;
   }

   public Boolean getConfigured() {
      return this.configured;
   }

   public void setConfigured(Boolean configured) {
      this.configured = configured;
   }

   public String getServerStatus() {
      return this.serverStatus;
   }

   public void setServerStatus(String serverStatus) {
      this.serverStatus = serverStatus;
   }

   public String getPublishStatus() {
      return this.publishStatus;
   }

   public void setPublishStatus(String publishStatus) {
      this.publishStatus = publishStatus;
   }

   public String getService() {
      return this.service;
   }

   public void setService(String service) {
      this.service = service;
   }

   public StructType _getType() {
      return StructDefinitions.featureStatus;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("status", BindingsUtil.toDataValue(this.status, this._getType().getField("status")));
      structValue.setField("configured", BindingsUtil.toDataValue(this.configured, this._getType().getField("configured")));
      structValue.setField("serverStatus", BindingsUtil.toDataValue(this.serverStatus, this._getType().getField("serverStatus")));
      structValue.setField("publishStatus", BindingsUtil.toDataValue(this.publishStatus, this._getType().getField("publishStatus")));
      structValue.setField("service", BindingsUtil.toDataValue(this.service, this._getType().getField("service")));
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
      return StructDefinitions.featureStatus;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static FeatureStatus _newInstance(StructValue structValue) {
      return new FeatureStatus(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.featureStatus.getName());
   }

   public static final class Builder {
      private String status;
      private Boolean configured;
      private String serverStatus;
      private String publishStatus;
      private String service;

      public FeatureStatus.Builder setStatus(String status) {
         this.status = status;
         return this;
      }

      public FeatureStatus.Builder setConfigured(Boolean configured) {
         this.configured = configured;
         return this;
      }

      public FeatureStatus.Builder setServerStatus(String serverStatus) {
         this.serverStatus = serverStatus;
         return this;
      }

      public FeatureStatus.Builder setPublishStatus(String publishStatus) {
         this.publishStatus = publishStatus;
         return this;
      }

      public FeatureStatus.Builder setService(String service) {
         this.service = service;
         return this;
      }

      public FeatureStatus build() {
         FeatureStatus result = new FeatureStatus();
         result.setStatus(this.status);
         result.setConfigured(this.configured);
         result.setServerStatus(this.serverStatus);
         result.setPublishStatus(this.publishStatus);
         result.setService(this.service);
         return result;
      }
   }
}
