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

public final class AwsAgent implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   public static final String _TYPE_IDENTIFIER = "AWS";
   private String instanceId;
   private AwsKeyPair keyPair;
   private List<String> addresses;
   private Boolean healthy;
   private Map<String, String> customProperties;
   private Long lastHealthStatusChange;
   private String internalIp;
   private String reservedIp;
   private String networkNetmask;
   private String networkGateway;
   private String provider;
   private String agentUrl;
   private String networkCidr;
   private String id;
   protected final StructValue __dynamicStructureFields;

   public AwsAgent() {
      this(createEmptyStructValue());
   }

   protected AwsAgent(StructValue __dynamicStructureFields) {
      this.provider = "AWS";
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getInstanceId() {
      return this.instanceId;
   }

   public void setInstanceId(String instanceId) {
      this.instanceId = instanceId;
   }

   public AwsKeyPair getKeyPair() {
      return this.keyPair;
   }

   public void setKeyPair(AwsKeyPair keyPair) {
      this.keyPair = keyPair;
   }

   public List<String> getAddresses() {
      return this.addresses;
   }

   public void setAddresses(List<String> addresses) {
      this.addresses = addresses;
   }

   public Boolean getHealthy() {
      return this.healthy;
   }

   public void setHealthy(Boolean healthy) {
      this.healthy = healthy;
   }

   public Map<String, String> getCustomProperties() {
      return this.customProperties;
   }

   public void setCustomProperties(Map<String, String> customProperties) {
      this.customProperties = customProperties;
   }

   public Long getLastHealthStatusChange() {
      return this.lastHealthStatusChange;
   }

   public void setLastHealthStatusChange(Long lastHealthStatusChange) {
      this.lastHealthStatusChange = lastHealthStatusChange;
   }

   public String getInternalIp() {
      return this.internalIp;
   }

   public void setInternalIp(String internalIp) {
      this.internalIp = internalIp;
   }

   public String getReservedIp() {
      return this.reservedIp;
   }

   public void setReservedIp(String reservedIp) {
      this.reservedIp = reservedIp;
   }

   public String getNetworkNetmask() {
      return this.networkNetmask;
   }

   public void setNetworkNetmask(String networkNetmask) {
      this.networkNetmask = networkNetmask;
   }

   public String getNetworkGateway() {
      return this.networkGateway;
   }

   public void setNetworkGateway(String networkGateway) {
      this.networkGateway = networkGateway;
   }

   public String getProvider() {
      return this.provider;
   }

   public void setProvider(String provider) {
      this.provider = provider;
   }

   public String getAgentUrl() {
      return this.agentUrl;
   }

   public void setAgentUrl(String agentUrl) {
      this.agentUrl = agentUrl;
   }

   public String getNetworkCidr() {
      return this.networkCidr;
   }

   public void setNetworkCidr(String networkCidr) {
      this.networkCidr = networkCidr;
   }

   public String getId() {
      return this.id;
   }

   public void setId(String id) {
      this.id = id;
   }

   public StructType _getType() {
      return StructDefinitions.awsAgent;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("instance_id", BindingsUtil.toDataValue(this.instanceId, this._getType().getField("instance_id")));
      structValue.setField("key_pair", BindingsUtil.toDataValue(this.keyPair, this._getType().getField("key_pair")));
      structValue.setField("addresses", BindingsUtil.toDataValue(this.addresses, this._getType().getField("addresses")));
      structValue.setField("healthy", BindingsUtil.toDataValue(this.healthy, this._getType().getField("healthy")));
      structValue.setField("custom_properties", BindingsUtil.toDataValue(this.customProperties, this._getType().getField("custom_properties")));
      structValue.setField("last_health_status_change", BindingsUtil.toDataValue(this.lastHealthStatusChange, this._getType().getField("last_health_status_change")));
      structValue.setField("internal_ip", BindingsUtil.toDataValue(this.internalIp, this._getType().getField("internal_ip")));
      structValue.setField("reserved_ip", BindingsUtil.toDataValue(this.reservedIp, this._getType().getField("reserved_ip")));
      structValue.setField("network_netmask", BindingsUtil.toDataValue(this.networkNetmask, this._getType().getField("network_netmask")));
      structValue.setField("network_gateway", BindingsUtil.toDataValue(this.networkGateway, this._getType().getField("network_gateway")));
      structValue.setField("provider", BindingsUtil.toDataValue(this.provider, this._getType().getField("provider")));
      structValue.setField("agent_url", BindingsUtil.toDataValue(this.agentUrl, this._getType().getField("agent_url")));
      structValue.setField("network_cidr", BindingsUtil.toDataValue(this.networkCidr, this._getType().getField("network_cidr")));
      structValue.setField("id", BindingsUtil.toDataValue(this.id, this._getType().getField("id")));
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
      return StructDefinitions.awsAgent;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static AwsAgent _newInstance(StructValue structValue) {
      return new AwsAgent(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.awsAgent.getName());
   }

   public static final class Builder {
      private String instanceId;
      private AwsKeyPair keyPair;
      private List<String> addresses;
      private Boolean healthy;
      private Map<String, String> customProperties;
      private Long lastHealthStatusChange;
      private String internalIp;
      private String reservedIp;
      private String networkNetmask;
      private String networkGateway;
      private String provider;
      private String agentUrl;
      private String networkCidr;
      private String id;

      public Builder(String provider) {
         this.provider = provider;
      }

      public AwsAgent.Builder setInstanceId(String instanceId) {
         this.instanceId = instanceId;
         return this;
      }

      public AwsAgent.Builder setKeyPair(AwsKeyPair keyPair) {
         this.keyPair = keyPair;
         return this;
      }

      public AwsAgent.Builder setAddresses(List<String> addresses) {
         this.addresses = addresses;
         return this;
      }

      public AwsAgent.Builder setHealthy(Boolean healthy) {
         this.healthy = healthy;
         return this;
      }

      public AwsAgent.Builder setCustomProperties(Map<String, String> customProperties) {
         this.customProperties = customProperties;
         return this;
      }

      public AwsAgent.Builder setLastHealthStatusChange(Long lastHealthStatusChange) {
         this.lastHealthStatusChange = lastHealthStatusChange;
         return this;
      }

      public AwsAgent.Builder setInternalIp(String internalIp) {
         this.internalIp = internalIp;
         return this;
      }

      public AwsAgent.Builder setReservedIp(String reservedIp) {
         this.reservedIp = reservedIp;
         return this;
      }

      public AwsAgent.Builder setNetworkNetmask(String networkNetmask) {
         this.networkNetmask = networkNetmask;
         return this;
      }

      public AwsAgent.Builder setNetworkGateway(String networkGateway) {
         this.networkGateway = networkGateway;
         return this;
      }

      public AwsAgent.Builder setAgentUrl(String agentUrl) {
         this.agentUrl = agentUrl;
         return this;
      }

      public AwsAgent.Builder setNetworkCidr(String networkCidr) {
         this.networkCidr = networkCidr;
         return this;
      }

      public AwsAgent.Builder setId(String id) {
         this.id = id;
         return this;
      }

      public AwsAgent build() {
         AwsAgent result = new AwsAgent();
         result.setInstanceId(this.instanceId);
         result.setKeyPair(this.keyPair);
         result.setAddresses(this.addresses);
         result.setHealthy(this.healthy);
         result.setCustomProperties(this.customProperties);
         result.setLastHealthStatusChange(this.lastHealthStatusChange);
         result.setInternalIp(this.internalIp);
         result.setReservedIp(this.reservedIp);
         result.setNetworkNetmask(this.networkNetmask);
         result.setNetworkGateway(this.networkGateway);
         result.setProvider(this.provider);
         result.setAgentUrl(this.agentUrl);
         result.setNetworkCidr(this.networkCidr);
         result.setId(this.id);
         return result;
      }
   }
}
