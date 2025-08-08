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

public final class AwsCompatibleSubnets implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private List<String> customerAvailableZones;
   private Structure vpcMap;
   protected final StructValue __dynamicStructureFields;

   public AwsCompatibleSubnets() {
      this(createEmptyStructValue());
   }

   protected AwsCompatibleSubnets(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public List<String> getCustomerAvailableZones() {
      return this.customerAvailableZones;
   }

   public void setCustomerAvailableZones(List<String> customerAvailableZones) {
      this.customerAvailableZones = customerAvailableZones;
   }

   public Structure getVpcMap() {
      return this.vpcMap;
   }

   public void setVpcMap(Structure vpcMap) {
      this.vpcMap = vpcMap;
   }

   public StructType _getType() {
      return StructDefinitions.awsCompatibleSubnets;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("customer_available_zones", BindingsUtil.toDataValue(this.customerAvailableZones, this._getType().getField("customer_available_zones")));
      structValue.setField("vpc_map", BindingsUtil.toDataValue(this.vpcMap, this._getType().getField("vpc_map")));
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
      return StructDefinitions.awsCompatibleSubnets;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static AwsCompatibleSubnets _newInstance(StructValue structValue) {
      return new AwsCompatibleSubnets(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.awsCompatibleSubnets.getName());
   }

   public static final class Builder {
      private List<String> customerAvailableZones;
      private Structure vpcMap;

      public AwsCompatibleSubnets.Builder setCustomerAvailableZones(List<String> customerAvailableZones) {
         this.customerAvailableZones = customerAvailableZones;
         return this;
      }

      public AwsCompatibleSubnets.Builder setVpcMap(Structure vpcMap) {
         this.vpcMap = vpcMap;
         return this;
      }

      public AwsCompatibleSubnets build() {
         AwsCompatibleSubnets result = new AwsCompatibleSubnets();
         result.setCustomerAvailableZones(this.customerAvailableZones);
         result.setVpcMap(this.vpcMap);
         return result;
      }
   }
}
