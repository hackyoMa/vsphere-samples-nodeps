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

public final class SubInterface implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private Long index;
   private long tunnelId;
   private String name;
   private EdgeVnicAddressGroups addressGroups;
   private Long vlanId;
   private String label;
   private String logicalSwitchName;
   private Boolean isConnected;
   private Long mtu;
   private String logicalSwitchId;
   private Boolean enableSendRedirects;
   protected final StructValue __dynamicStructureFields;

   public SubInterface() {
      this(createEmptyStructValue());
   }

   protected SubInterface(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public Long getIndex() {
      return this.index;
   }

   public void setIndex(Long index) {
      this.index = index;
   }

   public long getTunnelId() {
      return this.tunnelId;
   }

   public void setTunnelId(long tunnelId) {
      this.tunnelId = tunnelId;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String name) {
      this.name = name;
   }

   public EdgeVnicAddressGroups getAddressGroups() {
      return this.addressGroups;
   }

   public void setAddressGroups(EdgeVnicAddressGroups addressGroups) {
      this.addressGroups = addressGroups;
   }

   public Long getVlanId() {
      return this.vlanId;
   }

   public void setVlanId(Long vlanId) {
      this.vlanId = vlanId;
   }

   public String getLabel() {
      return this.label;
   }

   public void setLabel(String label) {
      this.label = label;
   }

   public String getLogicalSwitchName() {
      return this.logicalSwitchName;
   }

   public void setLogicalSwitchName(String logicalSwitchName) {
      this.logicalSwitchName = logicalSwitchName;
   }

   public Boolean getIsConnected() {
      return this.isConnected;
   }

   public void setIsConnected(Boolean isConnected) {
      this.isConnected = isConnected;
   }

   public Long getMtu() {
      return this.mtu;
   }

   public void setMtu(Long mtu) {
      this.mtu = mtu;
   }

   public String getLogicalSwitchId() {
      return this.logicalSwitchId;
   }

   public void setLogicalSwitchId(String logicalSwitchId) {
      this.logicalSwitchId = logicalSwitchId;
   }

   public Boolean getEnableSendRedirects() {
      return this.enableSendRedirects;
   }

   public void setEnableSendRedirects(Boolean enableSendRedirects) {
      this.enableSendRedirects = enableSendRedirects;
   }

   public StructType _getType() {
      return StructDefinitions.subInterface;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("index", BindingsUtil.toDataValue(this.index, this._getType().getField("index")));
      structValue.setField("tunnelId", BindingsUtil.toDataValue(this.tunnelId, this._getType().getField("tunnelId")));
      structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
      structValue.setField("addressGroups", BindingsUtil.toDataValue(this.addressGroups, this._getType().getField("addressGroups")));
      structValue.setField("vlanId", BindingsUtil.toDataValue(this.vlanId, this._getType().getField("vlanId")));
      structValue.setField("label", BindingsUtil.toDataValue(this.label, this._getType().getField("label")));
      structValue.setField("logicalSwitchName", BindingsUtil.toDataValue(this.logicalSwitchName, this._getType().getField("logicalSwitchName")));
      structValue.setField("isConnected", BindingsUtil.toDataValue(this.isConnected, this._getType().getField("isConnected")));
      structValue.setField("mtu", BindingsUtil.toDataValue(this.mtu, this._getType().getField("mtu")));
      structValue.setField("logicalSwitchId", BindingsUtil.toDataValue(this.logicalSwitchId, this._getType().getField("logicalSwitchId")));
      structValue.setField("enableSendRedirects", BindingsUtil.toDataValue(this.enableSendRedirects, this._getType().getField("enableSendRedirects")));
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
      return StructDefinitions.subInterface;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static SubInterface _newInstance(StructValue structValue) {
      return new SubInterface(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.subInterface.getName());
   }

   public static final class Builder {
      private Long index;
      private long tunnelId;
      private String name;
      private EdgeVnicAddressGroups addressGroups;
      private Long vlanId;
      private String label;
      private String logicalSwitchName;
      private Boolean isConnected;
      private Long mtu;
      private String logicalSwitchId;
      private Boolean enableSendRedirects;

      public Builder(long tunnelId) {
         this.tunnelId = tunnelId;
      }

      public SubInterface.Builder setIndex(Long index) {
         this.index = index;
         return this;
      }

      public SubInterface.Builder setName(String name) {
         this.name = name;
         return this;
      }

      public SubInterface.Builder setAddressGroups(EdgeVnicAddressGroups addressGroups) {
         this.addressGroups = addressGroups;
         return this;
      }

      public SubInterface.Builder setVlanId(Long vlanId) {
         this.vlanId = vlanId;
         return this;
      }

      public SubInterface.Builder setLabel(String label) {
         this.label = label;
         return this;
      }

      public SubInterface.Builder setLogicalSwitchName(String logicalSwitchName) {
         this.logicalSwitchName = logicalSwitchName;
         return this;
      }

      public SubInterface.Builder setIsConnected(Boolean isConnected) {
         this.isConnected = isConnected;
         return this;
      }

      public SubInterface.Builder setMtu(Long mtu) {
         this.mtu = mtu;
         return this;
      }

      public SubInterface.Builder setLogicalSwitchId(String logicalSwitchId) {
         this.logicalSwitchId = logicalSwitchId;
         return this;
      }

      public SubInterface.Builder setEnableSendRedirects(Boolean enableSendRedirects) {
         this.enableSendRedirects = enableSendRedirects;
         return this;
      }

      public SubInterface build() {
         SubInterface result = new SubInterface();
         result.setIndex(this.index);
         result.setTunnelId(this.tunnelId);
         result.setName(this.name);
         result.setAddressGroups(this.addressGroups);
         result.setVlanId(this.vlanId);
         result.setLabel(this.label);
         result.setLogicalSwitchName(this.logicalSwitchName);
         result.setIsConnected(this.isConnected);
         result.setMtu(this.mtu);
         result.setLogicalSwitchId(this.logicalSwitchId);
         result.setEnableSendRedirects(this.enableSendRedirects);
         return result;
      }
   }
}
