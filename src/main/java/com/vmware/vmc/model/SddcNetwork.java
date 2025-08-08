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

public final class SddcNetwork implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private SddcNetworkAddressGroups subnets;
   private String cgwName;
   private String name;
   private L2Extension l2Extension;
   private String cgwId;
   private SddcNetworkDhcpConfig dhcpConfigs;
   private String id;
   protected final StructValue __dynamicStructureFields;

   public SddcNetwork() {
      this(createEmptyStructValue());
   }

   protected SddcNetwork(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public SddcNetworkAddressGroups getSubnets() {
      return this.subnets;
   }

   public void setSubnets(SddcNetworkAddressGroups subnets) {
      this.subnets = subnets;
   }

   public String getCgwName() {
      return this.cgwName;
   }

   public void setCgwName(String cgwName) {
      this.cgwName = cgwName;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String name) {
      this.name = name;
   }

   public L2Extension getL2Extension() {
      return this.l2Extension;
   }

   public void setL2Extension(L2Extension l2Extension) {
      this.l2Extension = l2Extension;
   }

   public String getCgwId() {
      return this.cgwId;
   }

   public void setCgwId(String cgwId) {
      this.cgwId = cgwId;
   }

   public SddcNetworkDhcpConfig getDhcpConfigs() {
      return this.dhcpConfigs;
   }

   public void setDhcpConfigs(SddcNetworkDhcpConfig dhcpConfigs) {
      this.dhcpConfigs = dhcpConfigs;
   }

   public String getId() {
      return this.id;
   }

   public void setId(String id) {
      this.id = id;
   }

   public StructType _getType() {
      return StructDefinitions.sddcNetwork;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("subnets", BindingsUtil.toDataValue(this.subnets, this._getType().getField("subnets")));
      structValue.setField("cgwName", BindingsUtil.toDataValue(this.cgwName, this._getType().getField("cgwName")));
      structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
      structValue.setField("l2Extension", BindingsUtil.toDataValue(this.l2Extension, this._getType().getField("l2Extension")));
      structValue.setField("cgwId", BindingsUtil.toDataValue(this.cgwId, this._getType().getField("cgwId")));
      structValue.setField("dhcpConfigs", BindingsUtil.toDataValue(this.dhcpConfigs, this._getType().getField("dhcpConfigs")));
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
      return StructDefinitions.sddcNetwork;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static SddcNetwork _newInstance(StructValue structValue) {
      return new SddcNetwork(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.sddcNetwork.getName());
   }

   public static final class Builder {
      private SddcNetworkAddressGroups subnets;
      private String cgwName;
      private String name;
      private L2Extension l2Extension;
      private String cgwId;
      private SddcNetworkDhcpConfig dhcpConfigs;
      private String id;

      public Builder(String name, String cgwId) {
         this.name = name;
         this.cgwId = cgwId;
      }

      public SddcNetwork.Builder setSubnets(SddcNetworkAddressGroups subnets) {
         this.subnets = subnets;
         return this;
      }

      public SddcNetwork.Builder setCgwName(String cgwName) {
         this.cgwName = cgwName;
         return this;
      }

      public SddcNetwork.Builder setL2Extension(L2Extension l2Extension) {
         this.l2Extension = l2Extension;
         return this;
      }

      public SddcNetwork.Builder setDhcpConfigs(SddcNetworkDhcpConfig dhcpConfigs) {
         this.dhcpConfigs = dhcpConfigs;
         return this;
      }

      public SddcNetwork.Builder setId(String id) {
         this.id = id;
         return this;
      }

      public SddcNetwork build() {
         SddcNetwork result = new SddcNetwork();
         result.setSubnets(this.subnets);
         result.setCgwName(this.cgwName);
         result.setName(this.name);
         result.setL2Extension(this.l2Extension);
         result.setCgwId(this.cgwId);
         result.setDhcpConfigs(this.dhcpConfigs);
         result.setId(this.id);
         return result;
      }
   }
}
