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

public final class Vnic implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private SubInterfaces subInterfaces;
   private EdgeVnicAddressGroups addressGroups;
   private Boolean isConnected;
   private Boolean enableSendRedirects;
   private TrafficShapingPolicy inShapingPolicy;
   private String label;
   private Boolean enableProxyArp;
   private long index;
   private String name;
   private Long mtu;
   private List<KeyValueAttributes> fenceParameters;
   private List<MacAddress> macAddresses;
   private TrafficShapingPolicy outShapingPolicy;
   private String portgroupName;
   private Boolean enableBridgeMode;
   private String type;
   private String portgroupId;
   protected final StructValue __dynamicStructureFields;

   public Vnic() {
      this(createEmptyStructValue());
   }

   protected Vnic(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public SubInterfaces getSubInterfaces() {
      return this.subInterfaces;
   }

   public void setSubInterfaces(SubInterfaces subInterfaces) {
      this.subInterfaces = subInterfaces;
   }

   public EdgeVnicAddressGroups getAddressGroups() {
      return this.addressGroups;
   }

   public void setAddressGroups(EdgeVnicAddressGroups addressGroups) {
      this.addressGroups = addressGroups;
   }

   public Boolean getIsConnected() {
      return this.isConnected;
   }

   public void setIsConnected(Boolean isConnected) {
      this.isConnected = isConnected;
   }

   public Boolean getEnableSendRedirects() {
      return this.enableSendRedirects;
   }

   public void setEnableSendRedirects(Boolean enableSendRedirects) {
      this.enableSendRedirects = enableSendRedirects;
   }

   public TrafficShapingPolicy getInShapingPolicy() {
      return this.inShapingPolicy;
   }

   public void setInShapingPolicy(TrafficShapingPolicy inShapingPolicy) {
      this.inShapingPolicy = inShapingPolicy;
   }

   public String getLabel() {
      return this.label;
   }

   public void setLabel(String label) {
      this.label = label;
   }

   public Boolean getEnableProxyArp() {
      return this.enableProxyArp;
   }

   public void setEnableProxyArp(Boolean enableProxyArp) {
      this.enableProxyArp = enableProxyArp;
   }

   public long getIndex() {
      return this.index;
   }

   public void setIndex(long index) {
      this.index = index;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String name) {
      this.name = name;
   }

   public Long getMtu() {
      return this.mtu;
   }

   public void setMtu(Long mtu) {
      this.mtu = mtu;
   }

   public List<KeyValueAttributes> getFenceParameters() {
      return this.fenceParameters;
   }

   public void setFenceParameters(List<KeyValueAttributes> fenceParameters) {
      this.fenceParameters = fenceParameters;
   }

   public List<MacAddress> getMacAddresses() {
      return this.macAddresses;
   }

   public void setMacAddresses(List<MacAddress> macAddresses) {
      this.macAddresses = macAddresses;
   }

   public TrafficShapingPolicy getOutShapingPolicy() {
      return this.outShapingPolicy;
   }

   public void setOutShapingPolicy(TrafficShapingPolicy outShapingPolicy) {
      this.outShapingPolicy = outShapingPolicy;
   }

   public String getPortgroupName() {
      return this.portgroupName;
   }

   public void setPortgroupName(String portgroupName) {
      this.portgroupName = portgroupName;
   }

   public Boolean getEnableBridgeMode() {
      return this.enableBridgeMode;
   }

   public void setEnableBridgeMode(Boolean enableBridgeMode) {
      this.enableBridgeMode = enableBridgeMode;
   }

   public String getType() {
      return this.type;
   }

   public void setType(String type) {
      this.type = type;
   }

   public String getPortgroupId() {
      return this.portgroupId;
   }

   public void setPortgroupId(String portgroupId) {
      this.portgroupId = portgroupId;
   }

   public StructType _getType() {
      return StructDefinitions.vnic;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("subInterfaces", BindingsUtil.toDataValue(this.subInterfaces, this._getType().getField("subInterfaces")));
      structValue.setField("addressGroups", BindingsUtil.toDataValue(this.addressGroups, this._getType().getField("addressGroups")));
      structValue.setField("isConnected", BindingsUtil.toDataValue(this.isConnected, this._getType().getField("isConnected")));
      structValue.setField("enableSendRedirects", BindingsUtil.toDataValue(this.enableSendRedirects, this._getType().getField("enableSendRedirects")));
      structValue.setField("inShapingPolicy", BindingsUtil.toDataValue(this.inShapingPolicy, this._getType().getField("inShapingPolicy")));
      structValue.setField("label", BindingsUtil.toDataValue(this.label, this._getType().getField("label")));
      structValue.setField("enableProxyArp", BindingsUtil.toDataValue(this.enableProxyArp, this._getType().getField("enableProxyArp")));
      structValue.setField("index", BindingsUtil.toDataValue(this.index, this._getType().getField("index")));
      structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
      structValue.setField("mtu", BindingsUtil.toDataValue(this.mtu, this._getType().getField("mtu")));
      structValue.setField("fenceParameters", BindingsUtil.toDataValue(this.fenceParameters, this._getType().getField("fenceParameters")));
      structValue.setField("macAddresses", BindingsUtil.toDataValue(this.macAddresses, this._getType().getField("macAddresses")));
      structValue.setField("outShapingPolicy", BindingsUtil.toDataValue(this.outShapingPolicy, this._getType().getField("outShapingPolicy")));
      structValue.setField("portgroupName", BindingsUtil.toDataValue(this.portgroupName, this._getType().getField("portgroupName")));
      structValue.setField("enableBridgeMode", BindingsUtil.toDataValue(this.enableBridgeMode, this._getType().getField("enableBridgeMode")));
      structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
      structValue.setField("portgroupId", BindingsUtil.toDataValue(this.portgroupId, this._getType().getField("portgroupId")));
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
      return StructDefinitions.vnic;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static Vnic _newInstance(StructValue structValue) {
      return new Vnic(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.vnic.getName());
   }

   public static final class Builder {
      private SubInterfaces subInterfaces;
      private EdgeVnicAddressGroups addressGroups;
      private Boolean isConnected;
      private Boolean enableSendRedirects;
      private TrafficShapingPolicy inShapingPolicy;
      private String label;
      private Boolean enableProxyArp;
      private long index;
      private String name;
      private Long mtu;
      private List<KeyValueAttributes> fenceParameters;
      private List<MacAddress> macAddresses;
      private TrafficShapingPolicy outShapingPolicy;
      private String portgroupName;
      private Boolean enableBridgeMode;
      private String type;
      private String portgroupId;

      public Builder(long index) {
         this.index = index;
      }

      public Vnic.Builder setSubInterfaces(SubInterfaces subInterfaces) {
         this.subInterfaces = subInterfaces;
         return this;
      }

      public Vnic.Builder setAddressGroups(EdgeVnicAddressGroups addressGroups) {
         this.addressGroups = addressGroups;
         return this;
      }

      public Vnic.Builder setIsConnected(Boolean isConnected) {
         this.isConnected = isConnected;
         return this;
      }

      public Vnic.Builder setEnableSendRedirects(Boolean enableSendRedirects) {
         this.enableSendRedirects = enableSendRedirects;
         return this;
      }

      public Vnic.Builder setInShapingPolicy(TrafficShapingPolicy inShapingPolicy) {
         this.inShapingPolicy = inShapingPolicy;
         return this;
      }

      public Vnic.Builder setLabel(String label) {
         this.label = label;
         return this;
      }

      public Vnic.Builder setEnableProxyArp(Boolean enableProxyArp) {
         this.enableProxyArp = enableProxyArp;
         return this;
      }

      public Vnic.Builder setName(String name) {
         this.name = name;
         return this;
      }

      public Vnic.Builder setMtu(Long mtu) {
         this.mtu = mtu;
         return this;
      }

      public Vnic.Builder setFenceParameters(List<KeyValueAttributes> fenceParameters) {
         this.fenceParameters = fenceParameters;
         return this;
      }

      public Vnic.Builder setMacAddresses(List<MacAddress> macAddresses) {
         this.macAddresses = macAddresses;
         return this;
      }

      public Vnic.Builder setOutShapingPolicy(TrafficShapingPolicy outShapingPolicy) {
         this.outShapingPolicy = outShapingPolicy;
         return this;
      }

      public Vnic.Builder setPortgroupName(String portgroupName) {
         this.portgroupName = portgroupName;
         return this;
      }

      public Vnic.Builder setEnableBridgeMode(Boolean enableBridgeMode) {
         this.enableBridgeMode = enableBridgeMode;
         return this;
      }

      public Vnic.Builder setType(String type) {
         this.type = type;
         return this;
      }

      public Vnic.Builder setPortgroupId(String portgroupId) {
         this.portgroupId = portgroupId;
         return this;
      }

      public Vnic build() {
         Vnic result = new Vnic();
         result.setSubInterfaces(this.subInterfaces);
         result.setAddressGroups(this.addressGroups);
         result.setIsConnected(this.isConnected);
         result.setEnableSendRedirects(this.enableSendRedirects);
         result.setInShapingPolicy(this.inShapingPolicy);
         result.setLabel(this.label);
         result.setEnableProxyArp(this.enableProxyArp);
         result.setIndex(this.index);
         result.setName(this.name);
         result.setMtu(this.mtu);
         result.setFenceParameters(this.fenceParameters);
         result.setMacAddresses(this.macAddresses);
         result.setOutShapingPolicy(this.outShapingPolicy);
         result.setPortgroupName(this.portgroupName);
         result.setEnableBridgeMode(this.enableBridgeMode);
         result.setType(this.type);
         result.setPortgroupId(this.portgroupId);
         return result;
      }
   }
}
