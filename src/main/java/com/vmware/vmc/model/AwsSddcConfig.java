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

public final class AwsSddcConfig implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   public static final String _TYPE_IDENTIFIER = "AWS";
   private String region;
   private String vpcName;
   private String name;
   private List<AccountLinkSddcConfig> accountLinkSddcConfig;
   private String vxlanSubnet;
   private String vpcCidr;
   private String provider;
   private String ssoDomain;
   private long numHosts;
   private String deploymentType;
   protected final StructValue __dynamicStructureFields;

   public AwsSddcConfig() {
      this(createEmptyStructValue());
   }

   protected AwsSddcConfig(StructValue __dynamicStructureFields) {
      this.provider = "AWS";
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getRegion() {
      return this.region;
   }

   public void setRegion(String region) {
      this.region = region;
   }

   public String getVpcName() {
      return this.vpcName;
   }

   public void setVpcName(String vpcName) {
      this.vpcName = vpcName;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String name) {
      this.name = name;
   }

   public List<AccountLinkSddcConfig> getAccountLinkSddcConfig() {
      return this.accountLinkSddcConfig;
   }

   public void setAccountLinkSddcConfig(List<AccountLinkSddcConfig> accountLinkSddcConfig) {
      this.accountLinkSddcConfig = accountLinkSddcConfig;
   }

   public String getVxlanSubnet() {
      return this.vxlanSubnet;
   }

   public void setVxlanSubnet(String vxlanSubnet) {
      this.vxlanSubnet = vxlanSubnet;
   }

   public String getVpcCidr() {
      return this.vpcCidr;
   }

   public void setVpcCidr(String vpcCidr) {
      this.vpcCidr = vpcCidr;
   }

   public String getProvider() {
      return this.provider;
   }

   public void setProvider(String provider) {
      this.provider = provider;
   }

   public String getSsoDomain() {
      return this.ssoDomain;
   }

   public void setSsoDomain(String ssoDomain) {
      this.ssoDomain = ssoDomain;
   }

   public long getNumHosts() {
      return this.numHosts;
   }

   public void setNumHosts(long numHosts) {
      this.numHosts = numHosts;
   }

   public String getDeploymentType() {
      return this.deploymentType;
   }

   public void setDeploymentType(String deploymentType) {
      this.deploymentType = deploymentType;
   }

   public StructType _getType() {
      return StructDefinitions.awsSddcConfig;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("region", BindingsUtil.toDataValue(this.region, this._getType().getField("region")));
      structValue.setField("vpc_name", BindingsUtil.toDataValue(this.vpcName, this._getType().getField("vpc_name")));
      structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
      structValue.setField("account_link_sddc_config", BindingsUtil.toDataValue(this.accountLinkSddcConfig, this._getType().getField("account_link_sddc_config")));
      structValue.setField("vxlan_subnet", BindingsUtil.toDataValue(this.vxlanSubnet, this._getType().getField("vxlan_subnet")));
      structValue.setField("vpc_cidr", BindingsUtil.toDataValue(this.vpcCidr, this._getType().getField("vpc_cidr")));
      structValue.setField("provider", BindingsUtil.toDataValue(this.provider, this._getType().getField("provider")));
      structValue.setField("sso_domain", BindingsUtil.toDataValue(this.ssoDomain, this._getType().getField("sso_domain")));
      structValue.setField("num_hosts", BindingsUtil.toDataValue(this.numHosts, this._getType().getField("num_hosts")));
      structValue.setField("deployment_type", BindingsUtil.toDataValue(this.deploymentType, this._getType().getField("deployment_type")));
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
      return StructDefinitions.awsSddcConfig;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static AwsSddcConfig _newInstance(StructValue structValue) {
      return new AwsSddcConfig(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.awsSddcConfig.getName());
   }

   public static final class Builder {
      private String region;
      private String vpcName;
      private String name;
      private List<AccountLinkSddcConfig> accountLinkSddcConfig;
      private String vxlanSubnet;
      private String vpcCidr;
      private String provider;
      private String ssoDomain;
      private long numHosts;
      private String deploymentType;

      public Builder(String region, String name, String provider, long numHosts) {
         this.region = region;
         this.name = name;
         this.provider = provider;
         this.numHosts = numHosts;
      }

      public AwsSddcConfig.Builder setVpcName(String vpcName) {
         this.vpcName = vpcName;
         return this;
      }

      public AwsSddcConfig.Builder setAccountLinkSddcConfig(List<AccountLinkSddcConfig> accountLinkSddcConfig) {
         this.accountLinkSddcConfig = accountLinkSddcConfig;
         return this;
      }

      public AwsSddcConfig.Builder setVxlanSubnet(String vxlanSubnet) {
         this.vxlanSubnet = vxlanSubnet;
         return this;
      }

      public AwsSddcConfig.Builder setVpcCidr(String vpcCidr) {
         this.vpcCidr = vpcCidr;
         return this;
      }

      public AwsSddcConfig.Builder setSsoDomain(String ssoDomain) {
         this.ssoDomain = ssoDomain;
         return this;
      }

      public AwsSddcConfig.Builder setDeploymentType(String deploymentType) {
         this.deploymentType = deploymentType;
         return this;
      }

      public AwsSddcConfig build() {
         AwsSddcConfig result = new AwsSddcConfig();
         result.setRegion(this.region);
         result.setVpcName(this.vpcName);
         result.setName(this.name);
         result.setAccountLinkSddcConfig(this.accountLinkSddcConfig);
         result.setVxlanSubnet(this.vxlanSubnet);
         result.setVpcCidr(this.vpcCidr);
         result.setProvider(this.provider);
         result.setSsoDomain(this.ssoDomain);
         result.setNumHosts(this.numHosts);
         result.setDeploymentType(this.deploymentType);
         return result;
      }
   }
}
