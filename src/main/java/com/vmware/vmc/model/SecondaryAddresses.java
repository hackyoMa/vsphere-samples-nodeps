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

public final class SecondaryAddresses implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String type;
   private List<String> ipAddress;
   protected final StructValue __dynamicStructureFields;

   public SecondaryAddresses() {
      this(createEmptyStructValue());
   }

   protected SecondaryAddresses(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getType() {
      return this.type;
   }

   public void setType(String type) {
      this.type = type;
   }

   public List<String> getIpAddress() {
      return this.ipAddress;
   }

   public void setIpAddress(List<String> ipAddress) {
      this.ipAddress = ipAddress;
   }

   public StructType _getType() {
      return StructDefinitions.secondaryAddresses;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
      structValue.setField("ipAddress", BindingsUtil.toDataValue(this.ipAddress, this._getType().getField("ipAddress")));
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
      return StructDefinitions.secondaryAddresses;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static SecondaryAddresses _newInstance(StructValue structValue) {
      return new SecondaryAddresses(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.secondaryAddresses.getName());
   }

   public static final class Builder {
      private String type;
      private List<String> ipAddress;

      public SecondaryAddresses.Builder setType(String type) {
         this.type = type;
         return this;
      }

      public SecondaryAddresses.Builder setIpAddress(List<String> ipAddress) {
         this.ipAddress = ipAddress;
         return this;
      }

      public SecondaryAddresses build() {
         SecondaryAddresses result = new SecondaryAddresses();
         result.setType(this.type);
         result.setIpAddress(this.ipAddress);
         return result;
      }
   }
}
