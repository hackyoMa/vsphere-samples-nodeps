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

public final class SddcNetworkAddressGroup implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String prefixLength;
   private String primaryAddress;
   protected final StructValue __dynamicStructureFields;

   public SddcNetworkAddressGroup() {
      this(createEmptyStructValue());
   }

   protected SddcNetworkAddressGroup(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getPrefixLength() {
      return this.prefixLength;
   }

   public void setPrefixLength(String prefixLength) {
      this.prefixLength = prefixLength;
   }

   public String getPrimaryAddress() {
      return this.primaryAddress;
   }

   public void setPrimaryAddress(String primaryAddress) {
      this.primaryAddress = primaryAddress;
   }

   public StructType _getType() {
      return StructDefinitions.sddcNetworkAddressGroup;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("prefixLength", BindingsUtil.toDataValue(this.prefixLength, this._getType().getField("prefixLength")));
      structValue.setField("primaryAddress", BindingsUtil.toDataValue(this.primaryAddress, this._getType().getField("primaryAddress")));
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
      return StructDefinitions.sddcNetworkAddressGroup;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static SddcNetworkAddressGroup _newInstance(StructValue structValue) {
      return new SddcNetworkAddressGroup(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.sddcNetworkAddressGroup.getName());
   }

   public static final class Builder {
      private String prefixLength;
      private String primaryAddress;

      public SddcNetworkAddressGroup.Builder setPrefixLength(String prefixLength) {
         this.prefixLength = prefixLength;
         return this;
      }

      public SddcNetworkAddressGroup.Builder setPrimaryAddress(String primaryAddress) {
         this.primaryAddress = primaryAddress;
         return this;
      }

      public SddcNetworkAddressGroup build() {
         SddcNetworkAddressGroup result = new SddcNetworkAddressGroup();
         result.setPrefixLength(this.prefixLength);
         result.setPrimaryAddress(this.primaryAddress);
         return result;
      }
   }
}
