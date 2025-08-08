package com.vmware.vcenter.vm.hardware;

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

public interface DiskTypes {
   String RESOURCE_TYPE = "com.vmware.vcenter.vm.hardware.Disk";

   public static final class Summary implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String disk;
      protected final StructValue __dynamicStructureFields;

      public Summary() {
         this(createEmptyStructValue());
      }

      protected Summary(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getDisk() {
         return this.disk;
      }

      public void setDisk(String disk) {
         this.disk = disk;
      }

      public StructType _getType() {
         return DiskDefinitions.summary;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("disk", BindingsUtil.toDataValue(this.disk, this._getType().getField("disk")));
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
         return DiskDefinitions.summary;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static DiskTypes.Summary _newInstance(StructValue structValue) {
         return new DiskTypes.Summary(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(DiskDefinitions.summary.getName());
      }

      public static final class Builder {
         private String disk;

         public Builder(String disk) {
            this.disk = disk;
         }

         public DiskTypes.Summary build() {
            DiskTypes.Summary result = new DiskTypes.Summary();
            result.setDisk(this.disk);
            return result;
         }
      }
   }

   public static final class UpdateSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private DiskTypes.BackingSpec backing;
      protected final StructValue __dynamicStructureFields;

      public UpdateSpec() {
         this(createEmptyStructValue());
      }

      protected UpdateSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public DiskTypes.BackingSpec getBacking() {
         return this.backing;
      }

      public void setBacking(DiskTypes.BackingSpec backing) {
         this.backing = backing;
      }

      public StructType _getType() {
         return DiskDefinitions.updateSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("backing", BindingsUtil.toDataValue(this.backing, this._getType().getField("backing")));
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
         return DiskDefinitions.updateSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static DiskTypes.UpdateSpec _newInstance(StructValue structValue) {
         return new DiskTypes.UpdateSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(DiskDefinitions.updateSpec.getName());
      }

      public static final class Builder {
         private DiskTypes.BackingSpec backing;

         public DiskTypes.UpdateSpec.Builder setBacking(DiskTypes.BackingSpec backing) {
            this.backing = backing;
            return this;
         }

         public DiskTypes.UpdateSpec build() {
            DiskTypes.UpdateSpec result = new DiskTypes.UpdateSpec();
            result.setBacking(this.backing);
            return result;
         }
      }
   }

   public static final class CreateSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private DiskTypes.HostBusAdapterType type;
      private IdeAddressSpec ide;
      private ScsiAddressSpec scsi;
      private SataAddressSpec sata;
      private DiskTypes.BackingSpec backing;
      private DiskTypes.VmdkCreateSpec newVmdk;
      protected final StructValue __dynamicStructureFields;

      public CreateSpec() {
         this(createEmptyStructValue());
      }

      protected CreateSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public DiskTypes.HostBusAdapterType getType() {
         return this.type;
      }

      public void setType(DiskTypes.HostBusAdapterType type) {
         this.type = type;
      }

      public IdeAddressSpec getIde() {
         return this.ide;
      }

      public void setIde(IdeAddressSpec ide) {
         this.ide = ide;
      }

      public ScsiAddressSpec getScsi() {
         return this.scsi;
      }

      public void setScsi(ScsiAddressSpec scsi) {
         this.scsi = scsi;
      }

      public SataAddressSpec getSata() {
         return this.sata;
      }

      public void setSata(SataAddressSpec sata) {
         this.sata = sata;
      }

      public DiskTypes.BackingSpec getBacking() {
         return this.backing;
      }

      public void setBacking(DiskTypes.BackingSpec backing) {
         this.backing = backing;
      }

      public DiskTypes.VmdkCreateSpec getNewVmdk() {
         return this.newVmdk;
      }

      public void setNewVmdk(DiskTypes.VmdkCreateSpec newVmdk) {
         this.newVmdk = newVmdk;
      }

      public StructType _getType() {
         return DiskDefinitions.createSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
         structValue.setField("ide", BindingsUtil.toDataValue(this.ide, this._getType().getField("ide")));
         structValue.setField("scsi", BindingsUtil.toDataValue(this.scsi, this._getType().getField("scsi")));
         structValue.setField("sata", BindingsUtil.toDataValue(this.sata, this._getType().getField("sata")));
         structValue.setField("backing", BindingsUtil.toDataValue(this.backing, this._getType().getField("backing")));
         structValue.setField("new_vmdk", BindingsUtil.toDataValue(this.newVmdk, this._getType().getField("new_vmdk")));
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
         return DiskDefinitions.createSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static DiskTypes.CreateSpec _newInstance(StructValue structValue) {
         return new DiskTypes.CreateSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(DiskDefinitions.createSpec.getName());
      }

      public static final class Builder {
         private DiskTypes.HostBusAdapterType type;
         private IdeAddressSpec ide;
         private ScsiAddressSpec scsi;
         private SataAddressSpec sata;
         private DiskTypes.BackingSpec backing;
         private DiskTypes.VmdkCreateSpec newVmdk;

         public DiskTypes.CreateSpec.Builder setType(DiskTypes.HostBusAdapterType type) {
            this.type = type;
            return this;
         }

         public DiskTypes.CreateSpec.Builder setIde(IdeAddressSpec ide) {
            this.ide = ide;
            return this;
         }

         public DiskTypes.CreateSpec.Builder setScsi(ScsiAddressSpec scsi) {
            this.scsi = scsi;
            return this;
         }

         public DiskTypes.CreateSpec.Builder setSata(SataAddressSpec sata) {
            this.sata = sata;
            return this;
         }

         public DiskTypes.CreateSpec.Builder setBacking(DiskTypes.BackingSpec backing) {
            this.backing = backing;
            return this;
         }

         public DiskTypes.CreateSpec.Builder setNewVmdk(DiskTypes.VmdkCreateSpec newVmdk) {
            this.newVmdk = newVmdk;
            return this;
         }

         public DiskTypes.CreateSpec build() {
            DiskTypes.CreateSpec result = new DiskTypes.CreateSpec();
            result.setType(this.type);
            result.setIde(this.ide);
            result.setScsi(this.scsi);
            result.setSata(this.sata);
            result.setBacking(this.backing);
            result.setNewVmdk(this.newVmdk);
            return result;
         }
      }
   }

   public static final class StoragePolicySpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String policy;
      protected final StructValue __dynamicStructureFields;

      public StoragePolicySpec() {
         this(createEmptyStructValue());
      }

      protected StoragePolicySpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getPolicy() {
         return this.policy;
      }

      public void setPolicy(String policy) {
         this.policy = policy;
      }

      public StructType _getType() {
         return DiskDefinitions.storagePolicySpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("policy", BindingsUtil.toDataValue(this.policy, this._getType().getField("policy")));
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
         return DiskDefinitions.storagePolicySpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static DiskTypes.StoragePolicySpec _newInstance(StructValue structValue) {
         return new DiskTypes.StoragePolicySpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(DiskDefinitions.storagePolicySpec.getName());
      }

      public static final class Builder {
         private String policy;

         public Builder(String policy) {
            this.policy = policy;
         }

         public DiskTypes.StoragePolicySpec build() {
            DiskTypes.StoragePolicySpec result = new DiskTypes.StoragePolicySpec();
            result.setPolicy(this.policy);
            return result;
         }
      }
   }

   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String label;
      private DiskTypes.HostBusAdapterType type;
      private IdeAddressInfo ide;
      private ScsiAddressInfo scsi;
      private SataAddressInfo sata;
      private DiskTypes.BackingInfo backing;
      private Long capacity;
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

      public DiskTypes.HostBusAdapterType getType() {
         return this.type;
      }

      public void setType(DiskTypes.HostBusAdapterType type) {
         this.type = type;
      }

      public IdeAddressInfo getIde() {
         return this.ide;
      }

      public void setIde(IdeAddressInfo ide) {
         this.ide = ide;
      }

      public ScsiAddressInfo getScsi() {
         return this.scsi;
      }

      public void setScsi(ScsiAddressInfo scsi) {
         this.scsi = scsi;
      }

      public SataAddressInfo getSata() {
         return this.sata;
      }

      public void setSata(SataAddressInfo sata) {
         this.sata = sata;
      }

      public DiskTypes.BackingInfo getBacking() {
         return this.backing;
      }

      public void setBacking(DiskTypes.BackingInfo backing) {
         this.backing = backing;
      }

      public Long getCapacity() {
         return this.capacity;
      }

      public void setCapacity(Long capacity) {
         this.capacity = capacity;
      }

      public StructType _getType() {
         return DiskDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("label", BindingsUtil.toDataValue(this.label, this._getType().getField("label")));
         structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
         structValue.setField("ide", BindingsUtil.toDataValue(this.ide, this._getType().getField("ide")));
         structValue.setField("scsi", BindingsUtil.toDataValue(this.scsi, this._getType().getField("scsi")));
         structValue.setField("sata", BindingsUtil.toDataValue(this.sata, this._getType().getField("sata")));
         structValue.setField("backing", BindingsUtil.toDataValue(this.backing, this._getType().getField("backing")));
         structValue.setField("capacity", BindingsUtil.toDataValue(this.capacity, this._getType().getField("capacity")));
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
         return DiskDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static DiskTypes.Info _newInstance(StructValue structValue) {
         return new DiskTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(DiskDefinitions.info.getName());
      }

      public static final class Builder {
         private String label;
         private DiskTypes.HostBusAdapterType type;
         private IdeAddressInfo ide;
         private ScsiAddressInfo scsi;
         private SataAddressInfo sata;
         private DiskTypes.BackingInfo backing;
         private Long capacity;

         public Builder(String label, DiskTypes.HostBusAdapterType type, DiskTypes.BackingInfo backing) {
            this.label = label;
            this.type = type;
            this.backing = backing;
         }

         public DiskTypes.Info.Builder setIde(IdeAddressInfo ide) {
            this.ide = ide;
            return this;
         }

         public DiskTypes.Info.Builder setScsi(ScsiAddressInfo scsi) {
            this.scsi = scsi;
            return this;
         }

         public DiskTypes.Info.Builder setSata(SataAddressInfo sata) {
            this.sata = sata;
            return this;
         }

         public DiskTypes.Info.Builder setCapacity(Long capacity) {
            this.capacity = capacity;
            return this;
         }

         public DiskTypes.Info build() {
            DiskTypes.Info result = new DiskTypes.Info();
            result.setLabel(this.label);
            result.setType(this.type);
            result.setIde(this.ide);
            result.setScsi(this.scsi);
            result.setSata(this.sata);
            result.setBacking(this.backing);
            result.setCapacity(this.capacity);
            return result;
         }
      }
   }

   public static final class VmdkCreateSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String name;
      private Long capacity;
      private DiskTypes.StoragePolicySpec storagePolicy;
      protected final StructValue __dynamicStructureFields;

      public VmdkCreateSpec() {
         this(createEmptyStructValue());
      }

      protected VmdkCreateSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getName() {
         return this.name;
      }

      public void setName(String name) {
         this.name = name;
      }

      public Long getCapacity() {
         return this.capacity;
      }

      public void setCapacity(Long capacity) {
         this.capacity = capacity;
      }

      public DiskTypes.StoragePolicySpec getStoragePolicy() {
         return this.storagePolicy;
      }

      public void setStoragePolicy(DiskTypes.StoragePolicySpec storagePolicy) {
         this.storagePolicy = storagePolicy;
      }

      public StructType _getType() {
         return DiskDefinitions.vmdkCreateSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
         structValue.setField("capacity", BindingsUtil.toDataValue(this.capacity, this._getType().getField("capacity")));
         structValue.setField("storage_policy", BindingsUtil.toDataValue(this.storagePolicy, this._getType().getField("storage_policy")));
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
         return DiskDefinitions.vmdkCreateSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static DiskTypes.VmdkCreateSpec _newInstance(StructValue structValue) {
         return new DiskTypes.VmdkCreateSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(DiskDefinitions.vmdkCreateSpec.getName());
      }

      public static final class Builder {
         private String name;
         private Long capacity;
         private DiskTypes.StoragePolicySpec storagePolicy;

         public DiskTypes.VmdkCreateSpec.Builder setName(String name) {
            this.name = name;
            return this;
         }

         public DiskTypes.VmdkCreateSpec.Builder setCapacity(Long capacity) {
            this.capacity = capacity;
            return this;
         }

         public DiskTypes.VmdkCreateSpec.Builder setStoragePolicy(DiskTypes.StoragePolicySpec storagePolicy) {
            this.storagePolicy = storagePolicy;
            return this;
         }

         public DiskTypes.VmdkCreateSpec build() {
            DiskTypes.VmdkCreateSpec result = new DiskTypes.VmdkCreateSpec();
            result.setName(this.name);
            result.setCapacity(this.capacity);
            result.setStoragePolicy(this.storagePolicy);
            return result;
         }
      }
   }

   public static final class BackingSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private DiskTypes.BackingType type;
      private String vmdkFile;
      protected final StructValue __dynamicStructureFields;

      public BackingSpec() {
         this(createEmptyStructValue());
      }

      protected BackingSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public DiskTypes.BackingType getType() {
         return this.type;
      }

      public void setType(DiskTypes.BackingType type) {
         this.type = type;
      }

      public String getVmdkFile() {
         return this.vmdkFile;
      }

      public void setVmdkFile(String vmdkFile) {
         this.vmdkFile = vmdkFile;
      }

      public StructType _getType() {
         return DiskDefinitions.backingSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
         structValue.setField("vmdk_file", BindingsUtil.toDataValue(this.vmdkFile, this._getType().getField("vmdk_file")));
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
         return DiskDefinitions.backingSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static DiskTypes.BackingSpec _newInstance(StructValue structValue) {
         return new DiskTypes.BackingSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(DiskDefinitions.backingSpec.getName());
      }

      public static final class Builder {
         private DiskTypes.BackingType type;
         private String vmdkFile;

         public Builder(DiskTypes.BackingType type) {
            this.type = type;
         }

         public DiskTypes.BackingSpec.Builder setVmdkFile(String vmdkFile) {
            this.vmdkFile = vmdkFile;
            return this;
         }

         public DiskTypes.BackingSpec build() {
            DiskTypes.BackingSpec result = new DiskTypes.BackingSpec();
            result.setType(this.type);
            result.setVmdkFile(this.vmdkFile);
            return result;
         }
      }
   }

   public static final class BackingInfo implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private DiskTypes.BackingType type;
      private String vmdkFile;
      protected final StructValue __dynamicStructureFields;

      public BackingInfo() {
         this(createEmptyStructValue());
      }

      protected BackingInfo(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public DiskTypes.BackingType getType() {
         return this.type;
      }

      public void setType(DiskTypes.BackingType type) {
         this.type = type;
      }

      public String getVmdkFile() {
         return this.vmdkFile;
      }

      public void setVmdkFile(String vmdkFile) {
         this.vmdkFile = vmdkFile;
      }

      public StructType _getType() {
         return DiskDefinitions.backingInfo;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
         structValue.setField("vmdk_file", BindingsUtil.toDataValue(this.vmdkFile, this._getType().getField("vmdk_file")));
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
         return DiskDefinitions.backingInfo;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static DiskTypes.BackingInfo _newInstance(StructValue structValue) {
         return new DiskTypes.BackingInfo(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(DiskDefinitions.backingInfo.getName());
      }

      public static final class Builder {
         private DiskTypes.BackingType type;
         private String vmdkFile;

         public Builder(DiskTypes.BackingType type) {
            this.type = type;
         }

         public DiskTypes.BackingInfo.Builder setVmdkFile(String vmdkFile) {
            this.vmdkFile = vmdkFile;
            return this;
         }

         public DiskTypes.BackingInfo build() {
            DiskTypes.BackingInfo result = new DiskTypes.BackingInfo();
            result.setType(this.type);
            result.setVmdkFile(this.vmdkFile);
            return result;
         }
      }
   }

   public static final class BackingType extends ApiEnumeration<DiskTypes.BackingType> {
      public static final DiskTypes.BackingType VMDK_FILE = new DiskTypes.BackingType("VMDK_FILE");
      private static final long serialVersionUID = 1L;
      private static final DiskTypes.BackingType[] $VALUES;
      private static final Map<String, DiskTypes.BackingType> $NAME_TO_VALUE_MAP;

      private BackingType() {
         super(DiskTypes.BackingType.Values._UNKNOWN.name());
      }

      private BackingType(String name) {
         super(name);
      }

      public static DiskTypes.BackingType[] values() {
         return (DiskTypes.BackingType[])$VALUES.clone();
      }

      public static DiskTypes.BackingType valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            DiskTypes.BackingType predefined = (DiskTypes.BackingType)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new DiskTypes.BackingType(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == DiskTypes.BackingType.Values._UNKNOWN;
      }

      public DiskTypes.BackingType.Values getEnumValue() {
         try {
            return DiskTypes.BackingType.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return DiskTypes.BackingType.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new DiskTypes.BackingType[]{VMDK_FILE};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         VMDK_FILE,
         _UNKNOWN;
      }
   }

   public static final class HostBusAdapterType extends ApiEnumeration<DiskTypes.HostBusAdapterType> {
      public static final DiskTypes.HostBusAdapterType IDE = new DiskTypes.HostBusAdapterType("IDE");
      public static final DiskTypes.HostBusAdapterType SCSI = new DiskTypes.HostBusAdapterType("SCSI");
      public static final DiskTypes.HostBusAdapterType SATA = new DiskTypes.HostBusAdapterType("SATA");
      private static final long serialVersionUID = 1L;
      private static final DiskTypes.HostBusAdapterType[] $VALUES;
      private static final Map<String, DiskTypes.HostBusAdapterType> $NAME_TO_VALUE_MAP;

      private HostBusAdapterType() {
         super(DiskTypes.HostBusAdapterType.Values._UNKNOWN.name());
      }

      private HostBusAdapterType(String name) {
         super(name);
      }

      public static DiskTypes.HostBusAdapterType[] values() {
         return (DiskTypes.HostBusAdapterType[])$VALUES.clone();
      }

      public static DiskTypes.HostBusAdapterType valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            DiskTypes.HostBusAdapterType predefined = (DiskTypes.HostBusAdapterType)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new DiskTypes.HostBusAdapterType(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == DiskTypes.HostBusAdapterType.Values._UNKNOWN;
      }

      public DiskTypes.HostBusAdapterType.Values getEnumValue() {
         try {
            return DiskTypes.HostBusAdapterType.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return DiskTypes.HostBusAdapterType.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new DiskTypes.HostBusAdapterType[]{IDE, SCSI, SATA};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         IDE,
         SCSI,
         SATA,
         _UNKNOWN;
      }
   }
}
