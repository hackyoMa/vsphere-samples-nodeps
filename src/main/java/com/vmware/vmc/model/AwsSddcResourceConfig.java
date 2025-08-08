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
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;

public final class AwsSddcResourceConfig implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   public static final String _TYPE_IDENTIFIER = "AWS";
   private List<SddcLinkConfig> accountLinkSddcConfig;
   private List<SddcPublicIp> publicIpPool;
   private String region;
   private VpcInfo vpcInfo;
   private Long maxNumPublicIp;
   private VpcInfo vpcInfoPeeredAgent;
   private String backupRestoreBucket;
   private String mgwId;
   private String nsxMgrUrl;
   private String pscManagementIp;
   private String pscUrl;
   private List<String> cgws;
   private List<String> availabilityZones;
   private String managementDs;
   private Map<String, String> customProperties;
   private String cloudPassword;
   private String provider;
   private List<Structure> clusters;
   private String vcManagementIp;
   private List<String> sddcNetworks;
   private String cloudUsername;
   private List<AwsEsxHost> esxHosts;
   private String nsxMgrManagementIp;
   private String vcInstanceId;
   private String esxClusterId;
   private String vcPublicIp;
   private String vcUrl;
   private SddcManifest sddcManifest;
   private String vxlanSubnet;
   private String cloudUserGroup;
   private String managementRp;
   private String witnessAvailabilityZone;
   private String ssoDomain;
   private String deploymentType;
   private Boolean dnsWithManagementVmPrivateIp;
   protected final StructValue __dynamicStructureFields;

   public AwsSddcResourceConfig() {
      this(createEmptyStructValue());
   }

   protected AwsSddcResourceConfig(StructValue __dynamicStructureFields) {
      this.provider = "AWS";
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public List<SddcLinkConfig> getAccountLinkSddcConfig() {
      return this.accountLinkSddcConfig;
   }

   public void setAccountLinkSddcConfig(List<SddcLinkConfig> accountLinkSddcConfig) {
      this.accountLinkSddcConfig = accountLinkSddcConfig;
   }

   public List<SddcPublicIp> getPublicIpPool() {
      return this.publicIpPool;
   }

   public void setPublicIpPool(List<SddcPublicIp> publicIpPool) {
      this.publicIpPool = publicIpPool;
   }

   public String getRegion() {
      return this.region;
   }

   public void setRegion(String region) {
      this.region = region;
   }

   public VpcInfo getVpcInfo() {
      return this.vpcInfo;
   }

   public void setVpcInfo(VpcInfo vpcInfo) {
      this.vpcInfo = vpcInfo;
   }

   public Long getMaxNumPublicIp() {
      return this.maxNumPublicIp;
   }

   public void setMaxNumPublicIp(Long maxNumPublicIp) {
      this.maxNumPublicIp = maxNumPublicIp;
   }

   public VpcInfo getVpcInfoPeeredAgent() {
      return this.vpcInfoPeeredAgent;
   }

   public void setVpcInfoPeeredAgent(VpcInfo vpcInfoPeeredAgent) {
      this.vpcInfoPeeredAgent = vpcInfoPeeredAgent;
   }

   public String getBackupRestoreBucket() {
      return this.backupRestoreBucket;
   }

   public void setBackupRestoreBucket(String backupRestoreBucket) {
      this.backupRestoreBucket = backupRestoreBucket;
   }

   public String getMgwId() {
      return this.mgwId;
   }

   public void setMgwId(String mgwId) {
      this.mgwId = mgwId;
   }

   public String getNsxMgrUrl() {
      return this.nsxMgrUrl;
   }

   public void setNsxMgrUrl(String nsxMgrUrl) {
      this.nsxMgrUrl = nsxMgrUrl;
   }

   public String getPscManagementIp() {
      return this.pscManagementIp;
   }

   public void setPscManagementIp(String pscManagementIp) {
      this.pscManagementIp = pscManagementIp;
   }

   public String getPscUrl() {
      return this.pscUrl;
   }

   public void setPscUrl(String pscUrl) {
      this.pscUrl = pscUrl;
   }

   public List<String> getCgws() {
      return this.cgws;
   }

   public void setCgws(List<String> cgws) {
      this.cgws = cgws;
   }

   public List<String> getAvailabilityZones() {
      return this.availabilityZones;
   }

   public void setAvailabilityZones(List<String> availabilityZones) {
      this.availabilityZones = availabilityZones;
   }

   public String getManagementDs() {
      return this.managementDs;
   }

   public void setManagementDs(String managementDs) {
      this.managementDs = managementDs;
   }

   public Map<String, String> getCustomProperties() {
      return this.customProperties;
   }

   public void setCustomProperties(Map<String, String> customProperties) {
      this.customProperties = customProperties;
   }

   public String getCloudPassword() {
      return this.cloudPassword;
   }

   public void setCloudPassword(String cloudPassword) {
      this.cloudPassword = cloudPassword;
   }

   public String getProvider() {
      return this.provider;
   }

   public void setProvider(String provider) {
      this.provider = provider;
   }

   public List<Structure> getClusters() {
      return this.clusters;
   }

   public void setClusters(List<Structure> clusters) {
      this.clusters = clusters;
   }

   public String getVcManagementIp() {
      return this.vcManagementIp;
   }

   public void setVcManagementIp(String vcManagementIp) {
      this.vcManagementIp = vcManagementIp;
   }

   public List<String> getSddcNetworks() {
      return this.sddcNetworks;
   }

   public void setSddcNetworks(List<String> sddcNetworks) {
      this.sddcNetworks = sddcNetworks;
   }

   public String getCloudUsername() {
      return this.cloudUsername;
   }

   public void setCloudUsername(String cloudUsername) {
      this.cloudUsername = cloudUsername;
   }

   public List<AwsEsxHost> getEsxHosts() {
      return this.esxHosts;
   }

   public void setEsxHosts(List<AwsEsxHost> esxHosts) {
      this.esxHosts = esxHosts;
   }

   public String getNsxMgrManagementIp() {
      return this.nsxMgrManagementIp;
   }

   public void setNsxMgrManagementIp(String nsxMgrManagementIp) {
      this.nsxMgrManagementIp = nsxMgrManagementIp;
   }

   public String getVcInstanceId() {
      return this.vcInstanceId;
   }

   public void setVcInstanceId(String vcInstanceId) {
      this.vcInstanceId = vcInstanceId;
   }

   public String getEsxClusterId() {
      return this.esxClusterId;
   }

   public void setEsxClusterId(String esxClusterId) {
      this.esxClusterId = esxClusterId;
   }

   public String getVcPublicIp() {
      return this.vcPublicIp;
   }

   public void setVcPublicIp(String vcPublicIp) {
      this.vcPublicIp = vcPublicIp;
   }

   public String getVcUrl() {
      return this.vcUrl;
   }

   public void setVcUrl(String vcUrl) {
      this.vcUrl = vcUrl;
   }

   public SddcManifest getSddcManifest() {
      return this.sddcManifest;
   }

   public void setSddcManifest(SddcManifest sddcManifest) {
      this.sddcManifest = sddcManifest;
   }

   public String getVxlanSubnet() {
      return this.vxlanSubnet;
   }

   public void setVxlanSubnet(String vxlanSubnet) {
      this.vxlanSubnet = vxlanSubnet;
   }

   public String getCloudUserGroup() {
      return this.cloudUserGroup;
   }

   public void setCloudUserGroup(String cloudUserGroup) {
      this.cloudUserGroup = cloudUserGroup;
   }

   public String getManagementRp() {
      return this.managementRp;
   }

   public void setManagementRp(String managementRp) {
      this.managementRp = managementRp;
   }

   public String getWitnessAvailabilityZone() {
      return this.witnessAvailabilityZone;
   }

   public void setWitnessAvailabilityZone(String witnessAvailabilityZone) {
      this.witnessAvailabilityZone = witnessAvailabilityZone;
   }

   public String getSsoDomain() {
      return this.ssoDomain;
   }

   public void setSsoDomain(String ssoDomain) {
      this.ssoDomain = ssoDomain;
   }

   public String getDeploymentType() {
      return this.deploymentType;
   }

   public void setDeploymentType(String deploymentType) {
      this.deploymentType = deploymentType;
   }

   public Boolean getDnsWithManagementVmPrivateIp() {
      return this.dnsWithManagementVmPrivateIp;
   }

   public void setDnsWithManagementVmPrivateIp(Boolean dnsWithManagementVmPrivateIp) {
      this.dnsWithManagementVmPrivateIp = dnsWithManagementVmPrivateIp;
   }

   public StructType _getType() {
      return StructDefinitions.awsSddcResourceConfig;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("account_link_sddc_config", BindingsUtil.toDataValue(this.accountLinkSddcConfig, this._getType().getField("account_link_sddc_config")));
      structValue.setField("public_ip_pool", BindingsUtil.toDataValue(this.publicIpPool, this._getType().getField("public_ip_pool")));
      structValue.setField("region", BindingsUtil.toDataValue(this.region, this._getType().getField("region")));
      structValue.setField("vpc_info", BindingsUtil.toDataValue(this.vpcInfo, this._getType().getField("vpc_info")));
      structValue.setField("max_num_public_ip", BindingsUtil.toDataValue(this.maxNumPublicIp, this._getType().getField("max_num_public_ip")));
      structValue.setField("vpc_info_peered_agent", BindingsUtil.toDataValue(this.vpcInfoPeeredAgent, this._getType().getField("vpc_info_peered_agent")));
      structValue.setField("backup_restore_bucket", BindingsUtil.toDataValue(this.backupRestoreBucket, this._getType().getField("backup_restore_bucket")));
      structValue.setField("mgw_id", BindingsUtil.toDataValue(this.mgwId, this._getType().getField("mgw_id")));
      structValue.setField("nsx_mgr_url", BindingsUtil.toDataValue(this.nsxMgrUrl, this._getType().getField("nsx_mgr_url")));
      structValue.setField("psc_management_ip", BindingsUtil.toDataValue(this.pscManagementIp, this._getType().getField("psc_management_ip")));
      structValue.setField("psc_url", BindingsUtil.toDataValue(this.pscUrl, this._getType().getField("psc_url")));
      structValue.setField("cgws", BindingsUtil.toDataValue(this.cgws, this._getType().getField("cgws")));
      structValue.setField("availability_zones", BindingsUtil.toDataValue(this.availabilityZones, this._getType().getField("availability_zones")));
      structValue.setField("management_ds", BindingsUtil.toDataValue(this.managementDs, this._getType().getField("management_ds")));
      structValue.setField("custom_properties", BindingsUtil.toDataValue(this.customProperties, this._getType().getField("custom_properties")));
      structValue.setField("cloud_password", BindingsUtil.toDataValue(this.cloudPassword, this._getType().getField("cloud_password")));
      structValue.setField("provider", BindingsUtil.toDataValue(this.provider, this._getType().getField("provider")));
      structValue.setField("clusters", BindingsUtil.toDataValue(this.clusters, this._getType().getField("clusters")));
      structValue.setField("vc_management_ip", BindingsUtil.toDataValue(this.vcManagementIp, this._getType().getField("vc_management_ip")));
      structValue.setField("sddc_networks", BindingsUtil.toDataValue(this.sddcNetworks, this._getType().getField("sddc_networks")));
      structValue.setField("cloud_username", BindingsUtil.toDataValue(this.cloudUsername, this._getType().getField("cloud_username")));
      structValue.setField("esx_hosts", BindingsUtil.toDataValue(this.esxHosts, this._getType().getField("esx_hosts")));
      structValue.setField("nsx_mgr_management_ip", BindingsUtil.toDataValue(this.nsxMgrManagementIp, this._getType().getField("nsx_mgr_management_ip")));
      structValue.setField("vc_instance_id", BindingsUtil.toDataValue(this.vcInstanceId, this._getType().getField("vc_instance_id")));
      structValue.setField("esx_cluster_id", BindingsUtil.toDataValue(this.esxClusterId, this._getType().getField("esx_cluster_id")));
      structValue.setField("vc_public_ip", BindingsUtil.toDataValue(this.vcPublicIp, this._getType().getField("vc_public_ip")));
      structValue.setField("vc_url", BindingsUtil.toDataValue(this.vcUrl, this._getType().getField("vc_url")));
      structValue.setField("sddc_manifest", BindingsUtil.toDataValue(this.sddcManifest, this._getType().getField("sddc_manifest")));
      structValue.setField("vxlan_subnet", BindingsUtil.toDataValue(this.vxlanSubnet, this._getType().getField("vxlan_subnet")));
      structValue.setField("cloud_user_group", BindingsUtil.toDataValue(this.cloudUserGroup, this._getType().getField("cloud_user_group")));
      structValue.setField("management_rp", BindingsUtil.toDataValue(this.managementRp, this._getType().getField("management_rp")));
      structValue.setField("witness_availability_zone", BindingsUtil.toDataValue(this.witnessAvailabilityZone, this._getType().getField("witness_availability_zone")));
      structValue.setField("sso_domain", BindingsUtil.toDataValue(this.ssoDomain, this._getType().getField("sso_domain")));
      structValue.setField("deployment_type", BindingsUtil.toDataValue(this.deploymentType, this._getType().getField("deployment_type")));
      structValue.setField("dns_with_management_vm_private_ip", BindingsUtil.toDataValue(this.dnsWithManagementVmPrivateIp, this._getType().getField("dns_with_management_vm_private_ip")));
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
      return StructDefinitions.awsSddcResourceConfig;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static AwsSddcResourceConfig _newInstance(StructValue structValue) {
      return new AwsSddcResourceConfig(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.awsSddcResourceConfig.getName());
   }

   public static final class Builder {
      private List<SddcLinkConfig> accountLinkSddcConfig;
      private List<SddcPublicIp> publicIpPool;
      private String region;
      private VpcInfo vpcInfo;
      private Long maxNumPublicIp;
      private VpcInfo vpcInfoPeeredAgent;
      private String backupRestoreBucket;
      private String mgwId;
      private String nsxMgrUrl;
      private String pscManagementIp;
      private String pscUrl;
      private List<String> cgws;
      private List<String> availabilityZones;
      private String managementDs;
      private Map<String, String> customProperties;
      private String cloudPassword;
      private String provider;
      private List<Structure> clusters;
      private String vcManagementIp;
      private List<String> sddcNetworks;
      private String cloudUsername;
      private List<AwsEsxHost> esxHosts;
      private String nsxMgrManagementIp;
      private String vcInstanceId;
      private String esxClusterId;
      private String vcPublicIp;
      private String vcUrl;
      private SddcManifest sddcManifest;
      private String vxlanSubnet;
      private String cloudUserGroup;
      private String managementRp;
      private String witnessAvailabilityZone;
      private String ssoDomain;
      private String deploymentType;
      private Boolean dnsWithManagementVmPrivateIp;

      public Builder(String provider) {
         this.provider = provider;
      }

      public AwsSddcResourceConfig.Builder setAccountLinkSddcConfig(List<SddcLinkConfig> accountLinkSddcConfig) {
         this.accountLinkSddcConfig = accountLinkSddcConfig;
         return this;
      }

      public AwsSddcResourceConfig.Builder setPublicIpPool(List<SddcPublicIp> publicIpPool) {
         this.publicIpPool = publicIpPool;
         return this;
      }

      public AwsSddcResourceConfig.Builder setRegion(String region) {
         this.region = region;
         return this;
      }

      public AwsSddcResourceConfig.Builder setVpcInfo(VpcInfo vpcInfo) {
         this.vpcInfo = vpcInfo;
         return this;
      }

      public AwsSddcResourceConfig.Builder setMaxNumPublicIp(Long maxNumPublicIp) {
         this.maxNumPublicIp = maxNumPublicIp;
         return this;
      }

      public AwsSddcResourceConfig.Builder setVpcInfoPeeredAgent(VpcInfo vpcInfoPeeredAgent) {
         this.vpcInfoPeeredAgent = vpcInfoPeeredAgent;
         return this;
      }

      public AwsSddcResourceConfig.Builder setBackupRestoreBucket(String backupRestoreBucket) {
         this.backupRestoreBucket = backupRestoreBucket;
         return this;
      }

      public AwsSddcResourceConfig.Builder setMgwId(String mgwId) {
         this.mgwId = mgwId;
         return this;
      }

      public AwsSddcResourceConfig.Builder setNsxMgrUrl(String nsxMgrUrl) {
         this.nsxMgrUrl = nsxMgrUrl;
         return this;
      }

      public AwsSddcResourceConfig.Builder setPscManagementIp(String pscManagementIp) {
         this.pscManagementIp = pscManagementIp;
         return this;
      }

      public AwsSddcResourceConfig.Builder setPscUrl(String pscUrl) {
         this.pscUrl = pscUrl;
         return this;
      }

      public AwsSddcResourceConfig.Builder setCgws(List<String> cgws) {
         this.cgws = cgws;
         return this;
      }

      public AwsSddcResourceConfig.Builder setAvailabilityZones(List<String> availabilityZones) {
         this.availabilityZones = availabilityZones;
         return this;
      }

      public AwsSddcResourceConfig.Builder setManagementDs(String managementDs) {
         this.managementDs = managementDs;
         return this;
      }

      public AwsSddcResourceConfig.Builder setCustomProperties(Map<String, String> customProperties) {
         this.customProperties = customProperties;
         return this;
      }

      public AwsSddcResourceConfig.Builder setCloudPassword(String cloudPassword) {
         this.cloudPassword = cloudPassword;
         return this;
      }

      public AwsSddcResourceConfig.Builder setClusters(List<Structure> clusters) {
         this.clusters = clusters;
         return this;
      }

      public AwsSddcResourceConfig.Builder setVcManagementIp(String vcManagementIp) {
         this.vcManagementIp = vcManagementIp;
         return this;
      }

      public AwsSddcResourceConfig.Builder setSddcNetworks(List<String> sddcNetworks) {
         this.sddcNetworks = sddcNetworks;
         return this;
      }

      public AwsSddcResourceConfig.Builder setCloudUsername(String cloudUsername) {
         this.cloudUsername = cloudUsername;
         return this;
      }

      public AwsSddcResourceConfig.Builder setEsxHosts(List<AwsEsxHost> esxHosts) {
         this.esxHosts = esxHosts;
         return this;
      }

      public AwsSddcResourceConfig.Builder setNsxMgrManagementIp(String nsxMgrManagementIp) {
         this.nsxMgrManagementIp = nsxMgrManagementIp;
         return this;
      }

      public AwsSddcResourceConfig.Builder setVcInstanceId(String vcInstanceId) {
         this.vcInstanceId = vcInstanceId;
         return this;
      }

      public AwsSddcResourceConfig.Builder setEsxClusterId(String esxClusterId) {
         this.esxClusterId = esxClusterId;
         return this;
      }

      public AwsSddcResourceConfig.Builder setVcPublicIp(String vcPublicIp) {
         this.vcPublicIp = vcPublicIp;
         return this;
      }

      public AwsSddcResourceConfig.Builder setVcUrl(String vcUrl) {
         this.vcUrl = vcUrl;
         return this;
      }

      public AwsSddcResourceConfig.Builder setSddcManifest(SddcManifest sddcManifest) {
         this.sddcManifest = sddcManifest;
         return this;
      }

      public AwsSddcResourceConfig.Builder setVxlanSubnet(String vxlanSubnet) {
         this.vxlanSubnet = vxlanSubnet;
         return this;
      }

      public AwsSddcResourceConfig.Builder setCloudUserGroup(String cloudUserGroup) {
         this.cloudUserGroup = cloudUserGroup;
         return this;
      }

      public AwsSddcResourceConfig.Builder setManagementRp(String managementRp) {
         this.managementRp = managementRp;
         return this;
      }

      public AwsSddcResourceConfig.Builder setWitnessAvailabilityZone(String witnessAvailabilityZone) {
         this.witnessAvailabilityZone = witnessAvailabilityZone;
         return this;
      }

      public AwsSddcResourceConfig.Builder setSsoDomain(String ssoDomain) {
         this.ssoDomain = ssoDomain;
         return this;
      }

      public AwsSddcResourceConfig.Builder setDeploymentType(String deploymentType) {
         this.deploymentType = deploymentType;
         return this;
      }

      public AwsSddcResourceConfig.Builder setDnsWithManagementVmPrivateIp(Boolean dnsWithManagementVmPrivateIp) {
         this.dnsWithManagementVmPrivateIp = dnsWithManagementVmPrivateIp;
         return this;
      }

      public AwsSddcResourceConfig build() {
         AwsSddcResourceConfig result = new AwsSddcResourceConfig();
         result.setAccountLinkSddcConfig(this.accountLinkSddcConfig);
         result.setPublicIpPool(this.publicIpPool);
         result.setRegion(this.region);
         result.setVpcInfo(this.vpcInfo);
         result.setMaxNumPublicIp(this.maxNumPublicIp);
         result.setVpcInfoPeeredAgent(this.vpcInfoPeeredAgent);
         result.setBackupRestoreBucket(this.backupRestoreBucket);
         result.setMgwId(this.mgwId);
         result.setNsxMgrUrl(this.nsxMgrUrl);
         result.setPscManagementIp(this.pscManagementIp);
         result.setPscUrl(this.pscUrl);
         result.setCgws(this.cgws);
         result.setAvailabilityZones(this.availabilityZones);
         result.setManagementDs(this.managementDs);
         result.setCustomProperties(this.customProperties);
         result.setCloudPassword(this.cloudPassword);
         result.setProvider(this.provider);
         result.setClusters(this.clusters);
         result.setVcManagementIp(this.vcManagementIp);
         result.setSddcNetworks(this.sddcNetworks);
         result.setCloudUsername(this.cloudUsername);
         result.setEsxHosts(this.esxHosts);
         result.setNsxMgrManagementIp(this.nsxMgrManagementIp);
         result.setVcInstanceId(this.vcInstanceId);
         result.setEsxClusterId(this.esxClusterId);
         result.setVcPublicIp(this.vcPublicIp);
         result.setVcUrl(this.vcUrl);
         result.setSddcManifest(this.sddcManifest);
         result.setVxlanSubnet(this.vxlanSubnet);
         result.setCloudUserGroup(this.cloudUserGroup);
         result.setManagementRp(this.managementRp);
         result.setWitnessAvailabilityZone(this.witnessAvailabilityZone);
         result.setSsoDomain(this.ssoDomain);
         result.setDeploymentType(this.deploymentType);
         result.setDnsWithManagementVmPrivateIp(this.dnsWithManagementVmPrivateIp);
         return result;
      }
   }
}
