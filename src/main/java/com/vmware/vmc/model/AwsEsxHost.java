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

public final class AwsEsxHost implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   public static final String _TYPE_IDENTIFIER = "AWS";
   private List<SddcPublicIp> internalPublicIpPool;
   private String name;
   private String availabilityZone;
   private String esxId;
   private String hostname;
   private String provider;
   private String macAddress;
   private Map<String, String> customProperties;
   private String esxState;
   protected final StructValue __dynamicStructureFields;

   public AwsEsxHost() {
      this(createEmptyStructValue());
   }

   protected AwsEsxHost(StructValue __dynamicStructureFields) {
      this.provider = "AWS";
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public List<SddcPublicIp> getInternalPublicIpPool() {
      return this.internalPublicIpPool;
   }

   public void setInternalPublicIpPool(List<SddcPublicIp> internalPublicIpPool) {
      this.internalPublicIpPool = internalPublicIpPool;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String name) {
      this.name = name;
   }

   public String getAvailabilityZone() {
      return this.availabilityZone;
   }

   public void setAvailabilityZone(String availabilityZone) {
      this.availabilityZone = availabilityZone;
   }

   public String getEsxId() {
      return this.esxId;
   }

   public void setEsxId(String esxId) {
      this.esxId = esxId;
   }

   public String getHostname() {
      return this.hostname;
   }

   public void setHostname(String hostname) {
      this.hostname = hostname;
   }

   public String getProvider() {
      return this.provider;
   }

   public void setProvider(String provider) {
      this.provider = provider;
   }

   public String getMacAddress() {
      return this.macAddress;
   }

   public void setMacAddress(String macAddress) {
      this.macAddress = macAddress;
   }

   public Map<String, String> getCustomProperties() {
      return this.customProperties;
   }

   public void setCustomProperties(Map<String, String> customProperties) {
      this.customProperties = customProperties;
   }

   public String getEsxState() {
      return this.esxState;
   }

   public void setEsxState(String esxState) {
      this.esxState = esxState;
   }

   public StructType _getType() {
      return StructDefinitions.awsEsxHost;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("internal_public_ip_pool", BindingsUtil.toDataValue(this.internalPublicIpPool, this._getType().getField("internal_public_ip_pool")));
      structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
      structValue.setField("availability_zone", BindingsUtil.toDataValue(this.availabilityZone, this._getType().getField("availability_zone")));
      structValue.setField("esx_id", BindingsUtil.toDataValue(this.esxId, this._getType().getField("esx_id")));
      structValue.setField("hostname", BindingsUtil.toDataValue(this.hostname, this._getType().getField("hostname")));
      structValue.setField("provider", BindingsUtil.toDataValue(this.provider, this._getType().getField("provider")));
      structValue.setField("mac_address", BindingsUtil.toDataValue(this.macAddress, this._getType().getField("mac_address")));
      structValue.setField("custom_properties", BindingsUtil.toDataValue(this.customProperties, this._getType().getField("custom_properties")));
      structValue.setField("esx_state", BindingsUtil.toDataValue(this.esxState, this._getType().getField("esx_state")));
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
      return StructDefinitions.awsEsxHost;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static AwsEsxHost _newInstance(StructValue structValue) {
      return new AwsEsxHost(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.awsEsxHost.getName());
   }

   public static final class Builder {
      private List<SddcPublicIp> internalPublicIpPool;
      private String name;
      private String availabilityZone;
      private String esxId;
      private String hostname;
      private String provider;
      private String macAddress;
      private Map<String, String> customProperties;
      private String esxState;

      public Builder(String provider) {
         this.provider = provider;
      }

      public AwsEsxHost.Builder setInternalPublicIpPool(List<SddcPublicIp> internalPublicIpPool) {
         this.internalPublicIpPool = internalPublicIpPool;
         return this;
      }

      public AwsEsxHost.Builder setName(String name) {
         this.name = name;
         return this;
      }

      public AwsEsxHost.Builder setAvailabilityZone(String availabilityZone) {
         this.availabilityZone = availabilityZone;
         return this;
      }

      public AwsEsxHost.Builder setEsxId(String esxId) {
         this.esxId = esxId;
         return this;
      }

      public AwsEsxHost.Builder setHostname(String hostname) {
         this.hostname = hostname;
         return this;
      }

      public AwsEsxHost.Builder setMacAddress(String macAddress) {
         this.macAddress = macAddress;
         return this;
      }

      public AwsEsxHost.Builder setCustomProperties(Map<String, String> customProperties) {
         this.customProperties = customProperties;
         return this;
      }

      public AwsEsxHost.Builder setEsxState(String esxState) {
         this.esxState = esxState;
         return this;
      }

      public AwsEsxHost build() {
         AwsEsxHost result = new AwsEsxHost();
         result.setInternalPublicIpPool(this.internalPublicIpPool);
         result.setName(this.name);
         result.setAvailabilityZone(this.availabilityZone);
         result.setEsxId(this.esxId);
         result.setHostname(this.hostname);
         result.setProvider(this.provider);
         result.setMacAddress(this.macAddress);
         result.setCustomProperties(this.customProperties);
         result.setEsxState(this.esxState);
         return result;
      }
   }
}
