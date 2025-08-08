package com.vmware.vcenter.vm.hardware.boot;

import com.vmware.vapi.bindings.ApiEnumeration;
import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;

public interface DeviceTypes {
   public static final class Entry implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private DeviceTypes.Type type;
      private String nic;
      private List<String> disks;
      protected final StructValue __dynamicStructureFields;

      public Entry() {
         this(createEmptyStructValue());
      }

      protected Entry(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public DeviceTypes.Type getType() {
         return this.type;
      }

      public void setType(DeviceTypes.Type type) {
         this.type = type;
      }

      public String getNic() {
         return this.nic;
      }

      public void setNic(String nic) {
         this.nic = nic;
      }

      public List<String> getDisks() {
         return this.disks;
      }

      public void setDisks(List<String> disks) {
         this.disks = disks;
      }

      public StructType _getType() {
         return DeviceDefinitions.entry;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
         structValue.setField("nic", BindingsUtil.toDataValue(this.nic, this._getType().getField("nic")));
         structValue.setField("disks", BindingsUtil.toDataValue(this.disks, this._getType().getField("disks")));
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
         return DeviceDefinitions.entry;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static DeviceTypes.Entry _newInstance(StructValue structValue) {
         return new DeviceTypes.Entry(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(DeviceDefinitions.entry.getName());
      }

      public static final class Builder {
         private DeviceTypes.Type type;
         private String nic;
         private List<String> disks;

         public Builder(DeviceTypes.Type type) {
            this.type = type;
         }

         public DeviceTypes.Entry.Builder setNic(String nic) {
            this.nic = nic;
            return this;
         }

         public DeviceTypes.Entry.Builder setDisks(List<String> disks) {
            this.disks = disks;
            return this;
         }

         public DeviceTypes.Entry build() {
            DeviceTypes.Entry result = new DeviceTypes.Entry();
            result.setType(this.type);
            result.setNic(this.nic);
            result.setDisks(this.disks);
            return result;
         }
      }
   }

   public static final class EntryCreateSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private DeviceTypes.Type type;
      protected final StructValue __dynamicStructureFields;

      public EntryCreateSpec() {
         this(createEmptyStructValue());
      }

      protected EntryCreateSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public DeviceTypes.Type getType() {
         return this.type;
      }

      public void setType(DeviceTypes.Type type) {
         this.type = type;
      }

      public StructType _getType() {
         return DeviceDefinitions.entryCreateSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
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
         return DeviceDefinitions.entryCreateSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static DeviceTypes.EntryCreateSpec _newInstance(StructValue structValue) {
         return new DeviceTypes.EntryCreateSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(DeviceDefinitions.entryCreateSpec.getName());
      }

      public static final class Builder {
         private DeviceTypes.Type type;

         public Builder(DeviceTypes.Type type) {
            this.type = type;
         }

         public DeviceTypes.EntryCreateSpec build() {
            DeviceTypes.EntryCreateSpec result = new DeviceTypes.EntryCreateSpec();
            result.setType(this.type);
            return result;
         }
      }
   }

   public static final class Type extends ApiEnumeration<DeviceTypes.Type> {
      public static final DeviceTypes.Type CDROM = new DeviceTypes.Type("CDROM");
      public static final DeviceTypes.Type DISK = new DeviceTypes.Type("DISK");
      public static final DeviceTypes.Type ETHERNET = new DeviceTypes.Type("ETHERNET");
      public static final DeviceTypes.Type FLOPPY = new DeviceTypes.Type("FLOPPY");
      private static final long serialVersionUID = 1L;
      private static final DeviceTypes.Type[] $VALUES;
      private static final Map<String, DeviceTypes.Type> $NAME_TO_VALUE_MAP;

      private Type() {
         super(DeviceTypes.Type.Values._UNKNOWN.name());
      }

      private Type(String name) {
         super(name);
      }

      public static DeviceTypes.Type[] values() {
         return (DeviceTypes.Type[])$VALUES.clone();
      }

      public static DeviceTypes.Type valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            DeviceTypes.Type predefined = (DeviceTypes.Type)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new DeviceTypes.Type(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == DeviceTypes.Type.Values._UNKNOWN;
      }

      public DeviceTypes.Type.Values getEnumValue() {
         try {
            return DeviceTypes.Type.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return DeviceTypes.Type.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new DeviceTypes.Type[]{CDROM, DISK, ETHERNET, FLOPPY};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         CDROM,
         DISK,
         ETHERNET,
         FLOPPY,
         _UNKNOWN;
      }
   }
}
