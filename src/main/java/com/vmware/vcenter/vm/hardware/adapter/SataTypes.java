package com.vmware.vcenter.vm.hardware.adapter;

import com.vmware.vapi.bindings.ApiEnumeration;
import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;

public interface SataTypes {
   String RESOURCE_TYPE = "com.vmware.vcenter.vm.hardware.SataAdapter";

   public static final class Summary implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String adapter;
      protected final StructValue __dynamicStructureFields;

      public Summary() {
         this(createEmptyStructValue());
      }

      protected Summary(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getAdapter() {
         return this.adapter;
      }

      public void setAdapter(String adapter) {
         this.adapter = adapter;
      }

      public StructType _getType() {
         return SataDefinitions.summary;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("adapter", BindingsUtil.toDataValue(this.adapter, this._getType().getField("adapter")));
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
         return SataDefinitions.summary;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static SataTypes.Summary _newInstance(StructValue structValue) {
         return new SataTypes.Summary(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(SataDefinitions.summary.getName());
      }

      public static final class Builder {
         private String adapter;

         public Builder(String adapter) {
            this.adapter = adapter;
         }

         public SataTypes.Summary build() {
            SataTypes.Summary result = new SataTypes.Summary();
            result.setAdapter(this.adapter);
            return result;
         }
      }
   }

   public static final class CreateSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private SataTypes.Type type;
      private Long bus;
      private Long pciSlotNumber;
      protected final StructValue __dynamicStructureFields;

      public CreateSpec() {
         this(createEmptyStructValue());
      }

      protected CreateSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public SataTypes.Type getType() {
         return this.type;
      }

      public void setType(SataTypes.Type type) {
         this.type = type;
      }

      public Long getBus() {
         return this.bus;
      }

      public void setBus(Long bus) {
         this.bus = bus;
      }

      public Long getPciSlotNumber() {
         return this.pciSlotNumber;
      }

      public void setPciSlotNumber(Long pciSlotNumber) {
         this.pciSlotNumber = pciSlotNumber;
      }

      public StructType _getType() {
         return SataDefinitions.createSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
         structValue.setField("bus", BindingsUtil.toDataValue(this.bus, this._getType().getField("bus")));
         structValue.setField("pci_slot_number", BindingsUtil.toDataValue(this.pciSlotNumber, this._getType().getField("pci_slot_number")));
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
         return SataDefinitions.createSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static SataTypes.CreateSpec _newInstance(StructValue structValue) {
         return new SataTypes.CreateSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(SataDefinitions.createSpec.getName());
      }

      public static final class Builder {
         private SataTypes.Type type;
         private Long bus;
         private Long pciSlotNumber;

         public SataTypes.CreateSpec.Builder setType(SataTypes.Type type) {
            this.type = type;
            return this;
         }

         public SataTypes.CreateSpec.Builder setBus(Long bus) {
            this.bus = bus;
            return this;
         }

         public SataTypes.CreateSpec.Builder setPciSlotNumber(Long pciSlotNumber) {
            this.pciSlotNumber = pciSlotNumber;
            return this;
         }

         public SataTypes.CreateSpec build() {
            SataTypes.CreateSpec result = new SataTypes.CreateSpec();
            result.setType(this.type);
            result.setBus(this.bus);
            result.setPciSlotNumber(this.pciSlotNumber);
            return result;
         }
      }
   }

   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String label;
      private SataTypes.Type type;
      private long bus;
      private Long pciSlotNumber;
      protected final StructValue __dynamicStructureFields;

      public Info() {
         this(createEmptyStructValue());
      }

      protected Info(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getLabel() {
         return this.label;
      }

      public void setLabel(String label) {
         this.label = label;
      }

      public SataTypes.Type getType() {
         return this.type;
      }

      public void setType(SataTypes.Type type) {
         this.type = type;
      }

      public long getBus() {
         return this.bus;
      }

      public void setBus(long bus) {
         this.bus = bus;
      }

      public Long getPciSlotNumber() {
         return this.pciSlotNumber;
      }

      public void setPciSlotNumber(Long pciSlotNumber) {
         this.pciSlotNumber = pciSlotNumber;
      }

      public StructType _getType() {
         return SataDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("label", BindingsUtil.toDataValue(this.label, this._getType().getField("label")));
         structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
         structValue.setField("bus", BindingsUtil.toDataValue(this.bus, this._getType().getField("bus")));
         structValue.setField("pci_slot_number", BindingsUtil.toDataValue(this.pciSlotNumber, this._getType().getField("pci_slot_number")));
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
         return SataDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static SataTypes.Info _newInstance(StructValue structValue) {
         return new SataTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(SataDefinitions.info.getName());
      }

      public static final class Builder {
         private String label;
         private SataTypes.Type type;
         private long bus;
         private Long pciSlotNumber;

         public Builder(String label, SataTypes.Type type, long bus) {
            this.label = label;
            this.type = type;
            this.bus = bus;
         }

         public SataTypes.Info.Builder setPciSlotNumber(Long pciSlotNumber) {
            this.pciSlotNumber = pciSlotNumber;
            return this;
         }

         public SataTypes.Info build() {
            SataTypes.Info result = new SataTypes.Info();
            result.setLabel(this.label);
            result.setType(this.type);
            result.setBus(this.bus);
            result.setPciSlotNumber(this.pciSlotNumber);
            return result;
         }
      }
   }

   public static final class Type extends ApiEnumeration<SataTypes.Type> {
      public static final SataTypes.Type AHCI = new SataTypes.Type("AHCI");
      private static final long serialVersionUID = 1L;
      private static final SataTypes.Type[] $VALUES;
      private static final Map<String, SataTypes.Type> $NAME_TO_VALUE_MAP;

      private Type() {
         super(SataTypes.Type.Values._UNKNOWN.name());
      }

      private Type(String name) {
         super(name);
      }

      public static SataTypes.Type[] values() {
         return (SataTypes.Type[])$VALUES.clone();
      }

      public static SataTypes.Type valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            SataTypes.Type predefined = (SataTypes.Type)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new SataTypes.Type(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == SataTypes.Type.Values._UNKNOWN;
      }

      public SataTypes.Type.Values getEnumValue() {
         try {
            return SataTypes.Type.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return SataTypes.Type.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new SataTypes.Type[]{AHCI};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         AHCI,
         _UNKNOWN;
      }
   }
}
