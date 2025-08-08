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

public final class VpcInfo implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String vpcCidr;
   private String vmSecurityGroupId;
   private String routeTableId;
   private String edgeSubnetId;
   private String id;
   private String apiAssociationId;
   private String privateSubnetId;
   private String apiSubnetId;
   private String esxSecurityGroupId;
   private String subnetId;
   private String internetGatewayId;
   private String securityGroupId;
   private String associationId;
   private String vgwRouteTableId;
   private String edgeAssociationId;
   private List<String> vifIds;
   private String peeringConnectionId;
   protected final StructValue __dynamicStructureFields;

   public VpcInfo() {
      this(createEmptyStructValue());
   }

   protected VpcInfo(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getVpcCidr() {
      return this.vpcCidr;
   }

   public void setVpcCidr(String vpcCidr) {
      this.vpcCidr = vpcCidr;
   }

   public String getVmSecurityGroupId() {
      return this.vmSecurityGroupId;
   }

   public void setVmSecurityGroupId(String vmSecurityGroupId) {
      this.vmSecurityGroupId = vmSecurityGroupId;
   }

   public String getRouteTableId() {
      return this.routeTableId;
   }

   public void setRouteTableId(String routeTableId) {
      this.routeTableId = routeTableId;
   }

   public String getEdgeSubnetId() {
      return this.edgeSubnetId;
   }

   public void setEdgeSubnetId(String edgeSubnetId) {
      this.edgeSubnetId = edgeSubnetId;
   }

   public String getId() {
      return this.id;
   }

   public void setId(String id) {
      this.id = id;
   }

   public String getApiAssociationId() {
      return this.apiAssociationId;
   }

   public void setApiAssociationId(String apiAssociationId) {
      this.apiAssociationId = apiAssociationId;
   }

   public String getPrivateSubnetId() {
      return this.privateSubnetId;
   }

   public void setPrivateSubnetId(String privateSubnetId) {
      this.privateSubnetId = privateSubnetId;
   }

   public String getApiSubnetId() {
      return this.apiSubnetId;
   }

   public void setApiSubnetId(String apiSubnetId) {
      this.apiSubnetId = apiSubnetId;
   }

   public String getEsxSecurityGroupId() {
      return this.esxSecurityGroupId;
   }

   public void setEsxSecurityGroupId(String esxSecurityGroupId) {
      this.esxSecurityGroupId = esxSecurityGroupId;
   }

   public String getSubnetId() {
      return this.subnetId;
   }

   public void setSubnetId(String subnetId) {
      this.subnetId = subnetId;
   }

   public String getInternetGatewayId() {
      return this.internetGatewayId;
   }

   public void setInternetGatewayId(String internetGatewayId) {
      this.internetGatewayId = internetGatewayId;
   }

   public String getSecurityGroupId() {
      return this.securityGroupId;
   }

   public void setSecurityGroupId(String securityGroupId) {
      this.securityGroupId = securityGroupId;
   }

   public String getAssociationId() {
      return this.associationId;
   }

   public void setAssociationId(String associationId) {
      this.associationId = associationId;
   }

   public String getVgwRouteTableId() {
      return this.vgwRouteTableId;
   }

   public void setVgwRouteTableId(String vgwRouteTableId) {
      this.vgwRouteTableId = vgwRouteTableId;
   }

   public String getEdgeAssociationId() {
      return this.edgeAssociationId;
   }

   public void setEdgeAssociationId(String edgeAssociationId) {
      this.edgeAssociationId = edgeAssociationId;
   }

   public List<String> getVifIds() {
      return this.vifIds;
   }

   public void setVifIds(List<String> vifIds) {
      this.vifIds = vifIds;
   }

   public String getPeeringConnectionId() {
      return this.peeringConnectionId;
   }

   public void setPeeringConnectionId(String peeringConnectionId) {
      this.peeringConnectionId = peeringConnectionId;
   }

   public StructType _getType() {
      return StructDefinitions.vpcInfo;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("vpc_cidr", BindingsUtil.toDataValue(this.vpcCidr, this._getType().getField("vpc_cidr")));
      structValue.setField("vm_security_group_id", BindingsUtil.toDataValue(this.vmSecurityGroupId, this._getType().getField("vm_security_group_id")));
      structValue.setField("route_table_id", BindingsUtil.toDataValue(this.routeTableId, this._getType().getField("route_table_id")));
      structValue.setField("edge_subnet_id", BindingsUtil.toDataValue(this.edgeSubnetId, this._getType().getField("edge_subnet_id")));
      structValue.setField("id", BindingsUtil.toDataValue(this.id, this._getType().getField("id")));
      structValue.setField("api_association_id", BindingsUtil.toDataValue(this.apiAssociationId, this._getType().getField("api_association_id")));
      structValue.setField("private_subnet_id", BindingsUtil.toDataValue(this.privateSubnetId, this._getType().getField("private_subnet_id")));
      structValue.setField("api_subnet_id", BindingsUtil.toDataValue(this.apiSubnetId, this._getType().getField("api_subnet_id")));
      structValue.setField("esx_security_group_id", BindingsUtil.toDataValue(this.esxSecurityGroupId, this._getType().getField("esx_security_group_id")));
      structValue.setField("subnet_id", BindingsUtil.toDataValue(this.subnetId, this._getType().getField("subnet_id")));
      structValue.setField("internet_gateway_id", BindingsUtil.toDataValue(this.internetGatewayId, this._getType().getField("internet_gateway_id")));
      structValue.setField("security_group_id", BindingsUtil.toDataValue(this.securityGroupId, this._getType().getField("security_group_id")));
      structValue.setField("association_id", BindingsUtil.toDataValue(this.associationId, this._getType().getField("association_id")));
      structValue.setField("vgw_route_table_id", BindingsUtil.toDataValue(this.vgwRouteTableId, this._getType().getField("vgw_route_table_id")));
      structValue.setField("edge_association_id", BindingsUtil.toDataValue(this.edgeAssociationId, this._getType().getField("edge_association_id")));
      structValue.setField("vif_ids", BindingsUtil.toDataValue(this.vifIds, this._getType().getField("vif_ids")));
      structValue.setField("peering_connection_id", BindingsUtil.toDataValue(this.peeringConnectionId, this._getType().getField("peering_connection_id")));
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
      return StructDefinitions.vpcInfo;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static VpcInfo _newInstance(StructValue structValue) {
      return new VpcInfo(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.vpcInfo.getName());
   }

   public static final class Builder {
      private String vpcCidr;
      private String vmSecurityGroupId;
      private String routeTableId;
      private String edgeSubnetId;
      private String id;
      private String apiAssociationId;
      private String privateSubnetId;
      private String apiSubnetId;
      private String esxSecurityGroupId;
      private String subnetId;
      private String internetGatewayId;
      private String securityGroupId;
      private String associationId;
      private String vgwRouteTableId;
      private String edgeAssociationId;
      private List<String> vifIds;
      private String peeringConnectionId;

      public VpcInfo.Builder setVpcCidr(String vpcCidr) {
         this.vpcCidr = vpcCidr;
         return this;
      }

      public VpcInfo.Builder setVmSecurityGroupId(String vmSecurityGroupId) {
         this.vmSecurityGroupId = vmSecurityGroupId;
         return this;
      }

      public VpcInfo.Builder setRouteTableId(String routeTableId) {
         this.routeTableId = routeTableId;
         return this;
      }

      public VpcInfo.Builder setEdgeSubnetId(String edgeSubnetId) {
         this.edgeSubnetId = edgeSubnetId;
         return this;
      }

      public VpcInfo.Builder setId(String id) {
         this.id = id;
         return this;
      }

      public VpcInfo.Builder setApiAssociationId(String apiAssociationId) {
         this.apiAssociationId = apiAssociationId;
         return this;
      }

      public VpcInfo.Builder setPrivateSubnetId(String privateSubnetId) {
         this.privateSubnetId = privateSubnetId;
         return this;
      }

      public VpcInfo.Builder setApiSubnetId(String apiSubnetId) {
         this.apiSubnetId = apiSubnetId;
         return this;
      }

      public VpcInfo.Builder setEsxSecurityGroupId(String esxSecurityGroupId) {
         this.esxSecurityGroupId = esxSecurityGroupId;
         return this;
      }

      public VpcInfo.Builder setSubnetId(String subnetId) {
         this.subnetId = subnetId;
         return this;
      }

      public VpcInfo.Builder setInternetGatewayId(String internetGatewayId) {
         this.internetGatewayId = internetGatewayId;
         return this;
      }

      public VpcInfo.Builder setSecurityGroupId(String securityGroupId) {
         this.securityGroupId = securityGroupId;
         return this;
      }

      public VpcInfo.Builder setAssociationId(String associationId) {
         this.associationId = associationId;
         return this;
      }

      public VpcInfo.Builder setVgwRouteTableId(String vgwRouteTableId) {
         this.vgwRouteTableId = vgwRouteTableId;
         return this;
      }

      public VpcInfo.Builder setEdgeAssociationId(String edgeAssociationId) {
         this.edgeAssociationId = edgeAssociationId;
         return this;
      }

      public VpcInfo.Builder setVifIds(List<String> vifIds) {
         this.vifIds = vifIds;
         return this;
      }

      public VpcInfo.Builder setPeeringConnectionId(String peeringConnectionId) {
         this.peeringConnectionId = peeringConnectionId;
         return this;
      }

      public VpcInfo build() {
         VpcInfo result = new VpcInfo();
         result.setVpcCidr(this.vpcCidr);
         result.setVmSecurityGroupId(this.vmSecurityGroupId);
         result.setRouteTableId(this.routeTableId);
         result.setEdgeSubnetId(this.edgeSubnetId);
         result.setId(this.id);
         result.setApiAssociationId(this.apiAssociationId);
         result.setPrivateSubnetId(this.privateSubnetId);
         result.setApiSubnetId(this.apiSubnetId);
         result.setEsxSecurityGroupId(this.esxSecurityGroupId);
         result.setSubnetId(this.subnetId);
         result.setInternetGatewayId(this.internetGatewayId);
         result.setSecurityGroupId(this.securityGroupId);
         result.setAssociationId(this.associationId);
         result.setVgwRouteTableId(this.vgwRouteTableId);
         result.setEdgeAssociationId(this.edgeAssociationId);
         result.setVifIds(this.vifIds);
         result.setPeeringConnectionId(this.peeringConnectionId);
         return result;
      }
   }
}
