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

public final class SddcNetworkAddressGroups implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private List<SddcNetworkAddressGroup> addressGroups;
   protected final StructValue __dynamicStructureFields;

   public SddcNetworkAddressGroups() {
      this(createEmptyStructValue());
   }

   protected SddcNetworkAddressGroups(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public List<SddcNetworkAddressGroup> getAddressGroups() {
      return this.addressGroups;
   }

   public void setAddressGroups(List<SddcNetworkAddressGroup> addressGroups) {
      this.addressGroups = addressGroups;
   }

   public StructType _getType() {
      return StructDefinitions.sddcNetworkAddressGroups;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("addressGroups", BindingsUtil.toDataValue(this.addressGroups, this._getType().getField("addressGroups")));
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
      return StructDefinitions.sddcNetworkAddressGroups;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static SddcNetworkAddressGroups _newInstance(StructValue structValue) {
      return new SddcNetworkAddressGroups(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.sddcNetworkAddressGroups.getName());
   }

   public static final class Builder {
      private List<SddcNetworkAddressGroup> addressGroups;

      public SddcNetworkAddressGroups.Builder setAddressGroups(List<SddcNetworkAddressGroup> addressGroups) {
         this.addressGroups = addressGroups;
         return this;
      }

      public SddcNetworkAddressGroups build() {
         SddcNetworkAddressGroups result = new SddcNetworkAddressGroups();
         result.setAddressGroups(this.addressGroups);
         return result;
      }
   }
}
