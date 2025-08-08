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

public final class AwsSubnet implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String connectedAccountId;
   private String regionName;
   private String availabilityZone;
   private String subnetId;
   private String subnetCidrBlock;
   private Boolean isCompatible;
   private String vpcId;
   private String vpcCidrBlock;
   private String name;
   protected final StructValue __dynamicStructureFields;

   public AwsSubnet() {
      this(createEmptyStructValue());
   }

   protected AwsSubnet(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getConnectedAccountId() {
      return this.connectedAccountId;
   }

   public void setConnectedAccountId(String connectedAccountId) {
      this.connectedAccountId = connectedAccountId;
   }

   public String getRegionName() {
      return this.regionName;
   }

   public void setRegionName(String regionName) {
      this.regionName = regionName;
   }

   public String getAvailabilityZone() {
      return this.availabilityZone;
   }

   public void setAvailabilityZone(String availabilityZone) {
      this.availabilityZone = availabilityZone;
   }

   public String getSubnetId() {
      return this.subnetId;
   }

   public void setSubnetId(String subnetId) {
      this.subnetId = subnetId;
   }

   public String getSubnetCidrBlock() {
      return this.subnetCidrBlock;
   }

   public void setSubnetCidrBlock(String subnetCidrBlock) {
      this.subnetCidrBlock = subnetCidrBlock;
   }

   public Boolean getIsCompatible() {
      return this.isCompatible;
   }

   public void setIsCompatible(Boolean isCompatible) {
      this.isCompatible = isCompatible;
   }

   public String getVpcId() {
      return this.vpcId;
   }

   public void setVpcId(String vpcId) {
      this.vpcId = vpcId;
   }

   public String getVpcCidrBlock() {
      return this.vpcCidrBlock;
   }

   public void setVpcCidrBlock(String vpcCidrBlock) {
      this.vpcCidrBlock = vpcCidrBlock;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String name) {
      this.name = name;
   }

   public StructType _getType() {
      return StructDefinitions.awsSubnet;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("connected_account_id", BindingsUtil.toDataValue(this.connectedAccountId, this._getType().getField("connected_account_id")));
      structValue.setField("region_name", BindingsUtil.toDataValue(this.regionName, this._getType().getField("region_name")));
      structValue.setField("availability_zone", BindingsUtil.toDataValue(this.availabilityZone, this._getType().getField("availability_zone")));
      structValue.setField("subnet_id", BindingsUtil.toDataValue(this.subnetId, this._getType().getField("subnet_id")));
      structValue.setField("subnet_cidr_block", BindingsUtil.toDataValue(this.subnetCidrBlock, this._getType().getField("subnet_cidr_block")));
      structValue.setField("is_compatible", BindingsUtil.toDataValue(this.isCompatible, this._getType().getField("is_compatible")));
      structValue.setField("vpc_id", BindingsUtil.toDataValue(this.vpcId, this._getType().getField("vpc_id")));
      structValue.setField("vpc_cidr_block", BindingsUtil.toDataValue(this.vpcCidrBlock, this._getType().getField("vpc_cidr_block")));
      structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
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
      return StructDefinitions.awsSubnet;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static AwsSubnet _newInstance(StructValue structValue) {
      return new AwsSubnet(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.awsSubnet.getName());
   }

   public static final class Builder {
      private String connectedAccountId;
      private String regionName;
      private String availabilityZone;
      private String subnetId;
      private String subnetCidrBlock;
      private Boolean isCompatible;
      private String vpcId;
      private String vpcCidrBlock;
      private String name;

      public AwsSubnet.Builder setConnectedAccountId(String connectedAccountId) {
         this.connectedAccountId = connectedAccountId;
         return this;
      }

      public AwsSubnet.Builder setRegionName(String regionName) {
         this.regionName = regionName;
         return this;
      }

      public AwsSubnet.Builder setAvailabilityZone(String availabilityZone) {
         this.availabilityZone = availabilityZone;
         return this;
      }

      public AwsSubnet.Builder setSubnetId(String subnetId) {
         this.subnetId = subnetId;
         return this;
      }

      public AwsSubnet.Builder setSubnetCidrBlock(String subnetCidrBlock) {
         this.subnetCidrBlock = subnetCidrBlock;
         return this;
      }

      public AwsSubnet.Builder setIsCompatible(Boolean isCompatible) {
         this.isCompatible = isCompatible;
         return this;
      }

      public AwsSubnet.Builder setVpcId(String vpcId) {
         this.vpcId = vpcId;
         return this;
      }

      public AwsSubnet.Builder setVpcCidrBlock(String vpcCidrBlock) {
         this.vpcCidrBlock = vpcCidrBlock;
         return this;
      }

      public AwsSubnet.Builder setName(String name) {
         this.name = name;
         return this;
      }

      public AwsSubnet build() {
         AwsSubnet result = new AwsSubnet();
         result.setConnectedAccountId(this.connectedAccountId);
         result.setRegionName(this.regionName);
         result.setAvailabilityZone(this.availabilityZone);
         result.setSubnetId(this.subnetId);
         result.setSubnetCidrBlock(this.subnetCidrBlock);
         result.setIsCompatible(this.isCompatible);
         result.setVpcId(this.vpcId);
         result.setVpcCidrBlock(this.vpcCidrBlock);
         result.setName(this.name);
         return result;
      }
   }
}
