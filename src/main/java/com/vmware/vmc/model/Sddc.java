package com.vmware.vmc.model;

import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.util.Calendar;
import java.util.Set;
import org.apache.commons.lang.Validate;

public final class Sddc implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   public static final String SDDC_STATE_DEPLOYING = "DEPLOYING";
   public static final String SDDC_STATE_READY = "READY";
   public static final String SDDC_STATE_DELETING = "DELETING";
   public static final String SDDC_STATE_DELETION_FAILED = "DELETION_FAILED";
   public static final String SDDC_STATE_DELETED = "DELETED";
   public static final String SDDC_STATE_FAILED = "FAILED";
   public static final String PROVIDER_AWS = "AWS";
   private Calendar updated;
   private String userId;
   private String updatedByUserId;
   private Calendar created;
   private long version;
   private String updatedByUserName;
   private String userName;
   private String id;
   private String sddcType;
   private String name;
   private String sddcState;
   private String provider;
   private Calendar expirationDate;
   private String orgId;
   private AwsSddcResourceConfig resourceConfig;
   protected final StructValue __dynamicStructureFields;

   public Sddc() {
      this(createEmptyStructValue());
   }

   protected Sddc(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public Calendar getUpdated() {
      return this.updated;
   }

   public void setUpdated(Calendar updated) {
      this.updated = updated;
   }

   public String getUserId() {
      return this.userId;
   }

   public void setUserId(String userId) {
      this.userId = userId;
   }

   public String getUpdatedByUserId() {
      return this.updatedByUserId;
   }

   public void setUpdatedByUserId(String updatedByUserId) {
      this.updatedByUserId = updatedByUserId;
   }

   public Calendar getCreated() {
      return this.created;
   }

   public void setCreated(Calendar created) {
      this.created = created;
   }

   public long getVersion() {
      return this.version;
   }

   public void setVersion(long version) {
      this.version = version;
   }

   public String getUpdatedByUserName() {
      return this.updatedByUserName;
   }

   public void setUpdatedByUserName(String updatedByUserName) {
      this.updatedByUserName = updatedByUserName;
   }

   public String getUserName() {
      return this.userName;
   }

   public void setUserName(String userName) {
      this.userName = userName;
   }

   public String getId() {
      return this.id;
   }

   public void setId(String id) {
      this.id = id;
   }

   public String getSddcType() {
      return this.sddcType;
   }

   public void setSddcType(String sddcType) {
      this.sddcType = sddcType;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String name) {
      this.name = name;
   }

   public String getSddcState() {
      return this.sddcState;
   }

   public void setSddcState(String sddcState) {
      this.sddcState = sddcState;
   }

   public String getProvider() {
      return this.provider;
   }

   public void setProvider(String provider) {
      this.provider = provider;
   }

   public Calendar getExpirationDate() {
      return this.expirationDate;
   }

   public void setExpirationDate(Calendar expirationDate) {
      this.expirationDate = expirationDate;
   }

   public String getOrgId() {
      return this.orgId;
   }

   public void setOrgId(String orgId) {
      this.orgId = orgId;
   }

   public AwsSddcResourceConfig getResourceConfig() {
      return this.resourceConfig;
   }

   public void setResourceConfig(AwsSddcResourceConfig resourceConfig) {
      this.resourceConfig = resourceConfig;
   }

   public StructType _getType() {
      return StructDefinitions.sddc;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("updated", BindingsUtil.toDataValue(this.updated, this._getType().getField("updated")));
      structValue.setField("user_id", BindingsUtil.toDataValue(this.userId, this._getType().getField("user_id")));
      structValue.setField("updated_by_user_id", BindingsUtil.toDataValue(this.updatedByUserId, this._getType().getField("updated_by_user_id")));
      structValue.setField("created", BindingsUtil.toDataValue(this.created, this._getType().getField("created")));
      structValue.setField("version", BindingsUtil.toDataValue(this.version, this._getType().getField("version")));
      structValue.setField("updated_by_user_name", BindingsUtil.toDataValue(this.updatedByUserName, this._getType().getField("updated_by_user_name")));
      structValue.setField("user_name", BindingsUtil.toDataValue(this.userName, this._getType().getField("user_name")));
      structValue.setField("id", BindingsUtil.toDataValue(this.id, this._getType().getField("id")));
      structValue.setField("sddc_type", BindingsUtil.toDataValue(this.sddcType, this._getType().getField("sddc_type")));
      structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
      structValue.setField("sddc_state", BindingsUtil.toDataValue(this.sddcState, this._getType().getField("sddc_state")));
      structValue.setField("provider", BindingsUtil.toDataValue(this.provider, this._getType().getField("provider")));
      structValue.setField("expiration_date", BindingsUtil.toDataValue(this.expirationDate, this._getType().getField("expiration_date")));
      structValue.setField("org_id", BindingsUtil.toDataValue(this.orgId, this._getType().getField("org_id")));
      structValue.setField("resource_config", BindingsUtil.toDataValue(this.resourceConfig, this._getType().getField("resource_config")));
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
      return StructDefinitions.sddc;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static Sddc _newInstance(StructValue structValue) {
      return new Sddc(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.sddc.getName());
   }

   public static final class Builder {
      private Calendar updated;
      private String userId;
      private String updatedByUserId;
      private Calendar created;
      private long version;
      private String updatedByUserName;
      private String userName;
      private String id;
      private String sddcType;
      private String name;
      private String sddcState;
      private String provider;
      private Calendar expirationDate;
      private String orgId;
      private AwsSddcResourceConfig resourceConfig;

      public Builder(Calendar updated, String userId, String updatedByUserId, Calendar created, long version, String userName, String id) {
         this.updated = updated;
         this.userId = userId;
         this.updatedByUserId = updatedByUserId;
         this.created = created;
         this.version = version;
         this.userName = userName;
         this.id = id;
      }

      public Sddc.Builder setUpdatedByUserName(String updatedByUserName) {
         this.updatedByUserName = updatedByUserName;
         return this;
      }

      public Sddc.Builder setSddcType(String sddcType) {
         this.sddcType = sddcType;
         return this;
      }

      public Sddc.Builder setName(String name) {
         this.name = name;
         return this;
      }

      public Sddc.Builder setSddcState(String sddcState) {
         this.sddcState = sddcState;
         return this;
      }

      public Sddc.Builder setProvider(String provider) {
         this.provider = provider;
         return this;
      }

      public Sddc.Builder setExpirationDate(Calendar expirationDate) {
         this.expirationDate = expirationDate;
         return this;
      }

      public Sddc.Builder setOrgId(String orgId) {
         this.orgId = orgId;
         return this;
      }

      public Sddc.Builder setResourceConfig(AwsSddcResourceConfig resourceConfig) {
         this.resourceConfig = resourceConfig;
         return this;
      }

      public Sddc build() {
         Sddc result = new Sddc();
         result.setUpdated(this.updated);
         result.setUserId(this.userId);
         result.setUpdatedByUserId(this.updatedByUserId);
         result.setCreated(this.created);
         result.setVersion(this.version);
         result.setUpdatedByUserName(this.updatedByUserName);
         result.setUserName(this.userName);
         result.setId(this.id);
         result.setSddcType(this.sddcType);
         result.setName(this.name);
         result.setSddcState(this.sddcState);
         result.setProvider(this.provider);
         result.setExpirationDate(this.expirationDate);
         result.setOrgId(this.orgId);
         result.setResourceConfig(this.resourceConfig);
         return result;
      }
   }
}
