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
import java.util.List;
import java.util.Set;
import org.apache.commons.lang.Validate;

public final class AwsSddcConnection implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private Calendar updated;
   private String userId;
   private String updatedByUserId;
   private Calendar created;
   private long version;
   private String updatedByUserName;
   private String userName;
   private String id;
   private String cidrBlockSubnet;
   private String connectedAccountId;
   private String eniGroup;
   private String subnetId;
   private String orgId;
   private String sddcId;
   private String cidrBlockVpc;
   private String subnetAvailabilityZone;
   private String vpcId;
   private List<String> customerEniInfos;
   private String defaultRouteTable;
   protected final StructValue __dynamicStructureFields;

   public AwsSddcConnection() {
      this(createEmptyStructValue());
   }

   protected AwsSddcConnection(StructValue __dynamicStructureFields) {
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

   public String getCidrBlockSubnet() {
      return this.cidrBlockSubnet;
   }

   public void setCidrBlockSubnet(String cidrBlockSubnet) {
      this.cidrBlockSubnet = cidrBlockSubnet;
   }

   public String getConnectedAccountId() {
      return this.connectedAccountId;
   }

   public void setConnectedAccountId(String connectedAccountId) {
      this.connectedAccountId = connectedAccountId;
   }

   public String getEniGroup() {
      return this.eniGroup;
   }

   public void setEniGroup(String eniGroup) {
      this.eniGroup = eniGroup;
   }

   public String getSubnetId() {
      return this.subnetId;
   }

   public void setSubnetId(String subnetId) {
      this.subnetId = subnetId;
   }

   public String getOrgId() {
      return this.orgId;
   }

   public void setOrgId(String orgId) {
      this.orgId = orgId;
   }

   public String getSddcId() {
      return this.sddcId;
   }

   public void setSddcId(String sddcId) {
      this.sddcId = sddcId;
   }

   public String getCidrBlockVpc() {
      return this.cidrBlockVpc;
   }

   public void setCidrBlockVpc(String cidrBlockVpc) {
      this.cidrBlockVpc = cidrBlockVpc;
   }

   public String getSubnetAvailabilityZone() {
      return this.subnetAvailabilityZone;
   }

   public void setSubnetAvailabilityZone(String subnetAvailabilityZone) {
      this.subnetAvailabilityZone = subnetAvailabilityZone;
   }

   public String getVpcId() {
      return this.vpcId;
   }

   public void setVpcId(String vpcId) {
      this.vpcId = vpcId;
   }

   public List<String> getCustomerEniInfos() {
      return this.customerEniInfos;
   }

   public void setCustomerEniInfos(List<String> customerEniInfos) {
      this.customerEniInfos = customerEniInfos;
   }

   public String getDefaultRouteTable() {
      return this.defaultRouteTable;
   }

   public void setDefaultRouteTable(String defaultRouteTable) {
      this.defaultRouteTable = defaultRouteTable;
   }

   public StructType _getType() {
      return StructDefinitions.awsSddcConnection;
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
      structValue.setField("cidr_block_subnet", BindingsUtil.toDataValue(this.cidrBlockSubnet, this._getType().getField("cidr_block_subnet")));
      structValue.setField("connected_account_id", BindingsUtil.toDataValue(this.connectedAccountId, this._getType().getField("connected_account_id")));
      structValue.setField("eni_group", BindingsUtil.toDataValue(this.eniGroup, this._getType().getField("eni_group")));
      structValue.setField("subnet_id", BindingsUtil.toDataValue(this.subnetId, this._getType().getField("subnet_id")));
      structValue.setField("org_id", BindingsUtil.toDataValue(this.orgId, this._getType().getField("org_id")));
      structValue.setField("sddc_id", BindingsUtil.toDataValue(this.sddcId, this._getType().getField("sddc_id")));
      structValue.setField("cidr_block_vpc", BindingsUtil.toDataValue(this.cidrBlockVpc, this._getType().getField("cidr_block_vpc")));
      structValue.setField("subnet_availability_zone", BindingsUtil.toDataValue(this.subnetAvailabilityZone, this._getType().getField("subnet_availability_zone")));
      structValue.setField("vpc_id", BindingsUtil.toDataValue(this.vpcId, this._getType().getField("vpc_id")));
      structValue.setField("customer_eni_infos", BindingsUtil.toDataValue(this.customerEniInfos, this._getType().getField("customer_eni_infos")));
      structValue.setField("default_route_table", BindingsUtil.toDataValue(this.defaultRouteTable, this._getType().getField("default_route_table")));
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
      return StructDefinitions.awsSddcConnection;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static AwsSddcConnection _newInstance(StructValue structValue) {
      return new AwsSddcConnection(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.awsSddcConnection.getName());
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
      private String cidrBlockSubnet;
      private String connectedAccountId;
      private String eniGroup;
      private String subnetId;
      private String orgId;
      private String sddcId;
      private String cidrBlockVpc;
      private String subnetAvailabilityZone;
      private String vpcId;
      private List<String> customerEniInfos;
      private String defaultRouteTable;

      public Builder(Calendar updated, String userId, String updatedByUserId, Calendar created, long version, String userName, String id) {
         this.updated = updated;
         this.userId = userId;
         this.updatedByUserId = updatedByUserId;
         this.created = created;
         this.version = version;
         this.userName = userName;
         this.id = id;
      }

      public AwsSddcConnection.Builder setUpdatedByUserName(String updatedByUserName) {
         this.updatedByUserName = updatedByUserName;
         return this;
      }

      public AwsSddcConnection.Builder setCidrBlockSubnet(String cidrBlockSubnet) {
         this.cidrBlockSubnet = cidrBlockSubnet;
         return this;
      }

      public AwsSddcConnection.Builder setConnectedAccountId(String connectedAccountId) {
         this.connectedAccountId = connectedAccountId;
         return this;
      }

      public AwsSddcConnection.Builder setEniGroup(String eniGroup) {
         this.eniGroup = eniGroup;
         return this;
      }

      public AwsSddcConnection.Builder setSubnetId(String subnetId) {
         this.subnetId = subnetId;
         return this;
      }

      public AwsSddcConnection.Builder setOrgId(String orgId) {
         this.orgId = orgId;
         return this;
      }

      public AwsSddcConnection.Builder setSddcId(String sddcId) {
         this.sddcId = sddcId;
         return this;
      }

      public AwsSddcConnection.Builder setCidrBlockVpc(String cidrBlockVpc) {
         this.cidrBlockVpc = cidrBlockVpc;
         return this;
      }

      public AwsSddcConnection.Builder setSubnetAvailabilityZone(String subnetAvailabilityZone) {
         this.subnetAvailabilityZone = subnetAvailabilityZone;
         return this;
      }

      public AwsSddcConnection.Builder setVpcId(String vpcId) {
         this.vpcId = vpcId;
         return this;
      }

      public AwsSddcConnection.Builder setCustomerEniInfos(List<String> customerEniInfos) {
         this.customerEniInfos = customerEniInfos;
         return this;
      }

      public AwsSddcConnection.Builder setDefaultRouteTable(String defaultRouteTable) {
         this.defaultRouteTable = defaultRouteTable;
         return this;
      }

      public AwsSddcConnection build() {
         AwsSddcConnection result = new AwsSddcConnection();
         result.setUpdated(this.updated);
         result.setUserId(this.userId);
         result.setUpdatedByUserId(this.updatedByUserId);
         result.setCreated(this.created);
         result.setVersion(this.version);
         result.setUpdatedByUserName(this.updatedByUserName);
         result.setUserName(this.userName);
         result.setId(this.id);
         result.setCidrBlockSubnet(this.cidrBlockSubnet);
         result.setConnectedAccountId(this.connectedAccountId);
         result.setEniGroup(this.eniGroup);
         result.setSubnetId(this.subnetId);
         result.setOrgId(this.orgId);
         result.setSddcId(this.sddcId);
         result.setCidrBlockVpc(this.cidrBlockVpc);
         result.setSubnetAvailabilityZone(this.subnetAvailabilityZone);
         result.setVpcId(this.vpcId);
         result.setCustomerEniInfos(this.customerEniInfos);
         result.setDefaultRouteTable(this.defaultRouteTable);
         return result;
      }
   }
}
