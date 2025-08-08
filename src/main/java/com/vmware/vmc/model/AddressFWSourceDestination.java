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

public final class AddressFWSourceDestination implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private Boolean exclude;
   private List<String> ipAddress;
   private List<String> groupingObjectId;
   private List<String> vnicGroupId;
   protected final StructValue __dynamicStructureFields;

   public AddressFWSourceDestination() {
      this(createEmptyStructValue());
   }

   protected AddressFWSourceDestination(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public Boolean getExclude() {
      return this.exclude;
   }

   public void setExclude(Boolean exclude) {
      this.exclude = exclude;
   }

   public List<String> getIpAddress() {
      return this.ipAddress;
   }

   public void setIpAddress(List<String> ipAddress) {
      this.ipAddress = ipAddress;
   }

   public List<String> getGroupingObjectId() {
      return this.groupingObjectId;
   }

   public void setGroupingObjectId(List<String> groupingObjectId) {
      this.groupingObjectId = groupingObjectId;
   }

   public List<String> getVnicGroupId() {
      return this.vnicGroupId;
   }

   public void setVnicGroupId(List<String> vnicGroupId) {
      this.vnicGroupId = vnicGroupId;
   }

   public StructType _getType() {
      return StructDefinitions.addressFWSourceDestination;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("exclude", BindingsUtil.toDataValue(this.exclude, this._getType().getField("exclude")));
      structValue.setField("ipAddress", BindingsUtil.toDataValue(this.ipAddress, this._getType().getField("ipAddress")));
      structValue.setField("groupingObjectId", BindingsUtil.toDataValue(this.groupingObjectId, this._getType().getField("groupingObjectId")));
      structValue.setField("vnicGroupId", BindingsUtil.toDataValue(this.vnicGroupId, this._getType().getField("vnicGroupId")));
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
      return StructDefinitions.addressFWSourceDestination;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static AddressFWSourceDestination _newInstance(StructValue structValue) {
      return new AddressFWSourceDestination(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.addressFWSourceDestination.getName());
   }

   public static final class Builder {
      private Boolean exclude;
      private List<String> ipAddress;
      private List<String> groupingObjectId;
      private List<String> vnicGroupId;

      public AddressFWSourceDestination.Builder setExclude(Boolean exclude) {
         this.exclude = exclude;
         return this;
      }

      public AddressFWSourceDestination.Builder setIpAddress(List<String> ipAddress) {
         this.ipAddress = ipAddress;
         return this;
      }

      public AddressFWSourceDestination.Builder setGroupingObjectId(List<String> groupingObjectId) {
         this.groupingObjectId = groupingObjectId;
         return this;
      }

      public AddressFWSourceDestination.Builder setVnicGroupId(List<String> vnicGroupId) {
         this.vnicGroupId = vnicGroupId;
         return this;
      }

      public AddressFWSourceDestination build() {
         AddressFWSourceDestination result = new AddressFWSourceDestination();
         result.setExclude(this.exclude);
         result.setIpAddress(this.ipAddress);
         result.setGroupingObjectId(this.groupingObjectId);
         result.setVnicGroupId(this.vnicGroupId);
         return result;
      }
   }
}
