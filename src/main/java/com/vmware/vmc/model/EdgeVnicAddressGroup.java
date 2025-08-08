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

public final class EdgeVnicAddressGroup implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String subnetPrefixLength;
   private SecondaryAddresses secondaryAddresses;
   private String primaryAddress;
   private String subnetMask;
   protected final StructValue __dynamicStructureFields;

   public EdgeVnicAddressGroup() {
      this(createEmptyStructValue());
   }

   protected EdgeVnicAddressGroup(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getSubnetPrefixLength() {
      return this.subnetPrefixLength;
   }

   public void setSubnetPrefixLength(String subnetPrefixLength) {
      this.subnetPrefixLength = subnetPrefixLength;
   }

   public SecondaryAddresses getSecondaryAddresses() {
      return this.secondaryAddresses;
   }

   public void setSecondaryAddresses(SecondaryAddresses secondaryAddresses) {
      this.secondaryAddresses = secondaryAddresses;
   }

   public String getPrimaryAddress() {
      return this.primaryAddress;
   }

   public void setPrimaryAddress(String primaryAddress) {
      this.primaryAddress = primaryAddress;
   }

   public String getSubnetMask() {
      return this.subnetMask;
   }

   public void setSubnetMask(String subnetMask) {
      this.subnetMask = subnetMask;
   }

   public StructType _getType() {
      return StructDefinitions.edgeVnicAddressGroup;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("subnetPrefixLength", BindingsUtil.toDataValue(this.subnetPrefixLength, this._getType().getField("subnetPrefixLength")));
      structValue.setField("secondaryAddresses", BindingsUtil.toDataValue(this.secondaryAddresses, this._getType().getField("secondaryAddresses")));
      structValue.setField("primaryAddress", BindingsUtil.toDataValue(this.primaryAddress, this._getType().getField("primaryAddress")));
      structValue.setField("subnetMask", BindingsUtil.toDataValue(this.subnetMask, this._getType().getField("subnetMask")));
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
      return StructDefinitions.edgeVnicAddressGroup;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static EdgeVnicAddressGroup _newInstance(StructValue structValue) {
      return new EdgeVnicAddressGroup(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.edgeVnicAddressGroup.getName());
   }

   public static final class Builder {
      private String subnetPrefixLength;
      private SecondaryAddresses secondaryAddresses;
      private String primaryAddress;
      private String subnetMask;

      public EdgeVnicAddressGroup.Builder setSubnetPrefixLength(String subnetPrefixLength) {
         this.subnetPrefixLength = subnetPrefixLength;
         return this;
      }

      public EdgeVnicAddressGroup.Builder setSecondaryAddresses(SecondaryAddresses secondaryAddresses) {
         this.secondaryAddresses = secondaryAddresses;
         return this;
      }

      public EdgeVnicAddressGroup.Builder setPrimaryAddress(String primaryAddress) {
         this.primaryAddress = primaryAddress;
         return this;
      }

      public EdgeVnicAddressGroup.Builder setSubnetMask(String subnetMask) {
         this.subnetMask = subnetMask;
         return this;
      }

      public EdgeVnicAddressGroup build() {
         EdgeVnicAddressGroup result = new EdgeVnicAddressGroup();
         result.setSubnetPrefixLength(this.subnetPrefixLength);
         result.setSecondaryAddresses(this.secondaryAddresses);
         result.setPrimaryAddress(this.primaryAddress);
         result.setSubnetMask(this.subnetMask);
         return result;
      }
   }
}
