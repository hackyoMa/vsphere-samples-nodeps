package com.vmware.vcenter.vm.hardware.adapter;

import com.vmware.vapi.bindings.ApiEnumeration;
import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import com.vmware.vcenter.vm.hardware.ScsiAddressInfo;
import java.io.Serializable;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;

public interface ScsiTypes {
   String RESOURCE_TYPE = "com.vmware.vcenter.vm.hardware.ScsiAdapter";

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
         return ScsiDefinitions.summary;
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
         return ScsiDefinitions.summary;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static ScsiTypes.Summary _newInstance(StructValue structValue) {
         return new ScsiTypes.Summary(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(ScsiDefinitions.summary.getName());
      }

      public static final class Builder {
         private String adapter;

         public Builder(String adapter) {
            this.adapter = adapter;
         }

         public ScsiTypes.Summary build() {
            ScsiTypes.Summary result = new ScsiTypes.Summary();
            result.setAdapter(this.adapter);
            return result;
         }
      }
   }

   public static final class UpdateSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private ScsiTypes.Sharing sharing;
      protected final StructValue __dynamicStructureFields;

      public UpdateSpec() {
         this(createEmptyStructValue());
      }

      protected UpdateSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public ScsiTypes.Sharing getSharing() {
         return this.sharing;
      }

      public void setSharing(ScsiTypes.Sharing sharing) {
         this.sharing = sharing;
      }

      public StructType _getType() {
         return ScsiDefinitions.updateSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("sharing", BindingsUtil.toDataValue(this.sharing, this._getType().getField("sharing")));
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
         return ScsiDefinitions.updateSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static ScsiTypes.UpdateSpec _newInstance(StructValue structValue) {
         return new ScsiTypes.UpdateSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(ScsiDefinitions.updateSpec.getName());
      }

      public static final class Builder {
         private ScsiTypes.Sharing sharing;

         public ScsiTypes.UpdateSpec.Builder setSharing(ScsiTypes.Sharing sharing) {
            this.sharing = sharing;
            return this;
         }

         public ScsiTypes.UpdateSpec build() {
            ScsiTypes.UpdateSpec result = new ScsiTypes.UpdateSpec();
            result.setSharing(this.sharing);
            return result;
         }
      }
   }

   public static final class CreateSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private ScsiTypes.Type type;
      private Long bus;
      private Long pciSlotNumber;
      private ScsiTypes.Sharing sharing;
      protected final StructValue __dynamicStructureFields;

      public CreateSpec() {
         this(createEmptyStructValue());
      }

      protected CreateSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public ScsiTypes.Type getType() {
         return this.type;
      }

