package com.vmware.vmc.model;

import com.vmware.vapi.bindings.type.BooleanType;
import com.vmware.vapi.bindings.type.DateTimeType;
import com.vmware.vapi.bindings.type.DoubleType;
import com.vmware.vapi.bindings.type.DynamicStructType;
import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.IntegerType;
import com.vmware.vapi.bindings.type.ListType;
import com.vmware.vapi.bindings.type.MapType;
import com.vmware.vapi.bindings.type.OptionalType;
import com.vmware.vapi.bindings.type.StringType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.internal.bindings.HasFieldsOfValidator;
import com.vmware.vapi.internal.data.ConstraintValidator;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class StructDefinitions {
   public static final StructType abstractEntity = abstractEntityInit();
   public static final StructType accountLinkSddcConfig = accountLinkSddcConfigInit();
   public static final StructType addressFWSourceDestination = addressFWSourceDestinationInit();
   public static final StructType agent = agentInit();
   public static final StructType amiInfo = amiInfoInit();
   public static final StructType appliancesSummary = appliancesSummaryInit();
   public static final StructType application = applicationInit();
   public static final StructType awsAgent = awsAgentInit();
   public static final StructType awsCloudProvider = awsCloudProviderInit();
   public static final StructType awsCompatibleSubnets = awsCompatibleSubnetsInit();
   public static final StructType awsCustomerConnectedAccount = awsCustomerConnectedAccountInit();
   public static final StructType awsEsxHost = awsEsxHostInit();
   public static final StructType awsKeyPair = awsKeyPairInit();
   public static final StructType awsOrgConfiguration = awsOrgConfigurationInit();
   public static final StructType awsSddcConfig = awsSddcConfigInit();
   public static final StructType awsSddcConnection = awsSddcConnectionInit();
   public static final StructType awsSddcResourceConfig = awsSddcResourceConfigInit();
   public static final StructType awsSubnet = awsSubnetInit();
   public static final StructType caCertificates = caCertificatesInit();
   public static final StructType cbmStatistic = cbmStatisticInit();
   public static final StructType cbmStatistics = cbmStatisticsInit();
   public static final StructType cbmStatsData = cbmStatsDataInit();
   public static final StructType cloudProvider = cloudProviderInit();
   public static final StructType cluster = clusterInit();
   public static final StructType clusterConfig = clusterConfigInit();
   public static final StructType crlCertificates = crlCertificatesInit();
   public static final StructType dashboardData = dashboardDataInit();
   public static final StructType dashboardStat = dashboardStatInit();
   public static final StructType dashboardStatistics = dashboardStatisticsInit();
   public static final StructType dataPageEdgeSummary = dataPageEdgeSummaryInit();
   public static final StructType dataPageSddcNetwork = dataPageSddcNetworkInit();
   public static final StructType dataPermissions = dataPermissionsInit();
   public static final StructType dhcpLeaseInfo = dhcpLeaseInfoInit();
   public static final StructType dhcpLeases = dhcpLeasesInit();
   public static final StructType dnsConfig = dnsConfigInit();
   public static final StructType dnsForwarders = dnsForwardersInit();
   public static final StructType dnsListeners = dnsListenersInit();
   public static final StructType dnsResponseStats = dnsResponseStatsInit();
   public static final StructType dnsStatusAndStats = dnsStatusAndStatsInit();
   public static final StructType dnsView = dnsViewInit();
   public static final StructType dnsViewMatch = dnsViewMatchInit();
   public static final StructType dnsViews = dnsViewsInit();
   public static final StructType edgeJob = edgeJobInit();
   public static final StructType edgeStatus = edgeStatusInit();
   public static final StructType edgeSummary = edgeSummaryInit();
   public static final StructType edgeVmStatus = edgeVmStatusInit();
   public static final StructType edgeVnicAddressGroup = edgeVnicAddressGroupInit();
   public static final StructType edgeVnicAddressGroups = edgeVnicAddressGroupsInit();
   public static final StructType errorResponse = errorResponseInit();
   public static final StructType esxConfig = esxConfigInit();
   public static final StructType esxHost = esxHostInit();
   public static final StructType extendedAttribute = extendedAttributeInit();
   public static final StructType featureCapabilities = featureCapabilitiesInit();
   public static final StructType featureCapability = featureCapabilityInit();
   public static final StructType featureStatus = featureStatusInit();
   public static final StructType firewallConfig = firewallConfigInit();
   public static final StructType firewallDashboardStats = firewallDashboardStatsInit();
   public static final StructType firewallDefaultPolicy = firewallDefaultPolicyInit();
   public static final StructType firewallGlobalConfig = firewallGlobalConfigInit();
   public static final StructType firewallRuleStats = firewallRuleStatsInit();
   public static final StructType firewallRules = firewallRulesInit();
   public static final StructType glcmBundle = glcmBundleInit();
   public static final StructType hostLeaseInfo = hostLeaseInfoInit();
   public static final StructType interactionPermissions = interactionPermissionsInit();
   public static final StructType interfacesDashboardStats = interfacesDashboardStatsInit();
   public static final StructType ipAddresses = ipAddressesInit();
   public static final StructType ipsec = ipsecInit();
   public static final StructType ipsecDashboardStats = ipsecDashboardStatsInit();
   public static final StructType ipsecGlobalConfig = ipsecGlobalConfigInit();
   public static final StructType ipsecSite = ipsecSiteInit();
   public static final StructType ipsecSiteIKEStatus = ipsecSiteIKEStatusInit();
   public static final StructType ipsecSiteStats = ipsecSiteStatsInit();
   public static final StructType ipsecSites = ipsecSitesInit();
   public static final StructType ipsecStatusAndStats = ipsecStatusAndStatsInit();
   public static final StructType ipsecTunnelStats = ipsecTunnelStatsInit();
   public static final StructType keyValueAttributes = keyValueAttributesInit();
   public static final StructType l2Extension = l2ExtensionInit();
   public static final StructType l2vpnStats = l2vpnStatsInit();
   public static final StructType l2vpnStatusAndStats = l2vpnStatusAndStatsInit();
   public static final StructType licenceAclPermissions = licenceAclPermissionsInit();
   public static final StructType loadBalancerDashboardStats = loadBalancerDashboardStatsInit();
   public static final StructType logging = loggingInit();
   public static final StructType logicalRouterScope = logicalRouterScopeInit();
   public static final StructType logicalRouterScopes = logicalRouterScopesInit();
   public static final StructType macAddress = macAddressInit();
   public static final StructType maintenanceWindow = maintenanceWindowInit();
   public static final StructType maintenanceWindowEntry = maintenanceWindowEntryInit();
   public static final StructType maintenanceWindowGet = maintenanceWindowGetInit();
   public static final StructType mapZonesRequest = mapZonesRequestInit();
   public static final StructType metaDashboardStats = metaDashboardStatsInit();
   public static final StructType metadata = metadataInit();
   public static final StructType nat = natInit();
   public static final StructType natRules = natRulesInit();
   public static final StructType nsxfirewallrule = nsxfirewallruleInit();
   public static final StructType nsxfirewallservice = nsxfirewallserviceInit();
   public static final StructType nsxl2vpn = nsxl2vpnInit();
   public static final StructType nsxnatrule = nsxnatruleInit();
   public static final StructType nsxsite = nsxsiteInit();
   public static final StructType objectType = objectTypeInit();
   public static final StructType offerInstancesHolder = offerInstancesHolderInit();
   public static final StructType onDemandOfferInstance = onDemandOfferInstanceInit();
   public static final StructType orgConfiguration = orgConfigurationInit();
   public static final StructType orgProperties = orgPropertiesInit();
   public static final StructType organization = organizationInit();
   public static final StructType pagedEdgeList = pagedEdgeListInit();
   public static final StructType pagingInfo = pagingInfoInit();
   public static final StructType popAmiInfo = popAmiInfoInit();
   public static final StructType popInfo = popInfoInit();
   public static final StructType popServiceInfo = popServiceInfoInit();
   public static final StructType requests = requestsInit();
   public static final StructType reservation = reservationInit();
   public static final StructType reservationInMw = reservationInMwInit();
   public static final StructType reservationSchedule = reservationScheduleInit();
   public static final StructType result = resultInit();
   public static final StructType scopeInfo = scopeInfoInit();
   public static final StructType sddc = sddcInit();
   public static final StructType sddcAllocatePublicIpSpec = sddcAllocatePublicIpSpecInit();
   public static final StructType sddcConfig = sddcConfigInit();
   public static final StructType sddcLinkConfig = sddcLinkConfigInit();
   public static final StructType sddcManifest = sddcManifestInit();
   public static final StructType sddcNetwork = sddcNetworkInit();
   public static final StructType sddcNetworkAddressGroup = sddcNetworkAddressGroupInit();
   public static final StructType sddcNetworkAddressGroups = sddcNetworkAddressGroupsInit();
   public static final StructType sddcNetworkDhcpConfig = sddcNetworkDhcpConfigInit();
   public static final StructType sddcNetworkDhcpIpPool = sddcNetworkDhcpIpPoolInit();
   public static final StructType sddcPublicIp = sddcPublicIpInit();
   public static final StructType sddcResourceConfig = sddcResourceConfigInit();
   public static final StructType secondaryAddresses = secondaryAddressesInit();
   public static final StructType serviceError = serviceErrorInit();
   public static final StructType sites = sitesInit();
   public static final StructType sslvpnDashboardStats = sslvpnDashboardStatsInit();
   public static final StructType subInterface = subInterfaceInit();
   public static final StructType subInterfaces = subInterfacesInit();
   public static final StructType subnets = subnetsInit();
   public static final StructType subscriptionDetails = subscriptionDetailsInit();
   public static final StructType subscriptionRequest = subscriptionRequestInit();
   public static final StructType task = taskInit();
   public static final StructType taskProgressPhase = taskProgressPhaseInit();
   public static final StructType taskRecordedFeatures = taskRecordedFeaturesInit();
   public static final StructType termOfferInstance = termOfferInstanceInit();
   public static final StructType trafficShapingPolicy = trafficShapingPolicyInit();
   public static final StructType vnic = vnicInit();
   public static final StructType vnics = vnicsInit();
   public static final StructType vpcInfo = vpcInfoInit();

   private static StructType abstractEntityInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("updated", new DateTimeType());
      details = new StructType.FieldNameDetails("updated", "updated", "getUpdated", "setUpdated");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("user_id", new StringType());
      details = new StructType.FieldNameDetails("user_id", "userId", "getUserId", "setUserId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("updated_by_user_id", new StringType());
      details = new StructType.FieldNameDetails("updated_by_user_id", "updatedByUserId", "getUpdatedByUserId", "setUpdatedByUserId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("created", new DateTimeType());
      details = new StructType.FieldNameDetails("created", "created", "getCreated", "setCreated");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("version", new IntegerType());
      details = new StructType.FieldNameDetails("version", "version", "getVersion", "setVersion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("updated_by_user_name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("updated_by_user_name", "updatedByUserName", "getUpdatedByUserName", "setUpdatedByUserName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("user_name", new StringType());
      details = new StructType.FieldNameDetails("user_name", "userName", "getUserName", "setUserName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("id", new StringType());
      details = new StructType.FieldNameDetails("id", "id", "getId", "setId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.abstract_entity", fields, AbstractEntity.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType accountLinkSddcConfigInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("customer_subnet_ids", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("customer_subnet_ids", "customerSubnetIds", "getCustomerSubnetIds", "setCustomerSubnetIds");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("connected_account_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("connected_account_id", "connectedAccountId", "getConnectedAccountId", "setConnectedAccountId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.account_link_sddc_config", fields, AccountLinkSddcConfig.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType addressFWSourceDestinationInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("exclude", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("exclude", "exclude", "getExclude", "setExclude");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("ipAddress", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("ipAddress", "ipAddress", "getIpAddress", "setIpAddress");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("groupingObjectId", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("groupingObjectId", "groupingObjectId", "getGroupingObjectId", "setGroupingObjectId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnicGroupId", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("vnicGroupId", "vnicGroupId", "getVnicGroupId", "setVnicGroupId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.address_FW_source_destination", fields, AddressFWSourceDestination.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType agentInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("addresses", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("addresses", "addresses", "getAddresses", "setAddresses");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("healthy", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("healthy", "healthy", "getHealthy", "setHealthy");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("custom_properties", new OptionalType(new MapType(new StringType(), new StringType())));
      details = new StructType.FieldNameDetails("custom_properties", "customProperties", "getCustomProperties", "setCustomProperties");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("last_health_status_change", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("last_health_status_change", "lastHealthStatusChange", "getLastHealthStatusChange", "setLastHealthStatusChange");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("internal_ip", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("internal_ip", "internalIp", "getInternalIp", "setInternalIp");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("reserved_ip", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("reserved_ip", "reservedIp", "getReservedIp", "setReservedIp");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("network_netmask", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("network_netmask", "networkNetmask", "getNetworkNetmask", "setNetworkNetmask");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("network_gateway", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("network_gateway", "networkGateway", "getNetworkGateway", "setNetworkGateway");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("provider", new StringType());
      details = new StructType.FieldNameDetails("provider", "provider", "getProvider", "setProvider");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("agent_url", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("agent_url", "agentUrl", "getAgentUrl", "setAgentUrl");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("network_cidr", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("network_cidr", "networkCidr", "getNetworkCidr", "setNetworkCidr");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("id", "id", "getId", "setId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.agent", fields, Agent.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType amiInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("region", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("region", "region", "getRegion", "setRegion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("id", "id", "getId", "setId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.ami_info", fields, AmiInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType appliancesSummaryInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("dataStoreMoidOfActiveVse", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("dataStoreMoidOfActiveVse", "dataStoreMoidOfActiveVse", "getDataStoreMoidOfActiveVse", "setDataStoreMoidOfActiveVse");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("enableFips", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("enableFips", "enableFips", "getEnableFips", "setEnableFips");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("hostNameOfActiveVse", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("hostNameOfActiveVse", "hostNameOfActiveVse", "getHostNameOfActiveVse", "setHostNameOfActiveVse");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vmBuildInfo", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("vmBuildInfo", "vmBuildInfo", "getVmBuildInfo", "setVmBuildInfo");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("deployAppliances", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("deployAppliances", "deployAppliances", "getDeployAppliances", "setDeployAppliances");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("communicationChannel", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("communicationChannel", "communicationChannel", "getCommunicationChannel", "setCommunicationChannel");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vmNameOfActiveVse", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("vmNameOfActiveVse", "vmNameOfActiveVse", "getVmNameOfActiveVse", "setVmNameOfActiveVse");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("numberOfDeployedVms", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("numberOfDeployedVms", "numberOfDeployedVms", "getNumberOfDeployedVms", "setNumberOfDeployedVms");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("resourcePoolMoidOfActiveVse", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("resourcePoolMoidOfActiveVse", "resourcePoolMoidOfActiveVse", "getResourcePoolMoidOfActiveVse", "setResourcePoolMoidOfActiveVse");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("dataStoreNameOfActiveVse", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("dataStoreNameOfActiveVse", "dataStoreNameOfActiveVse", "getDataStoreNameOfActiveVse", "setDataStoreNameOfActiveVse");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vmMoidOfActiveVse", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("vmMoidOfActiveVse", "vmMoidOfActiveVse", "getVmMoidOfActiveVse", "setVmMoidOfActiveVse");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("statusFromVseUpdatedOn", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("statusFromVseUpdatedOn", "statusFromVseUpdatedOn", "getStatusFromVseUpdatedOn", "setStatusFromVseUpdatedOn");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("fqdn", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("fqdn", "fqdn", "getFqdn", "setFqdn");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("applianceSize", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("applianceSize", "applianceSize", "getApplianceSize", "setApplianceSize");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("resourcePoolNameOfActiveVse", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("resourcePoolNameOfActiveVse", "resourcePoolNameOfActiveVse", "getResourcePoolNameOfActiveVse", "setResourcePoolNameOfActiveVse");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("activeVseHaIndex", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("activeVseHaIndex", "activeVseHaIndex", "getActiveVseHaIndex", "setActiveVseHaIndex");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vmVersion", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("vmVersion", "vmVersion", "getVmVersion", "setVmVersion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("hostMoidOfActiveVse", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("hostMoidOfActiveVse", "hostMoidOfActiveVse", "getHostMoidOfActiveVse", "setHostMoidOfActiveVse");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.appliances_summary", fields, AppliancesSummary.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType applicationInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("applicationId", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("applicationId", "applicationId", "getApplicationId", "setApplicationId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("service", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.nsxfirewallservice;
         }
      })));
      details = new StructType.FieldNameDetails("service", "service", "getService", "setService");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.application", fields, Application.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType awsAgentInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("instance_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("instance_id", "instanceId", "getInstanceId", "setInstanceId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("key_pair", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.awsKeyPair;
         }
      }));
      details = new StructType.FieldNameDetails("key_pair", "keyPair", "getKeyPair", "setKeyPair");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("addresses", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("addresses", "addresses", "getAddresses", "setAddresses");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("healthy", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("healthy", "healthy", "getHealthy", "setHealthy");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("custom_properties", new OptionalType(new MapType(new StringType(), new StringType())));
      details = new StructType.FieldNameDetails("custom_properties", "customProperties", "getCustomProperties", "setCustomProperties");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("last_health_status_change", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("last_health_status_change", "lastHealthStatusChange", "getLastHealthStatusChange", "setLastHealthStatusChange");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("internal_ip", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("internal_ip", "internalIp", "getInternalIp", "setInternalIp");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("reserved_ip", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("reserved_ip", "reservedIp", "getReservedIp", "setReservedIp");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("network_netmask", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("network_netmask", "networkNetmask", "getNetworkNetmask", "setNetworkNetmask");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("network_gateway", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("network_gateway", "networkGateway", "getNetworkGateway", "setNetworkGateway");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("provider", new StringType());
      details = new StructType.FieldNameDetails("provider", "provider", "getProvider", "setProvider");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("agent_url", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("agent_url", "agentUrl", "getAgentUrl", "setAgentUrl");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("network_cidr", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("network_cidr", "networkCidr", "getNetworkCidr", "setNetworkCidr");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("id", "id", "getId", "setId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.aws_agent", fields, AwsAgent.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType awsCloudProviderInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("regions", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("regions", "regions", "getRegions", "setRegions");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("provider", new StringType());
      details = new StructType.FieldNameDetails("provider", "provider", "getProvider", "setProvider");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.aws_cloud_provider", fields, AwsCloudProvider.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType awsCompatibleSubnetsInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("customer_available_zones", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("customer_available_zones", "customerAvailableZones", "getCustomerAvailableZones", "setCustomerAvailableZones");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vpc_map", new OptionalType(new DynamicStructType()));
      details = new StructType.FieldNameDetails("vpc_map", "vpcMap", "getVpcMap", "setVpcMap");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.aws_compatible_subnets", fields, AwsCompatibleSubnets.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType awsCustomerConnectedAccountInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("updated", new DateTimeType());
      details = new StructType.FieldNameDetails("updated", "updated", "getUpdated", "setUpdated");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("user_id", new StringType());
      details = new StructType.FieldNameDetails("user_id", "userId", "getUserId", "setUserId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("updated_by_user_id", new StringType());
      details = new StructType.FieldNameDetails("updated_by_user_id", "updatedByUserId", "getUpdatedByUserId", "setUpdatedByUserId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("created", new DateTimeType());
      details = new StructType.FieldNameDetails("created", "created", "getCreated", "setCreated");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("version", new IntegerType());
      details = new StructType.FieldNameDetails("version", "version", "getVersion", "setVersion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("updated_by_user_name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("updated_by_user_name", "updatedByUserName", "getUpdatedByUserName", "setUpdatedByUserName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("user_name", new StringType());
      details = new StructType.FieldNameDetails("user_name", "userName", "getUserName", "setUserName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("id", new StringType());
      details = new StructType.FieldNameDetails("id", "id", "getId", "setId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("policy_payer_arn", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("policy_payer_arn", "policyPayerArn", "getPolicyPayerArn", "setPolicyPayerArn");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("account_number", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("account_number", "accountNumber", "getAccountNumber", "setAccountNumber");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("policy_external_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("policy_external_id", "policyExternalId", "getPolicyExternalId", "setPolicyExternalId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("region_to_az_to_shadow_mapping", new OptionalType(new DynamicStructType()));
      details = new StructType.FieldNameDetails("region_to_az_to_shadow_mapping", "regionToAzToShadowMapping", "getRegionToAzToShadowMapping", "setRegionToAzToShadowMapping");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("org_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("org_id", "orgId", "getOrgId", "setOrgId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("cf_stack_name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("cf_stack_name", "cfStackName", "getCfStackName", "setCfStackName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("policy_service_arn", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("policy_service_arn", "policyServiceArn", "getPolicyServiceArn", "setPolicyServiceArn");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.aws_customer_connected_account", fields, AwsCustomerConnectedAccount.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType awsEsxHostInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("internal_public_ip_pool", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.sddcPublicIp;
         }
      })));
      details = new StructType.FieldNameDetails("internal_public_ip_pool", "internalPublicIpPool", "getInternalPublicIpPool", "setInternalPublicIpPool");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("availability_zone", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("availability_zone", "availabilityZone", "getAvailabilityZone", "setAvailabilityZone");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("esx_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("esx_id", "esxId", "getEsxId", "setEsxId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("hostname", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("hostname", "hostname", "getHostname", "setHostname");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("provider", new StringType());
      details = new StructType.FieldNameDetails("provider", "provider", "getProvider", "setProvider");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("mac_address", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("mac_address", "macAddress", "getMacAddress", "setMacAddress");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("custom_properties", new OptionalType(new MapType(new StringType(), new StringType())));
      details = new StructType.FieldNameDetails("custom_properties", "customProperties", "getCustomProperties", "setCustomProperties");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("esx_state", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("esx_state", "esxState", "getEsxState", "setEsxState");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.aws_esx_host", fields, AwsEsxHost.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType awsKeyPairInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("key_name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("key_name", "keyName", "getKeyName", "setKeyName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("key_fingerprint", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("key_fingerprint", "keyFingerprint", "getKeyFingerprint", "setKeyFingerprint");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("key_material", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("key_material", "keyMaterial", "getKeyMaterial", "setKeyMaterial");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.aws_key_pair", fields, AwsKeyPair.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType awsOrgConfigurationInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("provider", new StringType());
      details = new StructType.FieldNameDetails("provider", "provider", "getProvider", "setProvider");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.aws_org_configuration", fields, AwsOrgConfiguration.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType awsSddcConfigInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("region", new StringType());
      details = new StructType.FieldNameDetails("region", "region", "getRegion", "setRegion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vpc_name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("vpc_name", "vpcName", "getVpcName", "setVpcName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("name", new StringType());
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("account_link_sddc_config", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.accountLinkSddcConfig;
         }
      })));
      details = new StructType.FieldNameDetails("account_link_sddc_config", "accountLinkSddcConfig", "getAccountLinkSddcConfig", "setAccountLinkSddcConfig");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vxlan_subnet", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("vxlan_subnet", "vxlanSubnet", "getVxlanSubnet", "setVxlanSubnet");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vpc_cidr", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("vpc_cidr", "vpcCidr", "getVpcCidr", "setVpcCidr");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("provider", new StringType());
      details = new StructType.FieldNameDetails("provider", "provider", "getProvider", "setProvider");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("sso_domain", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("sso_domain", "ssoDomain", "getSsoDomain", "setSsoDomain");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("num_hosts", new IntegerType());
      details = new StructType.FieldNameDetails("num_hosts", "numHosts", "getNumHosts", "setNumHosts");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("deployment_type", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("deployment_type", "deploymentType", "getDeploymentType", "setDeploymentType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.aws_sddc_config", fields, AwsSddcConfig.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType awsSddcConnectionInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("updated", new DateTimeType());
      details = new StructType.FieldNameDetails("updated", "updated", "getUpdated", "setUpdated");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("user_id", new StringType());
      details = new StructType.FieldNameDetails("user_id", "userId", "getUserId", "setUserId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("updated_by_user_id", new StringType());
      details = new StructType.FieldNameDetails("updated_by_user_id", "updatedByUserId", "getUpdatedByUserId", "setUpdatedByUserId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("created", new DateTimeType());
      details = new StructType.FieldNameDetails("created", "created", "getCreated", "setCreated");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("version", new IntegerType());
      details = new StructType.FieldNameDetails("version", "version", "getVersion", "setVersion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("updated_by_user_name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("updated_by_user_name", "updatedByUserName", "getUpdatedByUserName", "setUpdatedByUserName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("user_name", new StringType());
      details = new StructType.FieldNameDetails("user_name", "userName", "getUserName", "setUserName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("id", new StringType());
      details = new StructType.FieldNameDetails("id", "id", "getId", "setId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("cidr_block_subnet", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("cidr_block_subnet", "cidrBlockSubnet", "getCidrBlockSubnet", "setCidrBlockSubnet");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("connected_account_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("connected_account_id", "connectedAccountId", "getConnectedAccountId", "setConnectedAccountId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("eni_group", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("eni_group", "eniGroup", "getEniGroup", "setEniGroup");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("subnet_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("subnet_id", "subnetId", "getSubnetId", "setSubnetId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("org_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("org_id", "orgId", "getOrgId", "setOrgId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("sddc_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("sddc_id", "sddcId", "getSddcId", "setSddcId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("cidr_block_vpc", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("cidr_block_vpc", "cidrBlockVpc", "getCidrBlockVpc", "setCidrBlockVpc");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("subnet_availability_zone", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("subnet_availability_zone", "subnetAvailabilityZone", "getSubnetAvailabilityZone", "setSubnetAvailabilityZone");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vpc_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("vpc_id", "vpcId", "getVpcId", "setVpcId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("customer_eni_infos", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("customer_eni_infos", "customerEniInfos", "getCustomerEniInfos", "setCustomerEniInfos");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("default_route_table", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("default_route_table", "defaultRouteTable", "getDefaultRouteTable", "setDefaultRouteTable");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.aws_sddc_connection", fields, AwsSddcConnection.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType awsSddcResourceConfigInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("account_link_sddc_config", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.sddcLinkConfig;
         }
      })));
      details = new StructType.FieldNameDetails("account_link_sddc_config", "accountLinkSddcConfig", "getAccountLinkSddcConfig", "setAccountLinkSddcConfig");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("public_ip_pool", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.sddcPublicIp;
         }
      })));
      details = new StructType.FieldNameDetails("public_ip_pool", "publicIpPool", "getPublicIpPool", "setPublicIpPool");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("region", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("region", "region", "getRegion", "setRegion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vpc_info", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.vpcInfo;
         }
      }));
      details = new StructType.FieldNameDetails("vpc_info", "vpcInfo", "getVpcInfo", "setVpcInfo");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("max_num_public_ip", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("max_num_public_ip", "maxNumPublicIp", "getMaxNumPublicIp", "setMaxNumPublicIp");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vpc_info_peered_agent", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.vpcInfo;
         }
      }));
      details = new StructType.FieldNameDetails("vpc_info_peered_agent", "vpcInfoPeeredAgent", "getVpcInfoPeeredAgent", "setVpcInfoPeeredAgent");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("backup_restore_bucket", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("backup_restore_bucket", "backupRestoreBucket", "getBackupRestoreBucket", "setBackupRestoreBucket");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("mgw_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("mgw_id", "mgwId", "getMgwId", "setMgwId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("nsx_mgr_url", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("nsx_mgr_url", "nsxMgrUrl", "getNsxMgrUrl", "setNsxMgrUrl");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("psc_management_ip", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("psc_management_ip", "pscManagementIp", "getPscManagementIp", "setPscManagementIp");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("psc_url", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("psc_url", "pscUrl", "getPscUrl", "setPscUrl");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("cgws", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("cgws", "cgws", "getCgws", "setCgws");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("availability_zones", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("availability_zones", "availabilityZones", "getAvailabilityZones", "setAvailabilityZones");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("management_ds", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("management_ds", "managementDs", "getManagementDs", "setManagementDs");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("custom_properties", new OptionalType(new MapType(new StringType(), new StringType())));
      details = new StructType.FieldNameDetails("custom_properties", "customProperties", "getCustomProperties", "setCustomProperties");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("cloud_password", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("cloud_password", "cloudPassword", "getCloudPassword", "setCloudPassword");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("provider", new StringType());
      details = new StructType.FieldNameDetails("provider", "provider", "getProvider", "setProvider");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("clusters", new OptionalType(new ListType(new DynamicStructType(Arrays.asList(new HasFieldsOfValidator(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.cluster;
         }
      }))))));
      details = new StructType.FieldNameDetails("clusters", "clusters", "getClusters", "setClusters");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vc_management_ip", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("vc_management_ip", "vcManagementIp", "getVcManagementIp", "setVcManagementIp");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("sddc_networks", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("sddc_networks", "sddcNetworks", "getSddcNetworks", "setSddcNetworks");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("cloud_username", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("cloud_username", "cloudUsername", "getCloudUsername", "setCloudUsername");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("esx_hosts", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.awsEsxHost;
         }
      })));
      details = new StructType.FieldNameDetails("esx_hosts", "esxHosts", "getEsxHosts", "setEsxHosts");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("nsx_mgr_management_ip", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("nsx_mgr_management_ip", "nsxMgrManagementIp", "getNsxMgrManagementIp", "setNsxMgrManagementIp");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vc_instance_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("vc_instance_id", "vcInstanceId", "getVcInstanceId", "setVcInstanceId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("esx_cluster_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("esx_cluster_id", "esxClusterId", "getEsxClusterId", "setEsxClusterId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vc_public_ip", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("vc_public_ip", "vcPublicIp", "getVcPublicIp", "setVcPublicIp");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vc_url", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("vc_url", "vcUrl", "getVcUrl", "setVcUrl");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("sddc_manifest", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.sddcManifest;
         }
      }));
      details = new StructType.FieldNameDetails("sddc_manifest", "sddcManifest", "getSddcManifest", "setSddcManifest");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vxlan_subnet", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("vxlan_subnet", "vxlanSubnet", "getVxlanSubnet", "setVxlanSubnet");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("cloud_user_group", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("cloud_user_group", "cloudUserGroup", "getCloudUserGroup", "setCloudUserGroup");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("management_rp", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("management_rp", "managementRp", "getManagementRp", "setManagementRp");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("witness_availability_zone", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("witness_availability_zone", "witnessAvailabilityZone", "getWitnessAvailabilityZone", "setWitnessAvailabilityZone");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("sso_domain", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("sso_domain", "ssoDomain", "getSsoDomain", "setSsoDomain");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("deployment_type", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("deployment_type", "deploymentType", "getDeploymentType", "setDeploymentType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("dns_with_management_vm_private_ip", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("dns_with_management_vm_private_ip", "dnsWithManagementVmPrivateIp", "getDnsWithManagementVmPrivateIp", "setDnsWithManagementVmPrivateIp");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.aws_sddc_resource_config", fields, AwsSddcResourceConfig.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType awsSubnetInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("connected_account_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("connected_account_id", "connectedAccountId", "getConnectedAccountId", "setConnectedAccountId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("region_name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("region_name", "regionName", "getRegionName", "setRegionName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("availability_zone", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("availability_zone", "availabilityZone", "getAvailabilityZone", "setAvailabilityZone");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("subnet_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("subnet_id", "subnetId", "getSubnetId", "setSubnetId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("subnet_cidr_block", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("subnet_cidr_block", "subnetCidrBlock", "getSubnetCidrBlock", "setSubnetCidrBlock");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("is_compatible", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("is_compatible", "isCompatible", "getIsCompatible", "setIsCompatible");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vpc_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("vpc_id", "vpcId", "getVpcId", "setVpcId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vpc_cidr_block", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("vpc_cidr_block", "vpcCidrBlock", "getVpcCidrBlock", "setVpcCidrBlock");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.aws_subnet", fields, AwsSubnet.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType caCertificatesInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("caCertificate", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("caCertificate", "caCertificate", "getCaCertificate", "setCaCertificate");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.ca_certificates", fields, CaCertificates.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType cbmStatisticInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("vnic", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("vnic", "vnic", "getVnic", "setVnic");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("timestamp", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("timestamp", "timestamp", "getTimestamp", "setTimestamp");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("out", new OptionalType(new DoubleType()));
      details = new StructType.FieldNameDetails("out", "out", "getOut", "setOut");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("in", new OptionalType(new DoubleType()));
      details = new StructType.FieldNameDetails("in", "in", "getIn", "setIn");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.cbm_statistic", fields, CbmStatistic.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType cbmStatisticsInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("dataDto", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.cbmStatsData;
         }
      }));
      details = new StructType.FieldNameDetails("dataDto", "dataDto", "getDataDto", "setDataDto");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("metaDto", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.metaDashboardStats;
         }
      }));
      details = new StructType.FieldNameDetails("metaDto", "metaDto", "getMetaDto", "setMetaDto");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.cbm_statistics", fields, CbmStatistics.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType cbmStatsDataInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("vnic_9", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.cbmStatistic;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_9", "vnic9", "getVnic9", "setVnic9");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_8", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.cbmStatistic;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_8", "vnic8", "getVnic8", "setVnic8");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_7", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.cbmStatistic;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_7", "vnic7", "getVnic7", "setVnic7");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_6", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.cbmStatistic;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_6", "vnic6", "getVnic6", "setVnic6");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_5", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.cbmStatistic;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_5", "vnic5", "getVnic5", "setVnic5");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_4", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.cbmStatistic;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_4", "vnic4", "getVnic4", "setVnic4");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_3", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.cbmStatistic;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_3", "vnic3", "getVnic3", "setVnic3");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_2", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.cbmStatistic;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_2", "vnic2", "getVnic2", "setVnic2");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_1", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.cbmStatistic;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_1", "vnic1", "getVnic1", "setVnic1");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_0", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.cbmStatistic;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_0", "vnic0", "getVnic0", "setVnic0");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.cbm_stats_data", fields, CbmStatsData.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType cloudProviderInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("provider", new StringType());
      details = new StructType.FieldNameDetails("provider", "provider", "getProvider", "setProvider");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.cloud_provider", fields, CloudProvider.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType clusterInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("cluster_name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("cluster_name", "clusterName", "getClusterName", "setClusterName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("esx_host_list", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.awsEsxHost;
         }
      })));
      details = new StructType.FieldNameDetails("esx_host_list", "esxHostList", "getEsxHostList", "setEsxHostList");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("cluster_id", new StringType());
      details = new StructType.FieldNameDetails("cluster_id", "clusterId", "getClusterId", "setClusterId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("cluster_state", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("cluster_state", "clusterState", "getClusterState", "setClusterState");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.cluster", fields, Cluster.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType clusterConfigInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("num_hosts", new IntegerType());
      details = new StructType.FieldNameDetails("num_hosts", "numHosts", "getNumHosts", "setNumHosts");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.cluster_config", fields, ClusterConfig.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType crlCertificatesInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("crlCertificate", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("crlCertificate", "crlCertificate", "getCrlCertificate", "setCrlCertificate");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.crl_certificates", fields, CrlCertificates.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType dashboardDataInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("firewall", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.firewallDashboardStats;
         }
      }));
      details = new StructType.FieldNameDetails("firewall", "firewall", "getFirewall", "setFirewall");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("sslvpn", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.sslvpnDashboardStats;
         }
      }));
      details = new StructType.FieldNameDetails("sslvpn", "sslvpn", "getSslvpn", "setSslvpn");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("interfaces", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.interfacesDashboardStats;
         }
      }));
      details = new StructType.FieldNameDetails("interfaces", "interfaces", "getInterfaces", "setInterfaces");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("loadBalancer", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.loadBalancerDashboardStats;
         }
      }));
      details = new StructType.FieldNameDetails("loadBalancer", "loadBalancer", "getLoadBalancer", "setLoadBalancer");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("ipsec", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.ipsecDashboardStats;
         }
      }));
      details = new StructType.FieldNameDetails("ipsec", "ipsec", "getIpsec", "setIpsec");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.dashboard_data", fields, DashboardData.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType dashboardStatInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("timestamp", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("timestamp", "timestamp", "getTimestamp", "setTimestamp");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("value", new OptionalType(new DoubleType()));
      details = new StructType.FieldNameDetails("value", "value", "getValue", "setValue");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.dashboard_stat", fields, DashboardStat.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType dashboardStatisticsInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("dataDto", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardData;
         }
      }));
      details = new StructType.FieldNameDetails("dataDto", "dataDto", "getDataDto", "setDataDto");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("metaDto", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.metaDashboardStats;
         }
      }));
      details = new StructType.FieldNameDetails("metaDto", "metaDto", "getMetaDto", "setMetaDto");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.dashboard_statistics", fields, DashboardStatistics.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType dataPageEdgeSummaryInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("pagingInfo", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.pagingInfo;
         }
      }));
      details = new StructType.FieldNameDetails("pagingInfo", "pagingInfo", "getPagingInfo", "setPagingInfo");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("data", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.edgeSummary;
         }
      })));
      details = new StructType.FieldNameDetails("data", "data", "getData", "setData");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.data_page_edge_summary", fields, DataPageEdgeSummary.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType dataPageSddcNetworkInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("pagingInfo", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.pagingInfo;
         }
      }));
      details = new StructType.FieldNameDetails("pagingInfo", "pagingInfo", "getPagingInfo", "setPagingInfo");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("data", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.sddcNetwork;
         }
      })));
      details = new StructType.FieldNameDetails("data", "data", "getData", "setData");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.data_page_sddc_network", fields, DataPageSddcNetwork.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType dataPermissionsInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("savePermission", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("savePermission", "savePermission", "getSavePermission", "setSavePermission");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("publishPermission", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("publishPermission", "publishPermission", "getPublishPermission", "setPublishPermission");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.data_permissions", fields, DataPermissions.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType dhcpLeaseInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("hostLeaseInfoDtos", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.hostLeaseInfo;
         }
      })));
      details = new StructType.FieldNameDetails("hostLeaseInfoDtos", "hostLeaseInfoDtos", "getHostLeaseInfoDtos", "setHostLeaseInfoDtos");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.dhcp_lease_info", fields, DhcpLeaseInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType dhcpLeasesInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("timeStamp", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("timeStamp", "timeStamp", "getTimeStamp", "setTimeStamp");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("hostLeaseInfosDto", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dhcpLeaseInfo;
         }
      }));
      details = new StructType.FieldNameDetails("hostLeaseInfosDto", "hostLeaseInfosDto", "getHostLeaseInfosDto", "setHostLeaseInfosDto");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.dhcp_leases", fields, DhcpLeases.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType dnsConfigInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("featureType", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("featureType", "featureType", "getFeatureType", "setFeatureType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("logging", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.logging;
         }
      }));
      details = new StructType.FieldNameDetails("logging", "logging", "getLogging", "setLogging");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("enabled", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("enabled", "enabled", "getEnabled", "setEnabled");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("dnsViews", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dnsViews;
         }
      }));
      details = new StructType.FieldNameDetails("dnsViews", "dnsViews", "getDnsViews", "setDnsViews");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("listeners", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dnsListeners;
         }
      }));
      details = new StructType.FieldNameDetails("listeners", "listeners", "getListeners", "setListeners");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("version", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("version", "version", "getVersion", "setVersion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("template", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("template", "template", "getTemplate", "setTemplate");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("cacheSize", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("cacheSize", "cacheSize", "getCacheSize", "setCacheSize");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("dnsServers", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.ipAddresses;
         }
      }));
      details = new StructType.FieldNameDetails("dnsServers", "dnsServers", "getDnsServers", "setDnsServers");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.dns_config", fields, DnsConfig.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType dnsForwardersInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("ipAddress", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("ipAddress", "ipAddress", "getIpAddress", "setIpAddress");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.dns_forwarders", fields, DnsForwarders.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType dnsListenersInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("ipAddress", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("ipAddress", "ipAddress", "getIpAddress", "setIpAddress");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("vnic", "vnic", "getVnic", "setVnic");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("type", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.dns_listeners", fields, DnsListeners.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType dnsResponseStatsInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("total", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("total", "total", "getTotal", "setTotal");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("formErr", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("formErr", "formErr", "getFormErr", "setFormErr");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("nxDomain", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("nxDomain", "nxDomain", "getNxDomain", "setNxDomain");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("success", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("success", "success", "getSuccess", "setSuccess");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("serverFail", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("serverFail", "serverFail", "getServerFail", "setServerFail");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("nxrrset", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("nxrrset", "nxrrset", "getNxrrset", "setNxrrset");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("others", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("others", "others", "getOthers", "setOthers");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.dns_response_stats", fields, DnsResponseStats.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType dnsStatusAndStatsInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("timeStamp", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("timeStamp", "timeStamp", "getTimeStamp", "setTimeStamp");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("requests", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.requests;
         }
      }));
      details = new StructType.FieldNameDetails("requests", "requests", "getRequests", "setRequests");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("responses", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dnsResponseStats;
         }
      }));
      details = new StructType.FieldNameDetails("responses", "responses", "getResponses", "setResponses");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("cachedDBRRSet", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("cachedDBRRSet", "cachedDBRRSet", "getCachedDBRRSet", "setCachedDBRRSet");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.dns_status_and_stats", fields, DnsStatusAndStats.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType dnsViewInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("name", new StringType());
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("viewMatch", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dnsViewMatch;
         }
      }));
      details = new StructType.FieldNameDetails("viewMatch", "viewMatch", "getViewMatch", "setViewMatch");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("recursion", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("recursion", "recursion", "getRecursion", "setRecursion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("viewId", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("viewId", "viewId", "getViewId", "setViewId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("forwarders", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dnsForwarders;
         }
      }));
      details = new StructType.FieldNameDetails("forwarders", "forwarders", "getForwarders", "setForwarders");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("enabled", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("enabled", "enabled", "getEnabled", "setEnabled");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.dns_view", fields, DnsView.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType dnsViewMatchInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("vnic", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("vnic", "vnic", "getVnic", "setVnic");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("ipSet", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("ipSet", "ipSet", "getIpSet", "setIpSet");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("ipAddress", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("ipAddress", "ipAddress", "getIpAddress", "setIpAddress");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.dns_view_match", fields, DnsViewMatch.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType dnsViewsInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("dnsView", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dnsView;
         }
      })));
      details = new StructType.FieldNameDetails("dnsView", "dnsView", "getDnsView", "setDnsView");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.dns_views", fields, DnsViews.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType edgeJobInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("status", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("status", "status", "getStatus", "setStatus");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("edgeId", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("edgeId", "edgeId", "getEdgeId", "setEdgeId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("module", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("module", "module", "getModule", "setModule");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("jobId", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("jobId", "jobId", "getJobId", "setJobId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("errorCode", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("errorCode", "errorCode", "getErrorCode", "setErrorCode");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("result", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.result;
         }
      })));
      details = new StructType.FieldNameDetails("result", "result", "getResult", "setResult");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("startTime", new OptionalType(new DateTimeType()));
      details = new StructType.FieldNameDetails("startTime", "startTime", "getStartTime", "setStartTime");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("message", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("message", "message", "getMessage", "setMessage");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("endTime", new OptionalType(new DateTimeType()));
      details = new StructType.FieldNameDetails("endTime", "endTime", "getEndTime", "setEndTime");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.edge_job", fields, EdgeJob.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType edgeStatusInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("preRulesExists", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("preRulesExists", "preRulesExists", "getPreRulesExists", "setPreRulesExists");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("featureStatuses", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.featureStatus;
         }
      })));
      details = new StructType.FieldNameDetails("featureStatuses", "featureStatuses", "getFeatureStatuses", "setFeatureStatuses");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("timestamp", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("timestamp", "timestamp", "getTimestamp", "setTimestamp");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("publishStatus", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("publishStatus", "publishStatus", "getPublishStatus", "setPublishStatus");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("lastPublishedPreRulesGenerationNumber", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("lastPublishedPreRulesGenerationNumber", "lastPublishedPreRulesGenerationNumber", "getLastPublishedPreRulesGenerationNumber", "setLastPublishedPreRulesGenerationNumber");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("version", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("version", "version", "getVersion", "setVersion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("edgeVmStatus", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.edgeVmStatus;
         }
      })));
      details = new StructType.FieldNameDetails("edgeVmStatus", "edgeVmStatus", "getEdgeVmStatus", "setEdgeVmStatus");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("activeVseHaIndex", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("activeVseHaIndex", "activeVseHaIndex", "getActiveVseHaIndex", "setActiveVseHaIndex");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("systemStatus", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("systemStatus", "systemStatus", "getSystemStatus", "setSystemStatus");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("haVnicInUse", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("haVnicInUse", "haVnicInUse", "getHaVnicInUse", "setHaVnicInUse");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("edgeStatus", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("edgeStatus", "edgeStatus", "getEdgeStatus", "setEdgeStatus");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.edge_status", fields, EdgeStatus.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType edgeSummaryInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("featureCapabilities", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.featureCapabilities;
         }
      }));
      details = new StructType.FieldNameDetails("featureCapabilities", "featureCapabilities", "getFeatureCapabilities", "setFeatureCapabilities");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("edgeType", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("edgeType", "edgeType", "getEdgeType", "setEdgeType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("logicalRouterScopes", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.logicalRouterScopes;
         }
      }));
      details = new StructType.FieldNameDetails("logicalRouterScopes", "logicalRouterScopes", "getLogicalRouterScopes", "setLogicalRouterScopes");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("recentJobInfo", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.edgeJob;
         }
      }));
      details = new StructType.FieldNameDetails("recentJobInfo", "recentJobInfo", "getRecentJobInfo", "setRecentJobInfo");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("hypervisorAssist", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("hypervisorAssist", "hypervisorAssist", "getHypervisorAssist", "setHypervisorAssist");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("edgeAssistId", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("edgeAssistId", "edgeAssistId", "getEdgeAssistId", "setEdgeAssistId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("edgeStatus", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("edgeStatus", "edgeStatus", "getEdgeStatus", "setEdgeStatus");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("edgeAssistInstanceName", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("edgeAssistInstanceName", "edgeAssistInstanceName", "getEdgeAssistInstanceName", "setEdgeAssistInstanceName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("objectId", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("objectId", "objectId", "getObjectId", "setObjectId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("nodeId", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("nodeId", "nodeId", "getNodeId", "setNodeId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("id", "id", "getId", "setId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("datacenterName", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("datacenterName", "datacenterName", "getDatacenterName", "setDatacenterName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("state", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("state", "state", "getState", "setState");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("clientHandle", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("clientHandle", "clientHandle", "getClientHandle", "setClientHandle");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("scope", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.scopeInfo;
         }
      }));
      details = new StructType.FieldNameDetails("scope", "scope", "getScope", "setScope");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("type", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.objectType;
         }
      }));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("revision", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("revision", "revision", "getRevision", "setRevision");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vsmUuid", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("vsmUuid", "vsmUuid", "getVsmUuid", "setVsmUuid");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("description", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("description", "description", "getDescription", "setDescription");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("extendedAttributes", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.extendedAttribute;
         }
      })));
      details = new StructType.FieldNameDetails("extendedAttributes", "extendedAttributes", "getExtendedAttributes", "setExtendedAttributes");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("localEgressEnabled", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("localEgressEnabled", "localEgressEnabled", "getLocalEgressEnabled", "setLocalEgressEnabled");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("universalRevision", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("universalRevision", "universalRevision", "getUniversalRevision", "setUniversalRevision");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("allowedActions", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("allowedActions", "allowedActions", "getAllowedActions", "setAllowedActions");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("objectTypeName", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("objectTypeName", "objectTypeName", "getObjectTypeName", "setObjectTypeName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("isUpgradeAvailable", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("isUpgradeAvailable", "isUpgradeAvailable", "getIsUpgradeAvailable", "setIsUpgradeAvailable");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("isUniversal", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("isUniversal", "isUniversal", "getIsUniversal", "setIsUniversal");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("lrouterUuid", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("lrouterUuid", "lrouterUuid", "getLrouterUuid", "setLrouterUuid");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("appliancesSummary", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.appliancesSummary;
         }
      }));
      details = new StructType.FieldNameDetails("appliancesSummary", "appliancesSummary", "getAppliancesSummary", "setAppliancesSummary");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("apiVersion", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("apiVersion", "apiVersion", "getApiVersion", "setApiVersion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("tenantId", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("tenantId", "tenantId", "getTenantId", "setTenantId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("datacenterMoid", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("datacenterMoid", "datacenterMoid", "getDatacenterMoid", "setDatacenterMoid");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("numberOfConnectedVnics", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("numberOfConnectedVnics", "numberOfConnectedVnics", "getNumberOfConnectedVnics", "setNumberOfConnectedVnics");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.edge_summary", fields, EdgeSummary.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType edgeVmStatusInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("index", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("index", "index", "getIndex", "setIndex");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("haState", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("haState", "haState", "getHaState", "setHaState");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("id", "id", "getId", "setId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("edgeVMStatus", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("edgeVMStatus", "edgeVMStatus", "getEdgeVMStatus", "setEdgeVMStatus");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("preRulesGenerationNumber", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("preRulesGenerationNumber", "preRulesGenerationNumber", "getPreRulesGenerationNumber", "setPreRulesGenerationNumber");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.edge_vm_status", fields, EdgeVmStatus.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType edgeVnicAddressGroupInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("subnetPrefixLength", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("subnetPrefixLength", "subnetPrefixLength", "getSubnetPrefixLength", "setSubnetPrefixLength");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("secondaryAddresses", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.secondaryAddresses;
         }
      }));
      details = new StructType.FieldNameDetails("secondaryAddresses", "secondaryAddresses", "getSecondaryAddresses", "setSecondaryAddresses");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("primaryAddress", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("primaryAddress", "primaryAddress", "getPrimaryAddress", "setPrimaryAddress");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("subnetMask", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("subnetMask", "subnetMask", "getSubnetMask", "setSubnetMask");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.edge_vnic_address_group", fields, EdgeVnicAddressGroup.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType edgeVnicAddressGroupsInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("addressGroups", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.edgeVnicAddressGroup;
         }
      })));
      details = new StructType.FieldNameDetails("addressGroups", "addressGroups", "getAddressGroups", "setAddressGroups");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.edge_vnic_address_groups", fields, EdgeVnicAddressGroups.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType errorResponseInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("status", new IntegerType());
      details = new StructType.FieldNameDetails("status", "status", "getStatus", "setStatus");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("path", new StringType());
      details = new StructType.FieldNameDetails("path", "path", "getPath", "setPath");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("retryable", new BooleanType());
      details = new StructType.FieldNameDetails("retryable", "retryable", "getRetryable", "setRetryable");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("error_code", new StringType());
      details = new StructType.FieldNameDetails("error_code", "errorCode", "getErrorCode", "setErrorCode");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("error_messages", new ListType(new StringType()));
      details = new StructType.FieldNameDetails("error_messages", "errorMessages", "getErrorMessages", "setErrorMessages");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.error_response", fields, ErrorResponse.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType esxConfigInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("num_hosts", new IntegerType());
      details = new StructType.FieldNameDetails("num_hosts", "numHosts", "getNumHosts", "setNumHosts");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("availability_zone", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("availability_zone", "availabilityZone", "getAvailabilityZone", "setAvailabilityZone");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.esx_config", fields, EsxConfig.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType esxHostInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("availability_zone", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("availability_zone", "availabilityZone", "getAvailabilityZone", "setAvailabilityZone");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("esx_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("esx_id", "esxId", "getEsxId", "setEsxId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("hostname", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("hostname", "hostname", "getHostname", "setHostname");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("provider", new StringType());
      details = new StructType.FieldNameDetails("provider", "provider", "getProvider", "setProvider");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("mac_address", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("mac_address", "macAddress", "getMacAddress", "setMacAddress");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("custom_properties", new OptionalType(new MapType(new StringType(), new StringType())));
      details = new StructType.FieldNameDetails("custom_properties", "customProperties", "getCustomProperties", "setCustomProperties");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("esx_state", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("esx_state", "esxState", "getEsxState", "setEsxState");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.esx_host", fields, EsxHost.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType extendedAttributeInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("value", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("value", "value", "getValue", "setValue");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.extended_attribute", fields, ExtendedAttribute.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType featureCapabilitiesInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("timestamp", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("timestamp", "timestamp", "getTimestamp", "setTimestamp");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("featureCapabilities", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.featureCapability;
         }
      })));
      details = new StructType.FieldNameDetails("featureCapabilities", "featureCapabilities", "getFeatureCapabilities", "setFeatureCapabilities");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.feature_capabilities", fields, FeatureCapabilities.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType featureCapabilityInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("configurationLimits", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.keyValueAttributes;
         }
      })));
      details = new StructType.FieldNameDetails("configurationLimits", "configurationLimits", "getConfigurationLimits", "setConfigurationLimits");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("isSupported", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("isSupported", "isSupported", "getIsSupported", "setIsSupported");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("service", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("service", "service", "getService", "setService");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("permission", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.licenceAclPermissions;
         }
      }));
      details = new StructType.FieldNameDetails("permission", "permission", "getPermission", "setPermission");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.feature_capability", fields, FeatureCapability.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType featureStatusInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("status", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("status", "status", "getStatus", "setStatus");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("configured", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("configured", "configured", "getConfigured", "setConfigured");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("serverStatus", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("serverStatus", "serverStatus", "getServerStatus", "setServerStatus");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("publishStatus", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("publishStatus", "publishStatus", "getPublishStatus", "setPublishStatus");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("service", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("service", "service", "getService", "setService");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.feature_status", fields, FeatureStatus.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType firewallConfigInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("firewallRules", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.firewallRules;
         }
      }));
      details = new StructType.FieldNameDetails("firewallRules", "firewallRules", "getFirewallRules", "setFirewallRules");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("featureType", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("featureType", "featureType", "getFeatureType", "setFeatureType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("version", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("version", "version", "getVersion", "setVersion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("template", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("template", "template", "getTemplate", "setTemplate");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("globalConfig", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.firewallGlobalConfig;
         }
      }));
      details = new StructType.FieldNameDetails("globalConfig", "globalConfig", "getGlobalConfig", "setGlobalConfig");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("enabled", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("enabled", "enabled", "getEnabled", "setEnabled");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("defaultPolicy", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.firewallDefaultPolicy;
         }
      }));
      details = new StructType.FieldNameDetails("defaultPolicy", "defaultPolicy", "getDefaultPolicy", "setDefaultPolicy");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.firewall_config", fields, FirewallConfig.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType firewallDashboardStatsInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("connections", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("connections", "connections", "getConnections", "setConnections");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.firewall_dashboard_stats", fields, FirewallDashboardStats.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType firewallDefaultPolicyInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("action", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("action", "action", "getAction", "setAction");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("loggingEnabled", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("loggingEnabled", "loggingEnabled", "getLoggingEnabled", "setLoggingEnabled");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.firewall_default_policy", fields, FirewallDefaultPolicy.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType firewallGlobalConfigInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("tcpAllowOutOfWindowPackets", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("tcpAllowOutOfWindowPackets", "tcpAllowOutOfWindowPackets", "getTcpAllowOutOfWindowPackets", "setTcpAllowOutOfWindowPackets");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("udpTimeout", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("udpTimeout", "udpTimeout", "getUdpTimeout", "setUdpTimeout");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("ipGenericTimeout", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("ipGenericTimeout", "ipGenericTimeout", "getIpGenericTimeout", "setIpGenericTimeout");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("tcpPickOngoingConnections", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("tcpPickOngoingConnections", "tcpPickOngoingConnections", "getTcpPickOngoingConnections", "setTcpPickOngoingConnections");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("tcpTimeoutOpen", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("tcpTimeoutOpen", "tcpTimeoutOpen", "getTcpTimeoutOpen", "setTcpTimeoutOpen");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("tcpTimeoutClose", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("tcpTimeoutClose", "tcpTimeoutClose", "getTcpTimeoutClose", "setTcpTimeoutClose");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("icmp6Timeout", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("icmp6Timeout", "icmp6Timeout", "getIcmp6Timeout", "setIcmp6Timeout");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("dropIcmpReplays", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("dropIcmpReplays", "dropIcmpReplays", "getDropIcmpReplays", "setDropIcmpReplays");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("logIcmpErrors", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("logIcmpErrors", "logIcmpErrors", "getLogIcmpErrors", "setLogIcmpErrors");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("tcpSendResetForClosedVsePorts", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("tcpSendResetForClosedVsePorts", "tcpSendResetForClosedVsePorts", "getTcpSendResetForClosedVsePorts", "setTcpSendResetForClosedVsePorts");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("dropInvalidTraffic", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("dropInvalidTraffic", "dropInvalidTraffic", "getDropInvalidTraffic", "setDropInvalidTraffic");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("enableSynFloodProtection", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("enableSynFloodProtection", "enableSynFloodProtection", "getEnableSynFloodProtection", "setEnableSynFloodProtection");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("icmpTimeout", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("icmpTimeout", "icmpTimeout", "getIcmpTimeout", "setIcmpTimeout");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("tcpTimeoutEstablished", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("tcpTimeoutEstablished", "tcpTimeoutEstablished", "getTcpTimeoutEstablished", "setTcpTimeoutEstablished");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("logInvalidTraffic", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("logInvalidTraffic", "logInvalidTraffic", "getLogInvalidTraffic", "setLogInvalidTraffic");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.firewall_global_config", fields, FirewallGlobalConfig.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType firewallRuleStatsInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("timestamp", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("timestamp", "timestamp", "getTimestamp", "setTimestamp");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("connectionCount", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("connectionCount", "connectionCount", "getConnectionCount", "setConnectionCount");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("byteCount", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("byteCount", "byteCount", "getByteCount", "setByteCount");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("packetCount", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("packetCount", "packetCount", "getPacketCount", "setPacketCount");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.firewall_rule_stats", fields, FirewallRuleStats.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType firewallRulesInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("firewallRules", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.nsxfirewallrule;
         }
      })));
      details = new StructType.FieldNameDetails("firewallRules", "firewallRules", "getFirewallRules", "setFirewallRules");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.firewall_rules", fields, FirewallRules.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType glcmBundleInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("s3Bucket", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("s3Bucket", "s3Bucket", "getS3Bucket", "setS3Bucket");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("id", "id", "getId", "setId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.glcm_bundle", fields, GlcmBundle.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType hostLeaseInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("macAddress", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("macAddress", "macAddress", "getMacAddress", "setMacAddress");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("ends", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("ends", "ends", "getEnds", "setEnds");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("abandoned", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("abandoned", "abandoned", "getAbandoned", "setAbandoned");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("cltt", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("cltt", "cltt", "getCltt", "setCltt");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("clientHostname", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("clientHostname", "clientHostname", "getClientHostname", "setClientHostname");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("starts", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("starts", "starts", "getStarts", "setStarts");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("bindingState", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("bindingState", "bindingState", "getBindingState", "setBindingState");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("hardwareType", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("hardwareType", "hardwareType", "getHardwareType", "setHardwareType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("tsfp", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("tsfp", "tsfp", "getTsfp", "setTsfp");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("uid", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("uid", "uid", "getUid", "setUid");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("nextBindingState", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("nextBindingState", "nextBindingState", "getNextBindingState", "setNextBindingState");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("ipAddress", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("ipAddress", "ipAddress", "getIpAddress", "setIpAddress");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("tstp", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("tstp", "tstp", "getTstp", "setTstp");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.host_lease_info", fields, HostLeaseInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType interactionPermissionsInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("managePermission", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("managePermission", "managePermission", "getManagePermission", "setManagePermission");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("viewPermission", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("viewPermission", "viewPermission", "getViewPermission", "setViewPermission");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.interaction_permissions", fields, InteractionPermissions.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType interfacesDashboardStatsInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("vnic_7_in_pkt", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_7_in_pkt", "vnic7InPkt", "getVnic7InPkt", "setVnic7InPkt");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_0_in_byte", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_0_in_byte", "vnic0InByte", "getVnic0InByte", "setVnic0InByte");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_8_out_pkt", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_8_out_pkt", "vnic8OutPkt", "getVnic8OutPkt", "setVnic8OutPkt");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_5_in_byte", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_5_in_byte", "vnic5InByte", "getVnic5InByte", "setVnic5InByte");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_2_in_pkt", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_2_in_pkt", "vnic2InPkt", "getVnic2InPkt", "setVnic2InPkt");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_3_in_pkt", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_3_in_pkt", "vnic3InPkt", "getVnic3InPkt", "setVnic3InPkt");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_6_out_byte", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_6_out_byte", "vnic6OutByte", "getVnic6OutByte", "setVnic6OutByte");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_3_in_byte", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_3_in_byte", "vnic3InByte", "getVnic3InByte", "setVnic3InByte");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_8_in_pkt", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_8_in_pkt", "vnic8InPkt", "getVnic8InPkt", "setVnic8InPkt");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_1_in_byte", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_1_in_byte", "vnic1InByte", "getVnic1InByte", "setVnic1InByte");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_1_out_pkt", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_1_out_pkt", "vnic1OutPkt", "getVnic1OutPkt", "setVnic1OutPkt");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_5_out_byte", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_5_out_byte", "vnic5OutByte", "getVnic5OutByte", "setVnic5OutByte");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_0_out_pkt", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_0_out_pkt", "vnic0OutPkt", "getVnic0OutPkt", "setVnic0OutPkt");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_0_out_byte", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_0_out_byte", "vnic0OutByte", "getVnic0OutByte", "setVnic0OutByte");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_6_out_pkt", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_6_out_pkt", "vnic6OutPkt", "getVnic6OutPkt", "setVnic6OutPkt");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_3_out_byte", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_3_out_byte", "vnic3OutByte", "getVnic3OutByte", "setVnic3OutByte");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_7_in_byte", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_7_in_byte", "vnic7InByte", "getVnic7InByte", "setVnic7InByte");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_1_out_byte", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_1_out_byte", "vnic1OutByte", "getVnic1OutByte", "setVnic1OutByte");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_9_out_pkt", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_9_out_pkt", "vnic9OutPkt", "getVnic9OutPkt", "setVnic9OutPkt");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_9_in_pkt", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_9_in_pkt", "vnic9InPkt", "getVnic9InPkt", "setVnic9InPkt");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_4_in_byte", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_4_in_byte", "vnic4InByte", "getVnic4InByte", "setVnic4InByte");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_5_out_pkt", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_5_out_pkt", "vnic5OutPkt", "getVnic5OutPkt", "setVnic5OutPkt");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_2_out_pkt", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_2_out_pkt", "vnic2OutPkt", "getVnic2OutPkt", "setVnic2OutPkt");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_2_in_byte", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_2_in_byte", "vnic2InByte", "getVnic2InByte", "setVnic2InByte");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_5_in_pkt", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_5_in_pkt", "vnic5InPkt", "getVnic5InPkt", "setVnic5InPkt");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_7_out_pkt", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_7_out_pkt", "vnic7OutPkt", "getVnic7OutPkt", "setVnic7OutPkt");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_3_out_pkt", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_3_out_pkt", "vnic3OutPkt", "getVnic3OutPkt", "setVnic3OutPkt");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_4_out_pkt", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_4_out_pkt", "vnic4OutPkt", "getVnic4OutPkt", "setVnic4OutPkt");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_4_out_byte", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_4_out_byte", "vnic4OutByte", "getVnic4OutByte", "setVnic4OutByte");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_1_in_pkt", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_1_in_pkt", "vnic1InPkt", "getVnic1InPkt", "setVnic1InPkt");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_2_out_byte", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_2_out_byte", "vnic2OutByte", "getVnic2OutByte", "setVnic2OutByte");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_6_in_byte", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_6_in_byte", "vnic6InByte", "getVnic6InByte", "setVnic6InByte");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_0_in_pkt", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_0_in_pkt", "vnic0InPkt", "getVnic0InPkt", "setVnic0InPkt");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_9_in_byte", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_9_in_byte", "vnic9InByte", "getVnic9InByte", "setVnic9InByte");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_7_out_byte", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_7_out_byte", "vnic7OutByte", "getVnic7OutByte", "setVnic7OutByte");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_4_in_pkt", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_4_in_pkt", "vnic4InPkt", "getVnic4InPkt", "setVnic4InPkt");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_9_out_byte", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_9_out_byte", "vnic9OutByte", "getVnic9OutByte", "setVnic9OutByte");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_8_out_byte", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_8_out_byte", "vnic8OutByte", "getVnic8OutByte", "setVnic8OutByte");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_8_in_byte", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_8_in_byte", "vnic8InByte", "getVnic8InByte", "setVnic8InByte");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vnic_6_in_pkt", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("vnic_6_in_pkt", "vnic6InPkt", "getVnic6InPkt", "setVnic6InPkt");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.interfaces_dashboard_stats", fields, InterfacesDashboardStats.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType ipAddressesInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("ipAddress", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("ipAddress", "ipAddress", "getIpAddress", "setIpAddress");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.ip_addresses", fields, IpAddresses.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType ipsecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("featureType", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("featureType", "featureType", "getFeatureType", "setFeatureType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("logging", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.logging;
         }
      }));
      details = new StructType.FieldNameDetails("logging", "logging", "getLogging", "setLogging");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("global", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.ipsecGlobalConfig;
         }
      }));
      details = new StructType.FieldNameDetails("global", "global", "getGlobal", "setGlobal");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("enabled", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("enabled", "enabled", "getEnabled", "setEnabled");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("sites", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.ipsecSites;
         }
      }));
      details = new StructType.FieldNameDetails("sites", "sites", "getSites", "setSites");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("disableEvent", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("disableEvent", "disableEvent", "getDisableEvent", "setDisableEvent");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("version", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("version", "version", "getVersion", "setVersion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("template", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("template", "template", "getTemplate", "setTemplate");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.ipsec", fields, Ipsec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType ipsecDashboardStatsInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("ipsecBytesOut", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("ipsecBytesOut", "ipsecBytesOut", "getIpsecBytesOut", "setIpsecBytesOut");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("ipsecBytesIn", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("ipsecBytesIn", "ipsecBytesIn", "getIpsecBytesIn", "setIpsecBytesIn");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("ipsecTunnels", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("ipsecTunnels", "ipsecTunnels", "getIpsecTunnels", "setIpsecTunnels");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.ipsec_dashboard_stats", fields, IpsecDashboardStats.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType ipsecGlobalConfigInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("psk", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("psk", "psk", "getPsk", "setPsk");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("caCertificates", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.caCertificates;
         }
      }));
      details = new StructType.FieldNameDetails("caCertificates", "caCertificates", "getCaCertificates", "setCaCertificates");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("serviceCertificate", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("serviceCertificate", "serviceCertificate", "getServiceCertificate", "setServiceCertificate");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("crlCertificates", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.crlCertificates;
         }
      }));
      details = new StructType.FieldNameDetails("crlCertificates", "crlCertificates", "getCrlCertificates", "setCrlCertificates");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("extension", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("extension", "extension", "getExtension", "setExtension");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.ipsec_global_config", fields, IpsecGlobalConfig.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType ipsecSiteInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("psk", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("psk", "psk", "getPsk", "setPsk");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("localId", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("localId", "localId", "getLocalId", "setLocalId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("enablePfs", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("enablePfs", "enablePfs", "getEnablePfs", "setEnablePfs");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("authenticationMode", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("authenticationMode", "authenticationMode", "getAuthenticationMode", "setAuthenticationMode");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("peerSubnets", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.subnets;
         }
      }));
      details = new StructType.FieldNameDetails("peerSubnets", "peerSubnets", "getPeerSubnets", "setPeerSubnets");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("dhGroup", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("dhGroup", "dhGroup", "getDhGroup", "setDhGroup");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("siteId", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("siteId", "siteId", "getSiteId", "setSiteId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("description", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("description", "description", "getDescription", "setDescription");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("peerIp", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("peerIp", "peerIp", "getPeerIp", "setPeerIp");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("certificate", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("certificate", "certificate", "getCertificate", "setCertificate");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("localIp", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("localIp", "localIp", "getLocalIp", "setLocalIp");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("encryptionAlgorithm", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("encryptionAlgorithm", "encryptionAlgorithm", "getEncryptionAlgorithm", "setEncryptionAlgorithm");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("enabled", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("enabled", "enabled", "getEnabled", "setEnabled");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("mtu", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("mtu", "mtu", "getMtu", "setMtu");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("extension", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("extension", "extension", "getExtension", "setExtension");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("peerId", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("peerId", "peerId", "getPeerId", "setPeerId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("localSubnets", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.subnets;
         }
      }));
      details = new StructType.FieldNameDetails("localSubnets", "localSubnets", "getLocalSubnets", "setLocalSubnets");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.ipsec_site", fields, IpsecSite.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType ipsecSiteIKEStatusInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("channelStatus", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("channelStatus", "channelStatus", "getChannelStatus", "setChannelStatus");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("channelState", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("channelState", "channelState", "getChannelState", "setChannelState");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("peerIpAddress", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("peerIpAddress", "peerIpAddress", "getPeerIpAddress", "setPeerIpAddress");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("localIpAddress", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("localIpAddress", "localIpAddress", "getLocalIpAddress", "setLocalIpAddress");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("peerSubnets", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("peerSubnets", "peerSubnets", "getPeerSubnets", "setPeerSubnets");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("peerId", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("peerId", "peerId", "getPeerId", "setPeerId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("lastInformationalMessage", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("lastInformationalMessage", "lastInformationalMessage", "getLastInformationalMessage", "setLastInformationalMessage");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("localSubnets", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("localSubnets", "localSubnets", "getLocalSubnets", "setLocalSubnets");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.ipsec_site_IKE_status", fields, IpsecSiteIKEStatus.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType ipsecSiteStatsInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("rxBytesOnSite", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("rxBytesOnSite", "rxBytesOnSite", "getRxBytesOnSite", "setRxBytesOnSite");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("tunnelStats", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.ipsecTunnelStats;
         }
      })));
      details = new StructType.FieldNameDetails("tunnelStats", "tunnelStats", "getTunnelStats", "setTunnelStats");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("ikeStatus", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.ipsecSiteIKEStatus;
         }
      }));
      details = new StructType.FieldNameDetails("ikeStatus", "ikeStatus", "getIkeStatus", "setIkeStatus");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("siteStatus", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("siteStatus", "siteStatus", "getSiteStatus", "setSiteStatus");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("txBytesFromSite", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("txBytesFromSite", "txBytesFromSite", "getTxBytesFromSite", "setTxBytesFromSite");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.ipsec_site_stats", fields, IpsecSiteStats.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType ipsecSitesInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("sites", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.ipsecSite;
         }
      })));
      details = new StructType.FieldNameDetails("sites", "sites", "getSites", "setSites");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.ipsec_sites", fields, IpsecSites.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType ipsecStatusAndStatsInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("timeStamp", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("timeStamp", "timeStamp", "getTimeStamp", "setTimeStamp");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("serverStatus", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("serverStatus", "serverStatus", "getServerStatus", "setServerStatus");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("siteStatistics", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.ipsecSiteStats;
         }
      })));
      details = new StructType.FieldNameDetails("siteStatistics", "siteStatistics", "getSiteStatistics", "setSiteStatistics");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.ipsec_status_and_stats", fields, IpsecStatusAndStats.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType ipsecTunnelStatsInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("tunnelStatus", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("tunnelStatus", "tunnelStatus", "getTunnelStatus", "setTunnelStatus");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("peerSPI", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("peerSPI", "peerSPI", "getPeerSPI", "setPeerSPI");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("rxBytesOnLocalSubnet", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("rxBytesOnLocalSubnet", "rxBytesOnLocalSubnet", "getRxBytesOnLocalSubnet", "setRxBytesOnLocalSubnet");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("establishedDate", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("establishedDate", "establishedDate", "getEstablishedDate", "setEstablishedDate");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("peerSubnet", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("peerSubnet", "peerSubnet", "getPeerSubnet", "setPeerSubnet");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("authenticationAlgorithm", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("authenticationAlgorithm", "authenticationAlgorithm", "getAuthenticationAlgorithm", "setAuthenticationAlgorithm");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("tunnelState", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("tunnelState", "tunnelState", "getTunnelState", "setTunnelState");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("txBytesFromLocalSubnet", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("txBytesFromLocalSubnet", "txBytesFromLocalSubnet", "getTxBytesFromLocalSubnet", "setTxBytesFromLocalSubnet");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("lastInformationalMessage", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("lastInformationalMessage", "lastInformationalMessage", "getLastInformationalMessage", "setLastInformationalMessage");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("localSPI", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("localSPI", "localSPI", "getLocalSPI", "setLocalSPI");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("encryptionAlgorithm", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("encryptionAlgorithm", "encryptionAlgorithm", "getEncryptionAlgorithm", "setEncryptionAlgorithm");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("localSubnet", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("localSubnet", "localSubnet", "getLocalSubnet", "setLocalSubnet");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.ipsec_tunnel_stats", fields, IpsecTunnelStats.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType keyValueAttributesInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("value", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("value", "value", "getValue", "setValue");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("key", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("key", "key", "getKey", "setKey");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.key_value_attributes", fields, KeyValueAttributes.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType l2ExtensionInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("tunnelId", new IntegerType());
      details = new StructType.FieldNameDetails("tunnelId", "tunnelId", "getTunnelId", "setTunnelId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.l2_extension", fields, L2Extension.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType l2vpnStatsInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("tunnelStatus", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("tunnelStatus", "tunnelStatus", "getTunnelStatus", "setTunnelStatus");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("establishedDate", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("establishedDate", "establishedDate", "getEstablishedDate", "setEstablishedDate");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("droppedRxPackets", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("droppedRxPackets", "droppedRxPackets", "getDroppedRxPackets", "setDroppedRxPackets");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("encryptionAlgorithm", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("encryptionAlgorithm", "encryptionAlgorithm", "getEncryptionAlgorithm", "setEncryptionAlgorithm");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("failureMessage", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("failureMessage", "failureMessage", "getFailureMessage", "setFailureMessage");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("txBytesFromLocalSubnet", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("txBytesFromLocalSubnet", "txBytesFromLocalSubnet", "getTxBytesFromLocalSubnet", "setTxBytesFromLocalSubnet");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("rxBytesOnLocalSubnet", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("rxBytesOnLocalSubnet", "rxBytesOnLocalSubnet", "getRxBytesOnLocalSubnet", "setRxBytesOnLocalSubnet");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("droppedTxPackets", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("droppedTxPackets", "droppedTxPackets", "getDroppedTxPackets", "setDroppedTxPackets");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("lastUpdatedTime", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("lastUpdatedTime", "lastUpdatedTime", "getLastUpdatedTime", "setLastUpdatedTime");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.l2vpn_stats", fields, L2vpnStats.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType l2vpnStatusAndStatsInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("timeStamp", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("timeStamp", "timeStamp", "getTimeStamp", "setTimeStamp");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("serverStatus", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("serverStatus", "serverStatus", "getServerStatus", "setServerStatus");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("siteStats", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.l2vpnStats;
         }
      })));
      details = new StructType.FieldNameDetails("siteStats", "siteStats", "getSiteStats", "setSiteStats");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.l2vpn_status_and_stats", fields, L2vpnStatusAndStats.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType licenceAclPermissionsInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("dataPermission", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dataPermissions;
         }
      }));
      details = new StructType.FieldNameDetails("dataPermission", "dataPermission", "getDataPermission", "setDataPermission");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("isLicensed", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("isLicensed", "isLicensed", "getIsLicensed", "setIsLicensed");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("accessPermission", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.interactionPermissions;
         }
      }));
      details = new StructType.FieldNameDetails("accessPermission", "accessPermission", "getAccessPermission", "setAccessPermission");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.licence_acl_permissions", fields, LicenceAclPermissions.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType loadBalancerDashboardStatsInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("lbBpsIn", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("lbBpsIn", "lbBpsIn", "getLbBpsIn", "setLbBpsIn");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("lbHttpReqs", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("lbHttpReqs", "lbHttpReqs", "getLbHttpReqs", "setLbHttpReqs");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("lbBpsOut", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("lbBpsOut", "lbBpsOut", "getLbBpsOut", "setLbBpsOut");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("lbSessions", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("lbSessions", "lbSessions", "getLbSessions", "setLbSessions");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.load_balancer_dashboard_stats", fields, LoadBalancerDashboardStats.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType loggingInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("logLevel", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("logLevel", "logLevel", "getLogLevel", "setLogLevel");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("enable", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("enable", "enable", "getEnable", "setEnable");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.logging", fields, Logging.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType logicalRouterScopeInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("type", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("id", "id", "getId", "setId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.logical_router_scope", fields, LogicalRouterScope.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType logicalRouterScopesInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("logicalRouterScope", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.logicalRouterScope;
         }
      })));
      details = new StructType.FieldNameDetails("logicalRouterScope", "logicalRouterScope", "getLogicalRouterScope", "setLogicalRouterScope");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.logical_router_scopes", fields, LogicalRouterScopes.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType macAddressInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("edgeVmHaIndex", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("edgeVmHaIndex", "edgeVmHaIndex", "getEdgeVmHaIndex", "setEdgeVmHaIndex");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("value", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("value", "value", "getValue", "setValue");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.mac_address", fields, MacAddress.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType maintenanceWindowInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("day_of_week", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("day_of_week", "dayOfWeek", "getDayOfWeek", "setDayOfWeek");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("hour_of_day", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("hour_of_day", "hourOfDay", "getHourOfDay", "setHourOfDay");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.maintenance_window", fields, MaintenanceWindow.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType maintenanceWindowEntryInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("reservation_schedule", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.reservationSchedule;
         }
      }));
      details = new StructType.FieldNameDetails("reservation_schedule", "reservationSchedule", "getReservationSchedule", "setReservationSchedule");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("reservation_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("reservation_id", "reservationId", "getReservationId", "setReservationId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("is_undergoing_maintenance", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("is_undergoing_maintenance", "isUndergoingMaintenance", "getIsUndergoingMaintenance", "setIsUndergoingMaintenance");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("sddc_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("sddc_id", "sddcId", "getSddcId", "setSddcId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.maintenance_window_entry", fields, MaintenanceWindowEntry.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType maintenanceWindowGetInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("day_of_week", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("day_of_week", "dayOfWeek", "getDayOfWeek", "setDayOfWeek");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("hour_of_day", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("hour_of_day", "hourOfDay", "getHourOfDay", "setHourOfDay");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("duration_min", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("duration_min", "durationMin", "getDurationMin", "setDurationMin");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("version", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("version", "version", "getVersion", "setVersion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.maintenance_window_get", fields, MaintenanceWindowGet.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType mapZonesRequestInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("connected_account_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("connected_account_id", "connectedAccountId", "getConnectedAccountId", "setConnectedAccountId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("org_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("org_id", "orgId", "getOrgId", "setOrgId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("petronas_regions_to_map", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("petronas_regions_to_map", "petronasRegionsToMap", "getPetronasRegionsToMap", "setPetronasRegionsToMap");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.map_zones_request", fields, MapZonesRequest.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType metaDashboardStatsInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("vnics", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.vnic;
         }
      })));
      details = new StructType.FieldNameDetails("vnics", "vnics", "getVnics", "setVnics");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("endTime", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("endTime", "endTime", "getEndTime", "setEndTime");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("startTime", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("startTime", "startTime", "getStartTime", "setStartTime");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("interval", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("interval", "interval", "getInterval", "setInterval");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.meta_dashboard_stats", fields, MetaDashboardStats.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType metadataInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("timestamp", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("timestamp", "timestamp", "getTimestamp", "setTimestamp");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("cycle_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("cycle_id", "cycleId", "getCycleId", "setCycleId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.metadata", fields, Metadata.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType natInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("rules", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.natRules;
         }
      }));
      details = new StructType.FieldNameDetails("rules", "rules", "getRules", "setRules");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("featureType", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("featureType", "featureType", "getFeatureType", "setFeatureType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("version", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("version", "version", "getVersion", "setVersion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("enabled", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("enabled", "enabled", "getEnabled", "setEnabled");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("template", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("template", "template", "getTemplate", "setTemplate");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.nat", fields, Nat.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType natRulesInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("natRulesDtos", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.nsxnatrule;
         }
      })));
      details = new StructType.FieldNameDetails("natRulesDtos", "natRulesDtos", "getNatRulesDtos", "setNatRulesDtos");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.nat_rules", fields, NatRules.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType nsxfirewallruleInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("ruleType", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("ruleType", "ruleType", "getRuleType", "setRuleType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("description", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("description", "description", "getDescription", "setDescription");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("ruleId", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("ruleId", "ruleId", "getRuleId", "setRuleId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("matchTranslated", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("matchTranslated", "matchTranslated", "getMatchTranslated", "setMatchTranslated");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("invalidApplication", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("invalidApplication", "invalidApplication", "getInvalidApplication", "setInvalidApplication");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("direction", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("direction", "direction", "getDirection", "setDirection");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("statistics", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.firewallRuleStats;
         }
      }));
      details = new StructType.FieldNameDetails("statistics", "statistics", "getStatistics", "setStatistics");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("invalidSource", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("invalidSource", "invalidSource", "getInvalidSource", "setInvalidSource");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("loggingEnabled", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("loggingEnabled", "loggingEnabled", "getLoggingEnabled", "setLoggingEnabled");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("destination", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.addressFWSourceDestination;
         }
      }));
      details = new StructType.FieldNameDetails("destination", "destination", "getDestination", "setDestination");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("enabled", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("enabled", "enabled", "getEnabled", "setEnabled");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("application", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.application;
         }
      }));
      details = new StructType.FieldNameDetails("application", "application", "getApplication", "setApplication");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("source", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.addressFWSourceDestination;
         }
      }));
      details = new StructType.FieldNameDetails("source", "source", "getSource", "setSource");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("action", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("action", "action", "getAction", "setAction");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("invalidDestination", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("invalidDestination", "invalidDestination", "getInvalidDestination", "setInvalidDestination");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("ruleTag", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("ruleTag", "ruleTag", "getRuleTag", "setRuleTag");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.nsxfirewallrule", fields, Nsxfirewallrule.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType nsxfirewallserviceInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("sourcePort", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("sourcePort", "sourcePort", "getSourcePort", "setSourcePort");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("protocol", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("protocol", "protocol", "getProtocol", "setProtocol");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("port", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("port", "port", "getPort", "setPort");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("icmpType", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("icmpType", "icmpType", "getIcmpType", "setIcmpType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.nsxfirewallservice", fields, Nsxfirewallservice.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType nsxl2vpnInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("listenerIps", new ListType(new StringType()));
      details = new StructType.FieldNameDetails("listenerIps", "listenerIps", "getListenerIps", "setListenerIps");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("enabled", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("enabled", "enabled", "getEnabled", "setEnabled");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("sites", new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.sites;
         }
      });
      details = new StructType.FieldNameDetails("sites", "sites", "getSites", "setSites");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.nsxl2vpn", fields, Nsxl2vpn.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType nsxnatruleInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("vnic", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("vnic", "vnic", "getVnic", "setVnic");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("ruleType", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("ruleType", "ruleType", "getRuleType", "setRuleType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("protocol", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("protocol", "protocol", "getProtocol", "setProtocol");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("description", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("description", "description", "getDescription", "setDescription");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("ruleId", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("ruleId", "ruleId", "getRuleId", "setRuleId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("snatMatchDestinationPort", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("snatMatchDestinationPort", "snatMatchDestinationPort", "getSnatMatchDestinationPort", "setSnatMatchDestinationPort");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("originalAddress", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("originalAddress", "originalAddress", "getOriginalAddress", "setOriginalAddress");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("dnatMatchSourceAddress", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("dnatMatchSourceAddress", "dnatMatchSourceAddress", "getDnatMatchSourceAddress", "setDnatMatchSourceAddress");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("dnatMatchSourcePort", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("dnatMatchSourcePort", "dnatMatchSourcePort", "getDnatMatchSourcePort", "setDnatMatchSourcePort");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("snatMatchDestinationAddress", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("snatMatchDestinationAddress", "snatMatchDestinationAddress", "getSnatMatchDestinationAddress", "setSnatMatchDestinationAddress");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("originalPort", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("originalPort", "originalPort", "getOriginalPort", "setOriginalPort");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("loggingEnabled", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("loggingEnabled", "loggingEnabled", "getLoggingEnabled", "setLoggingEnabled");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("translatedAddress", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("translatedAddress", "translatedAddress", "getTranslatedAddress", "setTranslatedAddress");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("enabled", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("enabled", "enabled", "getEnabled", "setEnabled");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("icmpType", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("icmpType", "icmpType", "getIcmpType", "setIcmpType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("translatedPort", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("translatedPort", "translatedPort", "getTranslatedPort", "setTranslatedPort");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("action", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("action", "action", "getAction", "setAction");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("ruleTag", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("ruleTag", "ruleTag", "getRuleTag", "setRuleTag");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.nsxnatrule", fields, Nsxnatrule.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType nsxsiteInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("secureTraffic", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("secureTraffic", "secureTraffic", "getSecureTraffic", "setSecureTraffic");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("siteId", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("siteId", "siteId", "getSiteId", "setSiteId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("password", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("password", "password", "getPassword", "setPassword");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("userId", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("userId", "userId", "getUserId", "setUserId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("description", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("description", "description", "getDescription", "setDescription");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.nsxsite", fields, Nsxsite.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType objectTypeInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.object_type", fields, ObjectType.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType offerInstancesHolderInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("on_demand", new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.onDemandOfferInstance;
         }
      });
      details = new StructType.FieldNameDetails("on_demand", "onDemand", "getOnDemand", "setOnDemand");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("offers", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.termOfferInstance;
         }
      }));
      details = new StructType.FieldNameDetails("offers", "offers", "getOffers", "setOffers");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.offer_instances_holder", fields, OfferInstancesHolder.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType onDemandOfferInstanceInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("product_type", new StringType());
      details = new StructType.FieldNameDetails("product_type", "productType", "getProductType", "setProductType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("name", new StringType());
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("currency", new StringType());
      details = new StructType.FieldNameDetails("currency", "currency", "getCurrency", "setCurrency");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("region", new StringType());
      details = new StructType.FieldNameDetails("region", "region", "getRegion", "setRegion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("unit_price", new StringType());
      details = new StructType.FieldNameDetails("unit_price", "unitPrice", "getUnitPrice", "setUnitPrice");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("monthly_cost", new StringType());
      details = new StructType.FieldNameDetails("monthly_cost", "monthlyCost", "getMonthlyCost", "setMonthlyCost");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("version", new StringType());
      details = new StructType.FieldNameDetails("version", "version", "getVersion", "setVersion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("description", new StringType());
      details = new StructType.FieldNameDetails("description", "description", "getDescription", "setDescription");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.on_demand_offer_instance", fields, OnDemandOfferInstance.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType orgConfigurationInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("provider", new StringType());
      details = new StructType.FieldNameDetails("provider", "provider", "getProvider", "setProvider");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.org_configuration", fields, OrgConfiguration.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType orgPropertiesInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("values", new OptionalType(new MapType(new StringType(), new StringType())));
      details = new StructType.FieldNameDetails("values", "values", "getValues", "setValues");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.org_properties", fields, OrgProperties.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType organizationInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("updated", new DateTimeType());
      details = new StructType.FieldNameDetails("updated", "updated", "getUpdated", "setUpdated");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("user_id", new StringType());
      details = new StructType.FieldNameDetails("user_id", "userId", "getUserId", "setUserId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("updated_by_user_id", new StringType());
      details = new StructType.FieldNameDetails("updated_by_user_id", "updatedByUserId", "getUpdatedByUserId", "setUpdatedByUserId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("created", new DateTimeType());
      details = new StructType.FieldNameDetails("created", "created", "getCreated", "setCreated");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("version", new IntegerType());
      details = new StructType.FieldNameDetails("version", "version", "getVersion", "setVersion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("updated_by_user_name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("updated_by_user_name", "updatedByUserName", "getUpdatedByUserName", "setUpdatedByUserName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("user_name", new StringType());
      details = new StructType.FieldNameDetails("user_name", "userName", "getUserName", "setUserName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("id", new StringType());
      details = new StructType.FieldNameDetails("id", "id", "getId", "setId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("display_name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("display_name", "displayName", "getDisplayName", "setDisplayName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("sla", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("sla", "sla", "getSla", "setSla");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("project_state", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("project_state", "projectState", "getProjectState", "setProjectState");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("properties", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.orgProperties;
         }
      }));
      details = new StructType.FieldNameDetails("properties", "properties", "getProperties", "setProperties");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("cloud_configurations", new OptionalType(new MapType(new StringType(), new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.awsOrgConfiguration;
         }
      })));
      details = new StructType.FieldNameDetails("cloud_configurations", "cloudConfigurations", "getCloudConfigurations", "setCloudConfigurations");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.organization", fields, Organization.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType pagedEdgeListInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("edgePage", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dataPageEdgeSummary;
         }
      }));
      details = new StructType.FieldNameDetails("edgePage", "edgePage", "getEdgePage", "setEdgePage");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.paged_edge_list", fields, PagedEdgeList.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType pagingInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("sortOrderAscending", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("sortOrderAscending", "sortOrderAscending", "getSortOrderAscending", "setSortOrderAscending");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("totalCount", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("totalCount", "totalCount", "getTotalCount", "setTotalCount");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("startIndex", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("startIndex", "startIndex", "getStartIndex", "setStartIndex");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("sortBy", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("sortBy", "sortBy", "getSortBy", "setSortBy");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("pageSize", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("pageSize", "pageSize", "getPageSize", "setPageSize");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.paging_info", fields, PagingInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType popAmiInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("region", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("region", "region", "getRegion", "setRegion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("id", "id", "getId", "setId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("type", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.pop_ami_info", fields, PopAmiInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType popInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("ami_infos", new MapType(new StringType(), new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.popAmiInfo;
         }
      }));
      details = new StructType.FieldNameDetails("ami_infos", "amiInfos", "getAmiInfos", "setAmiInfos");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("created_at", new OptionalType(new DateTimeType()));
      details = new StructType.FieldNameDetails("created_at", "createdAt", "getCreatedAt", "setCreatedAt");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("id", "id", "getId", "setId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("service_infos", new OptionalType(new MapType(new StringType(), new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.popServiceInfo;
         }
      })));
      details = new StructType.FieldNameDetails("service_infos", "serviceInfos", "getServiceInfos", "setServiceInfos");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.pop_info", fields, PopInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType popServiceInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("cln", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("cln", "cln", "getCln", "setCln");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("version", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("version", "version", "getVersion", "setVersion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("build", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("build", "build", "getBuild", "setBuild");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("service", new StringType());
      details = new StructType.FieldNameDetails("service", "service", "getService", "setService");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.pop_service_info", fields, PopServiceInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType requestsInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("total", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("total", "total", "getTotal", "setTotal");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("queries", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("queries", "queries", "getQueries", "setQueries");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.requests", fields, Requests.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType reservationInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("duration", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("duration", "duration", "getDuration", "setDuration");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("rid", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("rid", "rid", "getRid", "setRid");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("create_time", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("create_time", "createTime", "getCreateTime", "setCreateTime");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("start_time", new OptionalType(new DateTimeType()));
      details = new StructType.FieldNameDetails("start_time", "startTime", "getStartTime", "setStartTime");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("metadata", new OptionalType(new MapType(new StringType(), new StringType())));
      details = new StructType.FieldNameDetails("metadata", "metadata", "getMetadata", "setMetadata");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.reservation", fields, Reservation.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType reservationInMwInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("rid", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("rid", "rid", "getRid", "setRid");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("week_of", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("week_of", "weekOf", "getWeekOf", "setWeekOf");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("create_time", new OptionalType(new DateTimeType()));
      details = new StructType.FieldNameDetails("create_time", "createTime", "getCreateTime", "setCreateTime");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("metadata", new OptionalType(new MapType(new StringType(), new StringType())));
      details = new StructType.FieldNameDetails("metadata", "metadata", "getMetadata", "setMetadata");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.reservation_in_mw", fields, ReservationInMw.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType reservationScheduleInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("day_of_week", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("day_of_week", "dayOfWeek", "getDayOfWeek", "setDayOfWeek");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("hour_of_day", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("hour_of_day", "hourOfDay", "getHourOfDay", "setHourOfDay");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("duration_min", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("duration_min", "durationMin", "getDurationMin", "setDurationMin");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("version", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("version", "version", "getVersion", "setVersion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("reservations", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.reservation;
         }
      })));
      details = new StructType.FieldNameDetails("reservations", "reservations", "getReservations", "setReservations");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("reservations_mw", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.reservationInMw;
         }
      })));
      details = new StructType.FieldNameDetails("reservations_mw", "reservationsMw", "getReservationsMw", "setReservationsMw");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.reservation_schedule", fields, ReservationSchedule.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType resultInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("value", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("value", "value", "getValue", "setValue");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("key", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("key", "key", "getKey", "setKey");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.result", fields, Result.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType scopeInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("objectTypeName", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("objectTypeName", "objectTypeName", "getObjectTypeName", "setObjectTypeName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("id", "id", "getId", "setId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.scope_info", fields, ScopeInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType sddcInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("updated", new DateTimeType());
      details = new StructType.FieldNameDetails("updated", "updated", "getUpdated", "setUpdated");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("user_id", new StringType());
      details = new StructType.FieldNameDetails("user_id", "userId", "getUserId", "setUserId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("updated_by_user_id", new StringType());
      details = new StructType.FieldNameDetails("updated_by_user_id", "updatedByUserId", "getUpdatedByUserId", "setUpdatedByUserId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("created", new DateTimeType());
      details = new StructType.FieldNameDetails("created", "created", "getCreated", "setCreated");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("version", new IntegerType());
      details = new StructType.FieldNameDetails("version", "version", "getVersion", "setVersion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("updated_by_user_name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("updated_by_user_name", "updatedByUserName", "getUpdatedByUserName", "setUpdatedByUserName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("user_name", new StringType());
      details = new StructType.FieldNameDetails("user_name", "userName", "getUserName", "setUserName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("id", new StringType());
      details = new StructType.FieldNameDetails("id", "id", "getId", "setId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("sddc_type", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("sddc_type", "sddcType", "getSddcType", "setSddcType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("sddc_state", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("sddc_state", "sddcState", "getSddcState", "setSddcState");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("provider", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("provider", "provider", "getProvider", "setProvider");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("expiration_date", new OptionalType(new DateTimeType()));
      details = new StructType.FieldNameDetails("expiration_date", "expirationDate", "getExpirationDate", "setExpirationDate");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("org_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("org_id", "orgId", "getOrgId", "setOrgId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("resource_config", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.awsSddcResourceConfig;
         }
      }));
      details = new StructType.FieldNameDetails("resource_config", "resourceConfig", "getResourceConfig", "setResourceConfig");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.sddc", fields, Sddc.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType sddcAllocatePublicIpSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("count", new IntegerType());
      details = new StructType.FieldNameDetails("count", "count", "getCount", "setCount");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("private_ips", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("private_ips", "privateIps", "getPrivateIps", "setPrivateIps");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("names", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("names", "names", "getNames", "setNames");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.sddc_allocate_public_ip_spec", fields, SddcAllocatePublicIpSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType sddcConfigInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("name", new StringType());
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("account_link_sddc_config", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.accountLinkSddcConfig;
         }
      })));
      details = new StructType.FieldNameDetails("account_link_sddc_config", "accountLinkSddcConfig", "getAccountLinkSddcConfig", "setAccountLinkSddcConfig");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vxlan_subnet", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("vxlan_subnet", "vxlanSubnet", "getVxlanSubnet", "setVxlanSubnet");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vpc_cidr", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("vpc_cidr", "vpcCidr", "getVpcCidr", "setVpcCidr");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("provider", new StringType());
      details = new StructType.FieldNameDetails("provider", "provider", "getProvider", "setProvider");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("sso_domain", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("sso_domain", "ssoDomain", "getSsoDomain", "setSsoDomain");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("num_hosts", new IntegerType());
      details = new StructType.FieldNameDetails("num_hosts", "numHosts", "getNumHosts", "setNumHosts");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("deployment_type", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("deployment_type", "deploymentType", "getDeploymentType", "setDeploymentType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.sddc_config", fields, SddcConfig.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType sddcLinkConfigInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("customer_subnet_ids", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("customer_subnet_ids", "customerSubnetIds", "getCustomerSubnetIds", "setCustomerSubnetIds");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("connected_account_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("connected_account_id", "connectedAccountId", "getConnectedAccountId", "setConnectedAccountId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.sddc_link_config", fields, SddcLinkConfig.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType sddcManifestInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("vmc_version", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("vmc_version", "vmcVersion", "getVmcVersion", "setVmcVersion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("glcm_bundle", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.glcmBundle;
         }
      }));
      details = new StructType.FieldNameDetails("glcm_bundle", "glcmBundle", "getGlcmBundle", "setGlcmBundle");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("pop_info", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.popInfo;
         }
      }));
      details = new StructType.FieldNameDetails("pop_info", "popInfo", "getPopInfo", "setPopInfo");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vmc_internal_version", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("vmc_internal_version", "vmcInternalVersion", "getVmcInternalVersion", "setVmcInternalVersion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("esx_ami", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.amiInfo;
         }
      }));
      details = new StructType.FieldNameDetails("esx_ami", "esxAmi", "getEsxAmi", "setEsxAmi");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("metadata", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.metadata;
         }
      }));
      details = new StructType.FieldNameDetails("metadata", "metadata", "getMetadata", "setMetadata");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.sddc_manifest", fields, SddcManifest.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType sddcNetworkInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("subnets", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.sddcNetworkAddressGroups;
         }
      }));
      details = new StructType.FieldNameDetails("subnets", "subnets", "getSubnets", "setSubnets");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("cgwName", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("cgwName", "cgwName", "getCgwName", "setCgwName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("name", new StringType());
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("l2Extension", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.l2Extension;
         }
      }));
      details = new StructType.FieldNameDetails("l2Extension", "l2Extension", "getL2Extension", "setL2Extension");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("cgwId", new StringType());
      details = new StructType.FieldNameDetails("cgwId", "cgwId", "getCgwId", "setCgwId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("dhcpConfigs", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.sddcNetworkDhcpConfig;
         }
      }));
      details = new StructType.FieldNameDetails("dhcpConfigs", "dhcpConfigs", "getDhcpConfigs", "setDhcpConfigs");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("id", "id", "getId", "setId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.sddc_network", fields, SddcNetwork.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType sddcNetworkAddressGroupInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("prefixLength", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("prefixLength", "prefixLength", "getPrefixLength", "setPrefixLength");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("primaryAddress", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("primaryAddress", "primaryAddress", "getPrimaryAddress", "setPrimaryAddress");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.sddc_network_address_group", fields, SddcNetworkAddressGroup.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType sddcNetworkAddressGroupsInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("addressGroups", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.sddcNetworkAddressGroup;
         }
      })));
      details = new StructType.FieldNameDetails("addressGroups", "addressGroups", "getAddressGroups", "setAddressGroups");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.sddc_network_address_groups", fields, SddcNetworkAddressGroups.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType sddcNetworkDhcpConfigInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("ipPools", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.sddcNetworkDhcpIpPool;
         }
      })));
      details = new StructType.FieldNameDetails("ipPools", "ipPools", "getIpPools", "setIpPools");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.sddc_network_dhcp_config", fields, SddcNetworkDhcpConfig.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType sddcNetworkDhcpIpPoolInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("ipRange", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("ipRange", "ipRange", "getIpRange", "setIpRange");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("domainName", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("domainName", "domainName", "getDomainName", "setDomainName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.sddc_network_dhcp_ip_pool", fields, SddcNetworkDhcpIpPool.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType sddcPublicIpInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("public_ip", new StringType());
      details = new StructType.FieldNameDetails("public_ip", "publicIp", "getPublicIp", "setPublicIp");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("allocation_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("allocation_id", "allocationId", "getAllocationId", "setAllocationId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("dnat_rule_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("dnat_rule_id", "dnatRuleId", "getDnatRuleId", "setDnatRuleId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("associated_private_ip", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("associated_private_ip", "associatedPrivateIp", "getAssociatedPrivateIp", "setAssociatedPrivateIp");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("snat_rule_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("snat_rule_id", "snatRuleId", "getSnatRuleId", "setSnatRuleId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.sddc_public_ip", fields, SddcPublicIp.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType sddcResourceConfigInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("mgw_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("mgw_id", "mgwId", "getMgwId", "setMgwId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("nsx_mgr_url", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("nsx_mgr_url", "nsxMgrUrl", "getNsxMgrUrl", "setNsxMgrUrl");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("psc_management_ip", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("psc_management_ip", "pscManagementIp", "getPscManagementIp", "setPscManagementIp");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("psc_url", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("psc_url", "pscUrl", "getPscUrl", "setPscUrl");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("cgws", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("cgws", "cgws", "getCgws", "setCgws");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("availability_zones", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("availability_zones", "availabilityZones", "getAvailabilityZones", "setAvailabilityZones");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("management_ds", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("management_ds", "managementDs", "getManagementDs", "setManagementDs");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("custom_properties", new OptionalType(new MapType(new StringType(), new StringType())));
      details = new StructType.FieldNameDetails("custom_properties", "customProperties", "getCustomProperties", "setCustomProperties");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("cloud_password", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("cloud_password", "cloudPassword", "getCloudPassword", "setCloudPassword");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("provider", new StringType());
      details = new StructType.FieldNameDetails("provider", "provider", "getProvider", "setProvider");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("clusters", new OptionalType(new ListType(new DynamicStructType(Arrays.asList(new HasFieldsOfValidator(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.cluster;
         }
      }))))));
      details = new StructType.FieldNameDetails("clusters", "clusters", "getClusters", "setClusters");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vc_management_ip", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("vc_management_ip", "vcManagementIp", "getVcManagementIp", "setVcManagementIp");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("sddc_networks", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("sddc_networks", "sddcNetworks", "getSddcNetworks", "setSddcNetworks");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("cloud_username", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("cloud_username", "cloudUsername", "getCloudUsername", "setCloudUsername");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("esx_hosts", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.awsEsxHost;
         }
      })));
      details = new StructType.FieldNameDetails("esx_hosts", "esxHosts", "getEsxHosts", "setEsxHosts");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("nsx_mgr_management_ip", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("nsx_mgr_management_ip", "nsxMgrManagementIp", "getNsxMgrManagementIp", "setNsxMgrManagementIp");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vc_instance_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("vc_instance_id", "vcInstanceId", "getVcInstanceId", "setVcInstanceId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("esx_cluster_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("esx_cluster_id", "esxClusterId", "getEsxClusterId", "setEsxClusterId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vc_public_ip", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("vc_public_ip", "vcPublicIp", "getVcPublicIp", "setVcPublicIp");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vc_url", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("vc_url", "vcUrl", "getVcUrl", "setVcUrl");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("sddc_manifest", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.sddcManifest;
         }
      }));
      details = new StructType.FieldNameDetails("sddc_manifest", "sddcManifest", "getSddcManifest", "setSddcManifest");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vxlan_subnet", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("vxlan_subnet", "vxlanSubnet", "getVxlanSubnet", "setVxlanSubnet");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("cloud_user_group", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("cloud_user_group", "cloudUserGroup", "getCloudUserGroup", "setCloudUserGroup");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("management_rp", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("management_rp", "managementRp", "getManagementRp", "setManagementRp");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("witness_availability_zone", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("witness_availability_zone", "witnessAvailabilityZone", "getWitnessAvailabilityZone", "setWitnessAvailabilityZone");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("sso_domain", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("sso_domain", "ssoDomain", "getSsoDomain", "setSsoDomain");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("deployment_type", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("deployment_type", "deploymentType", "getDeploymentType", "setDeploymentType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("dns_with_management_vm_private_ip", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("dns_with_management_vm_private_ip", "dnsWithManagementVmPrivateIp", "getDnsWithManagementVmPrivateIp", "setDnsWithManagementVmPrivateIp");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.sddc_resource_config", fields, SddcResourceConfig.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType secondaryAddressesInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("type", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("ipAddress", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("ipAddress", "ipAddress", "getIpAddress", "setIpAddress");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.secondary_addresses", fields, SecondaryAddresses.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType serviceErrorInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("original_service", new StringType());
      details = new StructType.FieldNameDetails("original_service", "originalService", "getOriginalService", "setOriginalService");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("params", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("params", "params", "getParams", "setParams");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("default_message", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("default_message", "defaultMessage", "getDefaultMessage", "setDefaultMessage");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("original_service_error_code", new StringType());
      details = new StructType.FieldNameDetails("original_service_error_code", "originalServiceErrorCode", "getOriginalServiceErrorCode", "setOriginalServiceErrorCode");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("error_code", new StringType());
      details = new StructType.FieldNameDetails("error_code", "errorCode", "getErrorCode", "setErrorCode");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("localized_message", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("localized_message", "localizedMessage", "getLocalizedMessage", "setLocalizedMessage");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.service_error", fields, ServiceError.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType sitesInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("sites", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.nsxsite;
         }
      })));
      details = new StructType.FieldNameDetails("sites", "sites", "getSites", "setSites");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.sites", fields, Sites.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType sslvpnDashboardStatsInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("activeClients", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("activeClients", "activeClients", "getActiveClients", "setActiveClients");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("sslvpnBytesIn", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("sslvpnBytesIn", "sslvpnBytesIn", "getSslvpnBytesIn", "setSslvpnBytesIn");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("authFailures", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("authFailures", "authFailures", "getAuthFailures", "setAuthFailures");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("sessionsCreated", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("sessionsCreated", "sessionsCreated", "getSessionsCreated", "setSessionsCreated");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("sslvpnBytesOut", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.dashboardStat;
         }
      })));
      details = new StructType.FieldNameDetails("sslvpnBytesOut", "sslvpnBytesOut", "getSslvpnBytesOut", "setSslvpnBytesOut");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.sslvpn_dashboard_stats", fields, SslvpnDashboardStats.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType subInterfaceInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("index", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("index", "index", "getIndex", "setIndex");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("tunnelId", new IntegerType());
      details = new StructType.FieldNameDetails("tunnelId", "tunnelId", "getTunnelId", "setTunnelId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("addressGroups", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.edgeVnicAddressGroups;
         }
      }));
      details = new StructType.FieldNameDetails("addressGroups", "addressGroups", "getAddressGroups", "setAddressGroups");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vlanId", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("vlanId", "vlanId", "getVlanId", "setVlanId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("label", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("label", "label", "getLabel", "setLabel");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("logicalSwitchName", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("logicalSwitchName", "logicalSwitchName", "getLogicalSwitchName", "setLogicalSwitchName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("isConnected", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("isConnected", "isConnected", "getIsConnected", "setIsConnected");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("mtu", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("mtu", "mtu", "getMtu", "setMtu");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("logicalSwitchId", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("logicalSwitchId", "logicalSwitchId", "getLogicalSwitchId", "setLogicalSwitchId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("enableSendRedirects", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("enableSendRedirects", "enableSendRedirects", "getEnableSendRedirects", "setEnableSendRedirects");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.sub_interface", fields, SubInterface.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType subInterfacesInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("subInterfaces", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.subInterface;
         }
      })));
      details = new StructType.FieldNameDetails("subInterfaces", "subInterfaces", "getSubInterfaces", "setSubInterfaces");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.sub_interfaces", fields, SubInterfaces.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType subnetsInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("subnets", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("subnets", "subnets", "getSubnets", "setSubnets");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.subnets", fields, Subnets.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType subscriptionDetailsInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("status", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("status", "status", "getStatus", "setStatus");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("anniversary_billing_date", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("anniversary_billing_date", "anniversaryBillingDate", "getAnniversaryBillingDate", "setAnniversaryBillingDate");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("end_date", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("end_date", "endDate", "getEndDate", "setEndDate");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("auto_renewed_allowed", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("auto_renewed_allowed", "autoRenewedAllowed", "getAutoRenewedAllowed", "setAutoRenewedAllowed");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("description", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("description", "description", "getDescription", "setDescription");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("commitment_term", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("commitment_term", "commitmentTerm", "getCommitmentTerm", "setCommitmentTerm");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("csp_subscription_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("csp_subscription_id", "cspSubscriptionId", "getCspSubscriptionId", "setCspSubscriptionId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("billing_subscription_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("billing_subscription_id", "billingSubscriptionId", "getBillingSubscriptionId", "setBillingSubscriptionId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("commitment_term_uom", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("commitment_term_uom", "commitmentTermUom", "getCommitmentTermUom", "setCommitmentTermUom");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("offer_version", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("offer_version", "offerVersion", "getOfferVersion", "setOfferVersion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("region", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("region", "region", "getRegion", "setRegion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("offer_name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("offer_name", "offerName", "getOfferName", "setOfferName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("offer_type", new OptionalType(new EnumType("com.vmware.vmc.model.offer_type", OfferType.class)));
      details = new StructType.FieldNameDetails("offer_type", "offerType", "getOfferType", "setOfferType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("start_date", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("start_date", "startDate", "getStartDate", "setStartDate");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("quantity", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("quantity", "quantity", "getQuantity", "setQuantity");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.subscription_details", fields, SubscriptionDetails.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType subscriptionRequestInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("offer_version", new StringType());
      details = new StructType.FieldNameDetails("offer_version", "offerVersion", "getOfferVersion", "setOfferVersion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("product_type", new StringType());
      details = new StructType.FieldNameDetails("product_type", "productType", "getProductType", "setProductType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("region", new StringType());
      details = new StructType.FieldNameDetails("region", "region", "getRegion", "setRegion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("commitment_term", new StringType());
      details = new StructType.FieldNameDetails("commitment_term", "commitmentTerm", "getCommitmentTerm", "setCommitmentTerm");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("offer_name", new StringType());
      details = new StructType.FieldNameDetails("offer_name", "offerName", "getOfferName", "setOfferName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("quantity", new IntegerType());
      details = new StructType.FieldNameDetails("quantity", "quantity", "getQuantity", "setQuantity");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.subscription_request", fields, SubscriptionRequest.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType taskInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("updated", new DateTimeType());
      details = new StructType.FieldNameDetails("updated", "updated", "getUpdated", "setUpdated");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("user_id", new StringType());
      details = new StructType.FieldNameDetails("user_id", "userId", "getUserId", "setUserId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("updated_by_user_id", new StringType());
      details = new StructType.FieldNameDetails("updated_by_user_id", "updatedByUserId", "getUpdatedByUserId", "setUpdatedByUserId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("created", new DateTimeType());
      details = new StructType.FieldNameDetails("created", "created", "getCreated", "setCreated");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("version", new IntegerType());
      details = new StructType.FieldNameDetails("version", "version", "getVersion", "setVersion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("updated_by_user_name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("updated_by_user_name", "updatedByUserName", "getUpdatedByUserName", "setUpdatedByUserName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("user_name", new StringType());
      details = new StructType.FieldNameDetails("user_name", "userName", "getUserName", "setUserName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("id", new StringType());
      details = new StructType.FieldNameDetails("id", "id", "getId", "setId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("status", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("status", "status", "getStatus", "setStatus");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("recorded_features", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.taskRecordedFeatures;
         }
      }));
      details = new StructType.FieldNameDetails("recorded_features", "recordedFeatures", "getRecordedFeatures", "setRecordedFeatures");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("resource_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("resource_id", "resourceId", "getResourceId", "setResourceId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("start_time", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("start_time", "startTime", "getStartTime", "setStartTime");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("service_errors", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.serviceError;
         }
      })));
      details = new StructType.FieldNameDetails("service_errors", "serviceErrors", "getServiceErrors", "setServiceErrors");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("retries", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("retries", "retries", "getRetries", "setRetries");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("task_type", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("task_type", "taskType", "getTaskType", "setTaskType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("task_progress_phases", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.taskProgressPhase;
         }
      })));
      details = new StructType.FieldNameDetails("task_progress_phases", "taskProgressPhases", "getTaskProgressPhases", "setTaskProgressPhases");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("error_message", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("error_message", "errorMessage", "getErrorMessage", "setErrorMessage");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("org_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("org_id", "orgId", "getOrgId", "setOrgId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("progress_percent", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("progress_percent", "progressPercent", "getProgressPercent", "setProgressPercent");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("estimated_remaining_minutes", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("estimated_remaining_minutes", "estimatedRemainingMinutes", "getEstimatedRemainingMinutes", "setEstimatedRemainingMinutes");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("params", new OptionalType(new DynamicStructType()));
      details = new StructType.FieldNameDetails("params", "params", "getParams", "setParams");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("end_time", new OptionalType(new DateTimeType()));
      details = new StructType.FieldNameDetails("end_time", "endTime", "getEndTime", "setEndTime");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("phase_in_progress", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("phase_in_progress", "phaseInProgress", "getPhaseInProgress", "setPhaseInProgress");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("task_version", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("task_version", "taskVersion", "getTaskVersion", "setTaskVersion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("resource_type", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("resource_type", "resourceType", "getResourceType", "setResourceType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("sub_status", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("sub_status", "subStatus", "getSubStatus", "setSubStatus");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.task", fields, Task.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType taskProgressPhaseInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("id", new StringType());
      details = new StructType.FieldNameDetails("id", "id", "getId", "setId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("name", new StringType());
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("progress_percent", new IntegerType());
      details = new StructType.FieldNameDetails("progress_percent", "progressPercent", "getProgressPercent", "setProgressPercent");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.task_progress_phase", fields, TaskProgressPhase.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType taskRecordedFeaturesInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("values", new OptionalType(new MapType(new StringType(), new BooleanType())));
      details = new StructType.FieldNameDetails("values", "values", "getValues", "setValues");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.task_recorded_features", fields, TaskRecordedFeatures.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType termOfferInstanceInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("product_type", new StringType());
      details = new StructType.FieldNameDetails("product_type", "productType", "getProductType", "setProductType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("name", new StringType());
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("region", new StringType());
      details = new StructType.FieldNameDetails("region", "region", "getRegion", "setRegion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("commitment_term", new IntegerType());
      details = new StructType.FieldNameDetails("commitment_term", "commitmentTerm", "getCommitmentTerm", "setCommitmentTerm");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("unit_price", new StringType());
      details = new StructType.FieldNameDetails("unit_price", "unitPrice", "getUnitPrice", "setUnitPrice");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("currency", new StringType());
      details = new StructType.FieldNameDetails("currency", "currency", "getCurrency", "setCurrency");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("version", new StringType());
      details = new StructType.FieldNameDetails("version", "version", "getVersion", "setVersion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("description", new StringType());
      details = new StructType.FieldNameDetails("description", "description", "getDescription", "setDescription");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.term_offer_instance", fields, TermOfferInstance.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType trafficShapingPolicyInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("burstSize", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("burstSize", "burstSize", "getBurstSize", "setBurstSize");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("averageBandwidth", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("averageBandwidth", "averageBandwidth", "getAverageBandwidth", "setAverageBandwidth");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("peakBandwidth", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("peakBandwidth", "peakBandwidth", "getPeakBandwidth", "setPeakBandwidth");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("enabled", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("enabled", "enabled", "getEnabled", "setEnabled");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("inherited", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("inherited", "inherited", "getInherited", "setInherited");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.traffic_shaping_policy", fields, TrafficShapingPolicy.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType vnicInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("subInterfaces", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.subInterfaces;
         }
      }));
      details = new StructType.FieldNameDetails("subInterfaces", "subInterfaces", "getSubInterfaces", "setSubInterfaces");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("addressGroups", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.edgeVnicAddressGroups;
         }
      }));
      details = new StructType.FieldNameDetails("addressGroups", "addressGroups", "getAddressGroups", "setAddressGroups");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("isConnected", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("isConnected", "isConnected", "getIsConnected", "setIsConnected");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("enableSendRedirects", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("enableSendRedirects", "enableSendRedirects", "getEnableSendRedirects", "setEnableSendRedirects");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("inShapingPolicy", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.trafficShapingPolicy;
         }
      }));
      details = new StructType.FieldNameDetails("inShapingPolicy", "inShapingPolicy", "getInShapingPolicy", "setInShapingPolicy");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("label", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("label", "label", "getLabel", "setLabel");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("enableProxyArp", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("enableProxyArp", "enableProxyArp", "getEnableProxyArp", "setEnableProxyArp");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("index", new IntegerType());
      details = new StructType.FieldNameDetails("index", "index", "getIndex", "setIndex");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("mtu", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("mtu", "mtu", "getMtu", "setMtu");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("fenceParameters", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.keyValueAttributes;
         }
      })));
      details = new StructType.FieldNameDetails("fenceParameters", "fenceParameters", "getFenceParameters", "setFenceParameters");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("macAddresses", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.macAddress;
         }
      })));
      details = new StructType.FieldNameDetails("macAddresses", "macAddresses", "getMacAddresses", "setMacAddresses");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("outShapingPolicy", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.trafficShapingPolicy;
         }
      }));
      details = new StructType.FieldNameDetails("outShapingPolicy", "outShapingPolicy", "getOutShapingPolicy", "setOutShapingPolicy");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("portgroupName", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("portgroupName", "portgroupName", "getPortgroupName", "setPortgroupName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("enableBridgeMode", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("enableBridgeMode", "enableBridgeMode", "getEnableBridgeMode", "setEnableBridgeMode");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("type", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("portgroupId", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("portgroupId", "portgroupId", "getPortgroupId", "setPortgroupId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.vnic", fields, Vnic.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType vnicsInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("vnics", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.vnic;
         }
      })));
      details = new StructType.FieldNameDetails("vnics", "vnics", "getVnics", "setVnics");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.vnics", fields, Vnics.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType vpcInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("vpc_cidr", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("vpc_cidr", "vpcCidr", "getVpcCidr", "setVpcCidr");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vm_security_group_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("vm_security_group_id", "vmSecurityGroupId", "getVmSecurityGroupId", "setVmSecurityGroupId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("route_table_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("route_table_id", "routeTableId", "getRouteTableId", "setRouteTableId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("edge_subnet_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("edge_subnet_id", "edgeSubnetId", "getEdgeSubnetId", "setEdgeSubnetId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("id", "id", "getId", "setId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("api_association_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("api_association_id", "apiAssociationId", "getApiAssociationId", "setApiAssociationId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("private_subnet_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("private_subnet_id", "privateSubnetId", "getPrivateSubnetId", "setPrivateSubnetId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("api_subnet_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("api_subnet_id", "apiSubnetId", "getApiSubnetId", "setApiSubnetId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("esx_security_group_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("esx_security_group_id", "esxSecurityGroupId", "getEsxSecurityGroupId", "setEsxSecurityGroupId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("subnet_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("subnet_id", "subnetId", "getSubnetId", "setSubnetId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("internet_gateway_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("internet_gateway_id", "internetGatewayId", "getInternetGatewayId", "setInternetGatewayId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("security_group_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("security_group_id", "securityGroupId", "getSecurityGroupId", "setSecurityGroupId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("association_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("association_id", "associationId", "getAssociationId", "setAssociationId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vgw_route_table_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("vgw_route_table_id", "vgwRouteTableId", "getVgwRouteTableId", "setVgwRouteTableId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("edge_association_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("edge_association_id", "edgeAssociationId", "getEdgeAssociationId", "setEdgeAssociationId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vif_ids", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("vif_ids", "vifIds", "getVifIds", "setVifIds");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("peering_connection_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("peering_connection_id", "peeringConnectionId", "getPeeringConnectionId", "setPeeringConnectionId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vmc.model.vpc_info", fields, VpcInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }
}
