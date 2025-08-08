package com.vmware.vcenter.vm.hardware;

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

public final class ScsiAddressSpec implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private long bus;
   private Long unit;
   protected final StructValue __dynamicStructureFields;

   public ScsiAddressSpec() {
      this(createEmptyStructValue());
   }

   protected ScsiAddressSpec(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public long getBus() {
      return this.bus;
   }

   public void setBus(long bus) {
      this.bus = bus;
   }

   public Long getUnit() {
      return this.unit;
   }

   public void setUnit(Long unit) {
      this.unit = unit;
   }

   public StructType _getType() {
      return StructDefinitions.scsiAddressSpec;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("bus", BindingsUtil.toDataValue(this.bus, this._getType().getField("bus")));
      structValue.setField("unit", BindingsUtil.toDataValue(this.unit, this._getType().getField("unit")));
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
      return StructDefinitions.scsiAddressSpec;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static ScsiAddressSpec _newInstance(StructValue structValue) {
      return new ScsiAddressSpec(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.scsiAddressSpec.getName());
   }

   public static final class Builder {
      private long bus;
      private Long unit;

      public Builder(long bus) {
         this.bus = bus;
      }

      public ScsiAddressSpec.Builder setUnit(Long unit) {
         this.unit = unit;
         return this;
      }

      public ScsiAddressSpec build() {
         ScsiAddressSpec result = new ScsiAddressSpec();
         result.setBus(this.bus);
         result.setUnit(this.unit);
         return result;
      }
   }
}