      public void setType(ScsiTypes.Type type) {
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

      public ScsiTypes.Sharing getSharing() {
         return this.sharing;
      }

      public void setSharing(ScsiTypes.Sharing sharing) {
         this.sharing = sharing;
      }

      public StructType _getType() {
         return ScsiDefinitions.createSpec;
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
         structValue.setField("sharing", BindingsUtil.toDataValue(this.sharing, this._getType().getField("sharing")));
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
         return ScsiDefinitions.createSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static ScsiTypes.CreateSpec _newInstance(StructValue structValue) {
         return new ScsiTypes.CreateSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(ScsiDefinitions.createSpec.getName());
      }

      public static final class Builder {
         private ScsiTypes.Type type;
         private Long bus;
         private Long pciSlotNumber;
         private ScsiTypes.Sharing sharing;

         public ScsiTypes.CreateSpec.Builder setType(ScsiTypes.Type type) {
            this.type = type;
            return this;
         }

         public ScsiTypes.CreateSpec.Builder setBus(Long bus) {
            this.bus = bus;
            return this;
         }

         public ScsiTypes.CreateSpec.Builder setPciSlotNumber(Long pciSlotNumber) {
            this.pciSlotNumber = pciSlotNumber;
            return this;
         }

         public ScsiTypes.CreateSpec.Builder setSharing(ScsiTypes.Sharing sharing) {
            this.sharing = sharing;
            return this;
         }

         public ScsiTypes.CreateSpec build() {
            ScsiTypes.CreateSpec result = new ScsiTypes.CreateSpec();
            result.setType(this.type);
            result.setBus(this.bus);
            result.setPciSlotNumber(this.pciSlotNumber);
            result.setSharing(this.sharing);
            return result;
         }
      }
   }

   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String label;
      private ScsiTypes.Type type;
      private ScsiAddressInfo scsi;
      private Long pciSlotNumber;
      private ScsiTypes.Sharing sharing;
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

      public ScsiTypes.Type getType() {
         return this.type;
      }

      public void setType(ScsiTypes.Type type) {
         this.type = type;
      }

      public ScsiAddressInfo getScsi() {
         return this.scsi;
      }

      public void setScsi(ScsiAddressInfo scsi) {
         this.scsi = scsi;
      }

      public Long getPciSlotNumber() {
         return this.pciSlotNumber;
      }

      public void setPciSlotNumber(Long pciSlotNumber) {
         this.pciSlotNumber = pciSlotNumber;
      }

      public ScsiTypes.Sharing getSharing() {
         return this.sharing;
      }

      public void setSharing(ScsiTypes.Sharing sharing) {
         this.sharing = sharing;
      }

      public StructType _getType() {
         return ScsiDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("label", BindingsUtil.toDataValue(this.label, this._getType().getField("label")));
         structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
         structValue.setField("scsi", BindingsUtil.toDataValue(this.scsi, this._getType().getField("scsi")));
         structValue.setField("pci_slot_number", BindingsUtil.toDataValue(this.pciSlotNumber, this._getType().getField("pci_slot_number")));
         structValue.setField("sharing", BindingsUtil.toDataValue(this.sharing, this._getType().getField("sharing")));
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
         return ScsiDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static ScsiTypes.Info _newInstance(StructValue structValue) {
         return new ScsiTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(ScsiDefinitions.info.getName());
      }

      public static final class Builder {
         private String label;
         private ScsiTypes.Type type;
         private ScsiAddressInfo scsi;
         private Long pciSlotNumber;
         private ScsiTypes.Sharing sharing;

         public Builder(String label, ScsiTypes.Type type, ScsiAddressInfo scsi, ScsiTypes.Sharing sharing) {
            this.label = label;
            this.type = type;
            this.scsi = scsi;
            this.sharing = sharing;
         }

         public ScsiTypes.Info.Builder setPciSlotNumber(Long pciSlotNumber) {
            this.pciSlotNumber = pciSlotNumber;
            return this;
         }

         public ScsiTypes.Info build() {
            ScsiTypes.Info result = new ScsiTypes.Info();
            result.setLabel(this.label);
            result.setType(this.type);
            result.setScsi(this.scsi);
            result.setPciSlotNumber(this.pciSlotNumber);
            result.setSharing(this.sharing);
            return result;
         }
      }
   }

   public static final class Sharing extends ApiEnumeration<ScsiTypes.Sharing> {
      public static final ScsiTypes.Sharing NONE = new ScsiTypes.Sharing("NONE");
      public static final ScsiTypes.Sharing VIRTUAL = new ScsiTypes.Sharing("VIRTUAL");
      public static final ScsiTypes.Sharing PHYSICAL = new ScsiTypes.Sharing("PHYSICAL");
      private static final long serialVersionUID = 1L;
      private static final ScsiTypes.Sharing[] $VALUES;
      private static final Map<String, ScsiTypes.Sharing> $NAME_TO_VALUE_MAP;

      private Sharing() {
         super(ScsiTypes.Sharing.Values._UNKNOWN.name());
      }

      private Sharing(String name) {
         super(name);
      }

      public static ScsiTypes.Sharing[] values() {
         return (ScsiTypes.Sharing[])$VALUES.clone();
      }

      public static ScsiTypes.Sharing valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            ScsiTypes.Sharing predefined = (ScsiTypes.Sharing)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new ScsiTypes.Sharing(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == ScsiTypes.Sharing.Values._UNKNOWN;
      }

      public ScsiTypes.Sharing.Values getEnumValue() {
         try {
            return ScsiTypes.Sharing.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return ScsiTypes.Sharing.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new ScsiTypes.Sharing[]{NONE, VIRTUAL, PHYSICAL};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         NONE,
         VIRTUAL,
         PHYSICAL,
         _UNKNOWN;
      }
   }

   public static final class Type extends ApiEnumeration<ScsiTypes.Type> {
      public static final ScsiTypes.Type BUSLOGIC = new ScsiTypes.Type("BUSLOGIC");
      public static final ScsiTypes.Type LSILOGIC = new ScsiTypes.Type("LSILOGIC");
      public static final ScsiTypes.Type LSILOGICSAS = new ScsiTypes.Type("LSILOGICSAS");
      public static final ScsiTypes.Type PVSCSI = new ScsiTypes.Type("PVSCSI");
      private static final long serialVersionUID = 1L;
      private static final ScsiTypes.Type[] $VALUES;
      private static final Map<String, ScsiTypes.Type> $NAME_TO_VALUE_MAP;

      private Type() {
         super(ScsiTypes.Type.Values._UNKNOWN.name());
      }

      private Type(String name) {
         super(name);
      }

      public static ScsiTypes.Type[] values() {
         return (ScsiTypes.Type[])$VALUES.clone();
      }

      public static ScsiTypes.Type valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            ScsiTypes.Type predefined = (ScsiTypes.Type)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new ScsiTypes.Type(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == ScsiTypes.Type.Values._UNKNOWN;
      }

      public ScsiTypes.Type.Values getEnumValue() {
         try {
            return ScsiTypes.Type.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return ScsiTypes.Type.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new ScsiTypes.Type[]{BUSLOGIC, LSILOGIC, LSILOGICSAS, PVSCSI};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         BUSLOGIC,
         LSILOGIC,
         LSILOGICSAS,
         PVSCSI,
         _UNKNOWN;
      }
   }
}
