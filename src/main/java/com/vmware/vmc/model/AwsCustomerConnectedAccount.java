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

public final class AwsCustomerConnectedAccount implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private Calendar updated;
   private String userId;
   private String updatedByUserId;
   private Calendar created;
   private long version;
   private String updatedByUserName;
   private String userName;
   private String id;
   private String policyPayerArn;
   private String accountNumber;
   private String policyExternalId;
   private Structure regionToAzToShadowMapping;
   private String orgId;
   private String cfStackName;
   private String policyServiceArn;
   protected final StructValue __dynamicStructureFields;

   public AwsCustomerConnectedAccount() {
      this(createEmptyStructValue());
   }

   protected AwsCustomerConnectedAccount(StructValue __dynamicStructureFields) {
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

   public String getPolicyPayerArn() {
      return this.policyPayerArn;
   }

   public void setPolicyPayerArn(String policyPayerArn) {
      this.policyPayerArn = policyPayerArn;
   }

   public String getAccountNumber() {
      return this.accountNumber;
   }

   public void setAccountNumber(String accountNumber) {
      this.accountNumber = accountNumber;
   }

   public String getPolicyExternalId() {
      return this.policyExternalId;
   }

   public void setPolicyExternalId(String policyExternalId) {
      this.policyExternalId = policyExternalId;
   }

   public Structure getRegionToAzToShadowMapping() {
      return this.regionToAzToShadowMapping;
   }

   public void setRegionToAzToShadowMapping(Structure regionToAzToShadowMapping) {
      this.regionToAzToShadowMapping = regionToAzToShadowMapping;
   }

   public String getOrgId() {
      return this.orgId;
   }

   public void setOrgId(String orgId) {
      this.orgId = orgId;
   }

   public String getCfStackName() {
      return this.cfStackName;
   }

   public void setCfStackName(String cfStackName) {
      this.cfStackName = cfStackName;
   }

   public String getPolicyServiceArn() {
      return this.policyServiceArn;
   }

   public void setPolicyServiceArn(String policyServiceArn) {
      this.policyServiceArn = policyServiceArn;
   }

   public StructType _getType() {
      return StructDefinitions.awsCustomerConnectedAccount;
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
      structValue.setField("policy_payer_arn", BindingsUtil.toDataValue(this.policyPayerArn, this._getType().getField("policy_payer_arn")));
      structValue.setField("account_number", BindingsUtil.toDataValue(this.accountNumber, this._getType().getField("account_number")));
      structValue.setField("policy_external_id", BindingsUtil.toDataValue(this.policyExternalId, this._getType().getField("policy_external_id")));
      structValue.setField("region_to_az_to_shadow_mapping", BindingsUtil.toDataValue(this.regionToAzToShadowMapping, this._getType().getField("region_to_az_to_shadow_mapping")));
      structValue.setField("org_id", BindingsUtil.toDataValue(this.orgId, this._getType().getField("org_id")));
      structValue.setField("cf_stack_name", BindingsUtil.toDataValue(this.cfStackName, this._getType().getField("cf_stack_name")));
      structValue.setField("policy_service_arn", BindingsUtil.toDataValue(this.policyServiceArn, this._getType().getField("policy_service_arn")));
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
      return StructDefinitions.awsCustomerConnectedAccount;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static AwsCustomerConnectedAccount _newInstance(StructValue structValue) {
      return new AwsCustomerConnectedAccount(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.awsCustomerConnectedAccount.getName());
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
      private String policyPayerArn;
      private String accountNumber;
      private String policyExternalId;
      private Structure regionToAzToShadowMapping;
      private String orgId;
      private String cfStackName;
      private String policyServiceArn;

      public Builder(Calendar updated, String userId, String updatedByUserId, Calendar created, long version, String userName, String id) {
         this.updated = updated;
         this.userId = userId;
         this.updatedByUserId = updatedByUserId;
         this.created = created;
         this.version = version;
         this.userName = userName;
         this.id = id;
      }

      public AwsCustomerConnectedAccount.Builder setUpdatedByUserName(String updatedByUserName) {
         this.updatedByUserName = updatedByUserName;
         return this;
      }

      public AwsCustomerConnectedAccount.Builder setPolicyPayerArn(String policyPayerArn) {
         this.policyPayerArn = policyPayerArn;
         return this;
      }

      public AwsCustomerConnectedAccount.Builder setAccountNumber(String accountNumber) {
         this.accountNumber = accountNumber;
         return this;
      }

      public AwsCustomerConnectedAccount.Builder setPolicyExternalId(String policyExternalId) {
         this.policyExternalId = policyExternalId;
         return this;
      }

      public AwsCustomerConnectedAccount.Builder setRegionToAzToShadowMapping(Structure regionToAzToShadowMapping) {
         this.regionToAzToShadowMapping = regionToAzToShadowMapping;
         return this;
      }

      public AwsCustomerConnectedAccount.Builder setOrgId(String orgId) {
         this.orgId = orgId;
         return this;
      }

      public AwsCustomerConnectedAccount.Builder setCfStackName(String cfStackName) {
         this.cfStackName = cfStackName;
         return this;
      }

      public AwsCustomerConnectedAccount.Builder setPolicyServiceArn(String policyServiceArn) {
         this.policyServiceArn = policyServiceArn;
         return this;
      }

      public AwsCustomerConnectedAccount build() {
         AwsCustomerConnectedAccount result = new AwsCustomerConnectedAccount();
         result.setUpdated(this.updated);
         result.setUserId(this.userId);
         result.setUpdatedByUserId(this.updatedByUserId);
         result.setCreated(this.created);
         result.setVersion(this.version);
         result.setUpdatedByUserName(this.updatedByUserName);
         result.setUserName(this.userName);
         result.setId(this.id);
         result.setPolicyPayerArn(this.policyPayerArn);
         result.setAccountNumber(this.accountNumber);
         result.setPolicyExternalId(this.policyExternalId);
         result.setRegionToAzToShadowMapping(this.regionToAzToShadowMapping);
         result.setOrgId(this.orgId);
         result.setCfStackName(this.cfStackName);
         result.setPolicyServiceArn(this.policyServiceArn);
         return result;
      }
   }
}
