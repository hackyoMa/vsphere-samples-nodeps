package com.vmware.vcenter.vm_template;

import com.vmware.vapi.bindings.ApiEnumeration;
import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import com.vmware.vcenter.vm.GuestOS;
import java.io.Serializable;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;

public interface LibraryItemsTypes {
   public static final class EthernetInfo implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private LibraryItemsTypes.EthernetInfo.NetworkBackingType backingType;
      private LibraryItemsTypes.EthernetInfo.MacAddressType macType;
      private String network;
      protected final StructValue __dynamicStructureFields;

      public EthernetInfo() {
         this(createEmptyStructValue());
      }

      protected EthernetInfo(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public LibraryItemsTypes.EthernetInfo.NetworkBackingType getBackingType() {
         return this.backingType;
      }

      public void setBackingType(LibraryItemsTypes.EthernetInfo.NetworkBackingType backingType) {
         this.backingType = backingType;
      }

      public LibraryItemsTypes.EthernetInfo.MacAddressType getMacType() {
         return this.macType;
      }

      public void setMacType(LibraryItemsTypes.EthernetInfo.MacAddressType macType) {
         this.macType = macType;
      }

      public String getNetwork() {
         return this.network;
      }

      public void setNetwork(String network) {
         this.network = network;
      }

      public StructType _getType() {
         return LibraryItemsDefinitions.ethernetInfo;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("backing_type", BindingsUtil.toDataValue(this.backingType, this._getType().getField("backing_type")));
         structValue.setField("mac_type", BindingsUtil.toDataValue(this.macType, this._getType().getField("mac_type")));
         structValue.setField("network", BindingsUtil.toDataValue(this.network, this._getType().getField("network")));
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
         return LibraryItemsDefinitions.ethernetInfo;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static LibraryItemsTypes.EthernetInfo _newInstance(StructValue structValue) {
         return new LibraryItemsTypes.EthernetInfo(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(LibraryItemsDefinitions.ethernetInfo.getName());
      }

      public static final class Builder {
         private LibraryItemsTypes.EthernetInfo.NetworkBackingType backingType;
         private LibraryItemsTypes.EthernetInfo.MacAddressType macType;
         private String network;

         public Builder(LibraryItemsTypes.EthernetInfo.NetworkBackingType backingType, LibraryItemsTypes.EthernetInfo.MacAddressType macType) {
            this.backingType = backingType;
            this.macType = macType;
         }

         public LibraryItemsTypes.EthernetInfo.Builder setNetwork(String network) {
            this.network = network;
            return this;
         }

         public LibraryItemsTypes.EthernetInfo build() {
            LibraryItemsTypes.EthernetInfo result = new LibraryItemsTypes.EthernetInfo();
            result.setBackingType(this.backingType);
            result.setMacType(this.macType);
            result.setNetwork(this.network);
            return result;
         }
      }

      public static final class MacAddressType extends ApiEnumeration<LibraryItemsTypes.EthernetInfo.MacAddressType> {
         public static final LibraryItemsTypes.EthernetInfo.MacAddressType MANUAL = new LibraryItemsTypes.EthernetInfo.MacAddressType("MANUAL");
         public static final LibraryItemsTypes.EthernetInfo.MacAddressType GENERATED = new LibraryItemsTypes.EthernetInfo.MacAddressType("GENERATED");
         public static final LibraryItemsTypes.EthernetInfo.MacAddressType ASSIGNED = new LibraryItemsTypes.EthernetInfo.MacAddressType("ASSIGNED");
         private static final long serialVersionUID = 1L;
         private static final LibraryItemsTypes.EthernetInfo.MacAddressType[] $VALUES;
         private static final Map<String, LibraryItemsTypes.EthernetInfo.MacAddressType> $NAME_TO_VALUE_MAP;

         private MacAddressType() {
            super(LibraryItemsTypes.EthernetInfo.MacAddressType.Values._UNKNOWN.name());
         }

         private MacAddressType(String name) {
            super(name);
         }

         public static LibraryItemsTypes.EthernetInfo.MacAddressType[] values() {
            return (LibraryItemsTypes.EthernetInfo.MacAddressType[])$VALUES.clone();
         }

         public static LibraryItemsTypes.EthernetInfo.MacAddressType valueOf(String name) {
            if (name == null) {
               throw new NullPointerException();
            } else {
               LibraryItemsTypes.EthernetInfo.MacAddressType predefined = (LibraryItemsTypes.EthernetInfo.MacAddressType)$NAME_TO_VALUE_MAP.get(name);
               return predefined != null ? predefined : new LibraryItemsTypes.EthernetInfo.MacAddressType(name);
            }
         }

         public boolean isUnknown() {
            return this.getEnumValue() == LibraryItemsTypes.EthernetInfo.MacAddressType.Values._UNKNOWN;
         }

         public LibraryItemsTypes.EthernetInfo.MacAddressType.Values getEnumValue() {
            try {
               return LibraryItemsTypes.EthernetInfo.MacAddressType.Values.valueOf(this.name());
            } catch (IllegalArgumentException var2) {
               return LibraryItemsTypes.EthernetInfo.MacAddressType.Values._UNKNOWN;
            }
         }

         private Object readResolve() {
            return valueOf(this.name());
         }

         static {
            $VALUES = new LibraryItemsTypes.EthernetInfo.MacAddressType[]{MANUAL, GENERATED, ASSIGNED};
            $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
         }

         public static enum Values {
            MANUAL,
            GENERATED,
            ASSIGNED,
            _UNKNOWN;
         }
      }

      public static final class NetworkBackingType extends ApiEnumeration<LibraryItemsTypes.EthernetInfo.NetworkBackingType> {
         public static final LibraryItemsTypes.EthernetInfo.NetworkBackingType STANDARD_PORTGROUP = new LibraryItemsTypes.EthernetInfo.NetworkBackingType("STANDARD_PORTGROUP");
         public static final LibraryItemsTypes.EthernetInfo.NetworkBackingType HOST_DEVICE = new LibraryItemsTypes.EthernetInfo.NetworkBackingType("HOST_DEVICE");
         public static final LibraryItemsTypes.EthernetInfo.NetworkBackingType DISTRIBUTED_PORTGROUP = new LibraryItemsTypes.EthernetInfo.NetworkBackingType("DISTRIBUTED_PORTGROUP");
         public static final LibraryItemsTypes.EthernetInfo.NetworkBackingType OPAQUE_NETWORK = new LibraryItemsTypes.EthernetInfo.NetworkBackingType("OPAQUE_NETWORK");
         private static final long serialVersionUID = 1L;
         private static final LibraryItemsTypes.EthernetInfo.NetworkBackingType[] $VALUES;
         private static final Map<String, LibraryItemsTypes.EthernetInfo.NetworkBackingType> $NAME_TO_VALUE_MAP;

         private NetworkBackingType() {
            super(LibraryItemsTypes.EthernetInfo.NetworkBackingType.Values._UNKNOWN.name());
         }

         private NetworkBackingType(String name) {
            super(name);
         }

         public static LibraryItemsTypes.EthernetInfo.NetworkBackingType[] values() {
            return (LibraryItemsTypes.EthernetInfo.NetworkBackingType[])$VALUES.clone();
         }

         public static LibraryItemsTypes.EthernetInfo.NetworkBackingType valueOf(String name) {
            if (name == null) {
               throw new NullPointerException();
            } else {
               LibraryItemsTypes.EthernetInfo.NetworkBackingType predefined = (LibraryItemsTypes.EthernetInfo.NetworkBackingType)$NAME_TO_VALUE_MAP.get(name);
               return predefined != null ? predefined : new LibraryItemsTypes.EthernetInfo.NetworkBackingType(name);
            }
         }

         public boolean isUnknown() {
            return this.getEnumValue() == LibraryItemsTypes.EthernetInfo.NetworkBackingType.Values._UNKNOWN;
         }

         public LibraryItemsTypes.EthernetInfo.NetworkBackingType.Values getEnumValue() {
            try {
               return LibraryItemsTypes.EthernetInfo.NetworkBackingType.Values.valueOf(this.name());
            } catch (IllegalArgumentException var2) {
               return LibraryItemsTypes.EthernetInfo.NetworkBackingType.Values._UNKNOWN;
            }
         }

         private Object readResolve() {
            return valueOf(this.name());
         }

         static {
            $VALUES = new LibraryItemsTypes.EthernetInfo.NetworkBackingType[]{STANDARD_PORTGROUP, HOST_DEVICE, DISTRIBUTED_PORTGROUP, OPAQUE_NETWORK};
            $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
         }

         public static enum Values {
            STANDARD_PORTGROUP,
            HOST_DEVICE,
            DISTRIBUTED_PORTGROUP,
            OPAQUE_NETWORK,
            _UNKNOWN;
         }
      }
   }

   public static final class DiskStorageInfo implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String datastore;
      private String storagePolicy;
      protected final StructValue __dynamicStructureFields;

      public DiskStorageInfo() {
         this(createEmptyStructValue());
      }

      protected DiskStorageInfo(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getDatastore() {
         return this.datastore;
      }

      public void setDatastore(String datastore) {
         this.datastore = datastore;
      }

      public String getStoragePolicy() {
         return this.storagePolicy;
      }

      public void setStoragePolicy(String storagePolicy) {
         this.storagePolicy = storagePolicy;
      }

      public StructType _getType() {
         return LibraryItemsDefinitions.diskStorageInfo;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("datastore", BindingsUtil.toDataValue(this.datastore, this._getType().getField("datastore")));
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
         return LibraryItemsDefinitions.diskStorageInfo;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static LibraryItemsTypes.DiskStorageInfo _newInstance(StructValue structValue) {
         return new LibraryItemsTypes.DiskStorageInfo(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(LibraryItemsDefinitions.diskStorageInfo.getName());
      }

      public static final class Builder {
         private String datastore;
         private String storagePolicy;

         public Builder(String datastore) {
            this.datastore = datastore;
         }

         public LibraryItemsTypes.DiskStorageInfo.Builder setStoragePolicy(String storagePolicy) {
            this.storagePolicy = storagePolicy;
            return this;
         }

         public LibraryItemsTypes.DiskStorageInfo build() {
            LibraryItemsTypes.DiskStorageInfo result = new LibraryItemsTypes.DiskStorageInfo();
            result.setDatastore(this.datastore);
            result.setStoragePolicy(this.storagePolicy);
            return result;
         }
      }
   }

   public static final class DiskInfo implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private Long capacity;
      private LibraryItemsTypes.DiskStorageInfo diskStorage;
      protected final StructValue __dynamicStructureFields;

      public DiskInfo() {
         this(createEmptyStructValue());
      }

      protected DiskInfo(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public Long getCapacity() {
         return this.capacity;
      }

      public void setCapacity(Long capacity) {
         this.capacity = capacity;
      }

      public LibraryItemsTypes.DiskStorageInfo getDiskStorage() {
         return this.diskStorage;
      }

      public void setDiskStorage(LibraryItemsTypes.DiskStorageInfo diskStorage) {
         this.diskStorage = diskStorage;
      }

      public StructType _getType() {
         return LibraryItemsDefinitions.diskInfo;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("capacity", BindingsUtil.toDataValue(this.capacity, this._getType().getField("capacity")));
         structValue.setField("disk_storage", BindingsUtil.toDataValue(this.diskStorage, this._getType().getField("disk_storage")));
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
         return LibraryItemsDefinitions.diskInfo;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static LibraryItemsTypes.DiskInfo _newInstance(StructValue structValue) {
         return new LibraryItemsTypes.DiskInfo(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(LibraryItemsDefinitions.diskInfo.getName());
      }

      public static final class Builder {
         private Long capacity;
         private LibraryItemsTypes.DiskStorageInfo diskStorage;

         public Builder(LibraryItemsTypes.DiskStorageInfo diskStorage) {
            this.diskStorage = diskStorage;
         }

         public LibraryItemsTypes.DiskInfo.Builder setCapacity(Long capacity) {
            this.capacity = capacity;
            return this;
         }

         public LibraryItemsTypes.DiskInfo build() {
            LibraryItemsTypes.DiskInfo result = new LibraryItemsTypes.DiskInfo();
            result.setCapacity(this.capacity);
            result.setDiskStorage(this.diskStorage);
            return result;
         }
      }
   }

   public static final class VmHomeStorageInfo implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String datastore;
      private String storagePolicy;
      protected final StructValue __dynamicStructureFields;

      public VmHomeStorageInfo() {
         this(createEmptyStructValue());
      }

      protected VmHomeStorageInfo(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getDatastore() {
         return this.datastore;
      }

      public void setDatastore(String datastore) {
         this.datastore = datastore;
      }

      public String getStoragePolicy() {
         return this.storagePolicy;
      }

      public void setStoragePolicy(String storagePolicy) {
         this.storagePolicy = storagePolicy;
      }

      public StructType _getType() {
         return LibraryItemsDefinitions.vmHomeStorageInfo;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("datastore", BindingsUtil.toDataValue(this.datastore, this._getType().getField("datastore")));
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
         return LibraryItemsDefinitions.vmHomeStorageInfo;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static LibraryItemsTypes.VmHomeStorageInfo _newInstance(StructValue structValue) {
         return new LibraryItemsTypes.VmHomeStorageInfo(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(LibraryItemsDefinitions.vmHomeStorageInfo.getName());
      }

      public static final class Builder {
         private String datastore;
         private String storagePolicy;

         public Builder(String datastore) {
            this.datastore = datastore;
         }

         public LibraryItemsTypes.VmHomeStorageInfo.Builder setStoragePolicy(String storagePolicy) {
            this.storagePolicy = storagePolicy;
            return this;
         }

         public LibraryItemsTypes.VmHomeStorageInfo build() {
            LibraryItemsTypes.VmHomeStorageInfo result = new LibraryItemsTypes.VmHomeStorageInfo();
            result.setDatastore(this.datastore);
            result.setStoragePolicy(this.storagePolicy);
            return result;
         }
      }
   }

   public static final class MemoryInfo implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private long sizeMiB;
      protected final StructValue __dynamicStructureFields;

      public MemoryInfo() {
         this(createEmptyStructValue());
      }

      protected MemoryInfo(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public long getSizeMiB() {
         return this.sizeMiB;
      }

      public void setSizeMiB(long sizeMiB) {
         this.sizeMiB = sizeMiB;
      }

      public StructType _getType() {
         return LibraryItemsDefinitions.memoryInfo;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("size_MiB", BindingsUtil.toDataValue(this.sizeMiB, this._getType().getField("size_MiB")));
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
         return LibraryItemsDefinitions.memoryInfo;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static LibraryItemsTypes.MemoryInfo _newInstance(StructValue structValue) {
         return new LibraryItemsTypes.MemoryInfo(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(LibraryItemsDefinitions.memoryInfo.getName());
      }

      public static final class Builder {
         private long sizeMiB;

         public Builder(long sizeMiB) {
            this.sizeMiB = sizeMiB;
         }

         public LibraryItemsTypes.MemoryInfo build() {
            LibraryItemsTypes.MemoryInfo result = new LibraryItemsTypes.MemoryInfo();
            result.setSizeMiB(this.sizeMiB);
            return result;
         }
      }
   }

   public static final class CpuInfo implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private long count;
      private long coresPerSocket;
      protected final StructValue __dynamicStructureFields;

      public CpuInfo() {
         this(createEmptyStructValue());
      }

      protected CpuInfo(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public long getCount() {
         return this.count;
      }

      public void setCount(long count) {
         this.count = count;
      }

      public long getCoresPerSocket() {
         return this.coresPerSocket;
      }

      public void setCoresPerSocket(long coresPerSocket) {
         this.coresPerSocket = coresPerSocket;
      }

      public StructType _getType() {
         return LibraryItemsDefinitions.cpuInfo;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("count", BindingsUtil.toDataValue(this.count, this._getType().getField("count")));
         structValue.setField("cores_per_socket", BindingsUtil.toDataValue(this.coresPerSocket, this._getType().getField("cores_per_socket")));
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
         return LibraryItemsDefinitions.cpuInfo;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static LibraryItemsTypes.CpuInfo _newInstance(StructValue structValue) {
         return new LibraryItemsTypes.CpuInfo(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(LibraryItemsDefinitions.cpuInfo.getName());
      }

      public static final class Builder {
         private long count;
         private long coresPerSocket;

         public Builder(long count, long coresPerSocket) {
            this.count = count;
            this.coresPerSocket = coresPerSocket;
         }

         public LibraryItemsTypes.CpuInfo build() {
            LibraryItemsTypes.CpuInfo result = new LibraryItemsTypes.CpuInfo();
            result.setCount(this.count);
            result.setCoresPerSocket(this.coresPerSocket);
            return result;
         }
      }
   }

   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private GuestOS guestOS;
      private LibraryItemsTypes.CpuInfo cpu;
      private LibraryItemsTypes.MemoryInfo memory;
      private LibraryItemsTypes.VmHomeStorageInfo vmHomeStorage;
      private Map<String, LibraryItemsTypes.DiskInfo> disks;
      private Map<String, LibraryItemsTypes.EthernetInfo> nics;
      private String vmTemplate;
      protected final StructValue __dynamicStructureFields;

      public Info() {
         this(createEmptyStructValue());
      }

      protected Info(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public GuestOS getGuestOS() {
         return this.guestOS;
      }

      public void setGuestOS(GuestOS guestOS) {
         this.guestOS = guestOS;
      }

      public LibraryItemsTypes.CpuInfo getCpu() {
         return this.cpu;
      }

      public void setCpu(LibraryItemsTypes.CpuInfo cpu) {
         this.cpu = cpu;
      }

      public LibraryItemsTypes.MemoryInfo getMemory() {
         return this.memory;
      }

      public void setMemory(LibraryItemsTypes.MemoryInfo memory) {
         this.memory = memory;
      }

      public LibraryItemsTypes.VmHomeStorageInfo getVmHomeStorage() {
         return this.vmHomeStorage;
      }

      public void setVmHomeStorage(LibraryItemsTypes.VmHomeStorageInfo vmHomeStorage) {
         this.vmHomeStorage = vmHomeStorage;
      }

      public Map<String, LibraryItemsTypes.DiskInfo> getDisks() {
         return this.disks;
      }

      public void setDisks(Map<String, LibraryItemsTypes.DiskInfo> disks) {
         this.disks = disks;
      }

      public Map<String, LibraryItemsTypes.EthernetInfo> getNics() {
         return this.nics;
      }

      public void setNics(Map<String, LibraryItemsTypes.EthernetInfo> nics) {
         this.nics = nics;
      }

      public String getVmTemplate() {
         return this.vmTemplate;
      }

      public void setVmTemplate(String vmTemplate) {
         this.vmTemplate = vmTemplate;
      }

      public StructType _getType() {
         return LibraryItemsDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("guest_OS", BindingsUtil.toDataValue(this.guestOS, this._getType().getField("guest_OS")));
         structValue.setField("cpu", BindingsUtil.toDataValue(this.cpu, this._getType().getField("cpu")));
         structValue.setField("memory", BindingsUtil.toDataValue(this.memory, this._getType().getField("memory")));
         structValue.setField("vm_home_storage", BindingsUtil.toDataValue(this.vmHomeStorage, this._getType().getField("vm_home_storage")));
         structValue.setField("disks", BindingsUtil.toDataValue(this.disks, this._getType().getField("disks")));
         structValue.setField("nics", BindingsUtil.toDataValue(this.nics, this._getType().getField("nics")));
         structValue.setField("vm_template", BindingsUtil.toDataValue(this.vmTemplate, this._getType().getField("vm_template")));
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
         return LibraryItemsDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static LibraryItemsTypes.Info _newInstance(StructValue structValue) {
         return new LibraryItemsTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(LibraryItemsDefinitions.info.getName());
      }

      public static final class Builder {
         private GuestOS guestOS;
         private LibraryItemsTypes.CpuInfo cpu;
         private LibraryItemsTypes.MemoryInfo memory;
         private LibraryItemsTypes.VmHomeStorageInfo vmHomeStorage;
         private Map<String, LibraryItemsTypes.DiskInfo> disks;
         private Map<String, LibraryItemsTypes.EthernetInfo> nics;
         private String vmTemplate;

         public Builder(GuestOS guestOS, LibraryItemsTypes.CpuInfo cpu, LibraryItemsTypes.MemoryInfo memory, LibraryItemsTypes.VmHomeStorageInfo vmHomeStorage, Map<String, LibraryItemsTypes.DiskInfo> disks, Map<String, LibraryItemsTypes.EthernetInfo> nics) {
            this.guestOS = guestOS;
            this.cpu = cpu;
            this.memory = memory;
            this.vmHomeStorage = vmHomeStorage;
            this.disks = disks;
            this.nics = nics;
         }

         public LibraryItemsTypes.Info.Builder setVmTemplate(String vmTemplate) {
            this.vmTemplate = vmTemplate;
            return this;
         }

         public LibraryItemsTypes.Info build() {
            LibraryItemsTypes.Info result = new LibraryItemsTypes.Info();
            result.setGuestOS(this.guestOS);
            result.setCpu(this.cpu);
            result.setMemory(this.memory);
            result.setVmHomeStorage(this.vmHomeStorage);
            result.setDisks(this.disks);
            result.setNics(this.nics);
            result.setVmTemplate(this.vmTemplate);
            return result;
         }
      }
   }

   public static final class GuestCustomizationSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String name;
      protected final StructValue __dynamicStructureFields;

      public GuestCustomizationSpec() {
         this(createEmptyStructValue());
      }

      protected GuestCustomizationSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getName() {
         return this.name;
      }

      public void setName(String name) {
         this.name = name;
      }

      public StructType _getType() {
         return LibraryItemsDefinitions.guestCustomizationSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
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
         return LibraryItemsDefinitions.guestCustomizationSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static LibraryItemsTypes.GuestCustomizationSpec _newInstance(StructValue structValue) {
         return new LibraryItemsTypes.GuestCustomizationSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(LibraryItemsDefinitions.guestCustomizationSpec.getName());
      }

      public static final class Builder {
         private String name;

         public LibraryItemsTypes.GuestCustomizationSpec.Builder setName(String name) {
            this.name = name;
            return this;
         }

         public LibraryItemsTypes.GuestCustomizationSpec build() {
            LibraryItemsTypes.GuestCustomizationSpec result = new LibraryItemsTypes.GuestCustomizationSpec();
            result.setName(this.name);
            return result;
         }
      }
   }

   public static final class DeploySpecDiskStorage implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String datastore;
      private LibraryItemsTypes.DeploySpecDiskStoragePolicy storagePolicy;
      protected final StructValue __dynamicStructureFields;

      public DeploySpecDiskStorage() {
         this(createEmptyStructValue());
      }

      protected DeploySpecDiskStorage(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getDatastore() {
         return this.datastore;
      }

      public void setDatastore(String datastore) {
         this.datastore = datastore;
      }

      public LibraryItemsTypes.DeploySpecDiskStoragePolicy getStoragePolicy() {
         return this.storagePolicy;
      }

      public void setStoragePolicy(LibraryItemsTypes.DeploySpecDiskStoragePolicy storagePolicy) {
         this.storagePolicy = storagePolicy;
      }

      public StructType _getType() {
         return LibraryItemsDefinitions.deploySpecDiskStorage;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("datastore", BindingsUtil.toDataValue(this.datastore, this._getType().getField("datastore")));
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
         return LibraryItemsDefinitions.deploySpecDiskStorage;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static LibraryItemsTypes.DeploySpecDiskStorage _newInstance(StructValue structValue) {
         return new LibraryItemsTypes.DeploySpecDiskStorage(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(LibraryItemsDefinitions.deploySpecDiskStorage.getName());
      }

      public static final class Builder {
         private String datastore;
         private LibraryItemsTypes.DeploySpecDiskStoragePolicy storagePolicy;

         public LibraryItemsTypes.DeploySpecDiskStorage.Builder setDatastore(String datastore) {
            this.datastore = datastore;
            return this;
         }

         public LibraryItemsTypes.DeploySpecDiskStorage.Builder setStoragePolicy(LibraryItemsTypes.DeploySpecDiskStoragePolicy storagePolicy) {
            this.storagePolicy = storagePolicy;
            return this;
         }

         public LibraryItemsTypes.DeploySpecDiskStorage build() {
            LibraryItemsTypes.DeploySpecDiskStorage result = new LibraryItemsTypes.DeploySpecDiskStorage();
            result.setDatastore(this.datastore);
            result.setStoragePolicy(this.storagePolicy);
            return result;
         }
      }
   }

   public static final class DeploySpecDiskStoragePolicy implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private LibraryItemsTypes.DeploySpecDiskStoragePolicy.Type type;
      private String policy;
      protected final StructValue __dynamicStructureFields;

      public DeploySpecDiskStoragePolicy() {
         this(createEmptyStructValue());
      }

      protected DeploySpecDiskStoragePolicy(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public LibraryItemsTypes.DeploySpecDiskStoragePolicy.Type getType() {
         return this.type;
      }

      public void setType(LibraryItemsTypes.DeploySpecDiskStoragePolicy.Type type) {
         this.type = type;
      }

      public String getPolicy() {
         return this.policy;
      }

      public void setPolicy(String policy) {
         this.policy = policy;
      }

      public StructType _getType() {
         return LibraryItemsDefinitions.deploySpecDiskStoragePolicy;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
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
         return LibraryItemsDefinitions.deploySpecDiskStoragePolicy;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static LibraryItemsTypes.DeploySpecDiskStoragePolicy _newInstance(StructValue structValue) {
         return new LibraryItemsTypes.DeploySpecDiskStoragePolicy(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(LibraryItemsDefinitions.deploySpecDiskStoragePolicy.getName());
      }

      public static final class Builder {
         private LibraryItemsTypes.DeploySpecDiskStoragePolicy.Type type;
         private String policy;

         public Builder(LibraryItemsTypes.DeploySpecDiskStoragePolicy.Type type) {
            this.type = type;
         }

         public LibraryItemsTypes.DeploySpecDiskStoragePolicy.Builder setPolicy(String policy) {
            this.policy = policy;
            return this;
         }

         public LibraryItemsTypes.DeploySpecDiskStoragePolicy build() {
            LibraryItemsTypes.DeploySpecDiskStoragePolicy result = new LibraryItemsTypes.DeploySpecDiskStoragePolicy();
            result.setType(this.type);
            result.setPolicy(this.policy);
            return result;
         }
      }

      public static final class Type extends ApiEnumeration<LibraryItemsTypes.DeploySpecDiskStoragePolicy.Type> {
         public static final LibraryItemsTypes.DeploySpecDiskStoragePolicy.Type USE_SPECIFIED_POLICY = new LibraryItemsTypes.DeploySpecDiskStoragePolicy.Type("USE_SPECIFIED_POLICY");
         public static final LibraryItemsTypes.DeploySpecDiskStoragePolicy.Type USE_SOURCE_POLICY = new LibraryItemsTypes.DeploySpecDiskStoragePolicy.Type("USE_SOURCE_POLICY");
         private static final long serialVersionUID = 1L;
         private static final LibraryItemsTypes.DeploySpecDiskStoragePolicy.Type[] $VALUES;
         private static final Map<String, LibraryItemsTypes.DeploySpecDiskStoragePolicy.Type> $NAME_TO_VALUE_MAP;

         private Type() {
            super(LibraryItemsTypes.DeploySpecDiskStoragePolicy.Type.Values._UNKNOWN.name());
         }

         private Type(String name) {
            super(name);
         }

         public static LibraryItemsTypes.DeploySpecDiskStoragePolicy.Type[] values() {
            return (LibraryItemsTypes.DeploySpecDiskStoragePolicy.Type[])$VALUES.clone();
         }

         public static LibraryItemsTypes.DeploySpecDiskStoragePolicy.Type valueOf(String name) {
            if (name == null) {
               throw new NullPointerException();
            } else {
               LibraryItemsTypes.DeploySpecDiskStoragePolicy.Type predefined = (LibraryItemsTypes.DeploySpecDiskStoragePolicy.Type)$NAME_TO_VALUE_MAP.get(name);
               return predefined != null ? predefined : new LibraryItemsTypes.DeploySpecDiskStoragePolicy.Type(name);
            }
         }

         public boolean isUnknown() {
            return this.getEnumValue() == LibraryItemsTypes.DeploySpecDiskStoragePolicy.Type.Values._UNKNOWN;
         }

         public LibraryItemsTypes.DeploySpecDiskStoragePolicy.Type.Values getEnumValue() {
            try {
               return LibraryItemsTypes.DeploySpecDiskStoragePolicy.Type.Values.valueOf(this.name());
            } catch (IllegalArgumentException var2) {
               return LibraryItemsTypes.DeploySpecDiskStoragePolicy.Type.Values._UNKNOWN;
            }
         }

         private Object readResolve() {
            return valueOf(this.name());
         }

         static {
            $VALUES = new LibraryItemsTypes.DeploySpecDiskStoragePolicy.Type[]{USE_SPECIFIED_POLICY, USE_SOURCE_POLICY};
            $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
         }

         public static enum Values {
            USE_SPECIFIED_POLICY,
            USE_SOURCE_POLICY,
            _UNKNOWN;
         }
      }
   }

   public static final class DeploySpecVmHomeStorage implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String datastore;
      private LibraryItemsTypes.DeploySpecVmHomeStoragePolicy storagePolicy;
      protected final StructValue __dynamicStructureFields;

      public DeploySpecVmHomeStorage() {
         this(createEmptyStructValue());
      }

      protected DeploySpecVmHomeStorage(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getDatastore() {
         return this.datastore;
      }

      public void setDatastore(String datastore) {
         this.datastore = datastore;
      }

      public LibraryItemsTypes.DeploySpecVmHomeStoragePolicy getStoragePolicy() {
         return this.storagePolicy;
      }

      public void setStoragePolicy(LibraryItemsTypes.DeploySpecVmHomeStoragePolicy storagePolicy) {
         this.storagePolicy = storagePolicy;
      }

      public StructType _getType() {
         return LibraryItemsDefinitions.deploySpecVmHomeStorage;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("datastore", BindingsUtil.toDataValue(this.datastore, this._getType().getField("datastore")));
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
         return LibraryItemsDefinitions.deploySpecVmHomeStorage;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static LibraryItemsTypes.DeploySpecVmHomeStorage _newInstance(StructValue structValue) {
         return new LibraryItemsTypes.DeploySpecVmHomeStorage(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(LibraryItemsDefinitions.deploySpecVmHomeStorage.getName());
      }

      public static final class Builder {
         private String datastore;
         private LibraryItemsTypes.DeploySpecVmHomeStoragePolicy storagePolicy;

         public LibraryItemsTypes.DeploySpecVmHomeStorage.Builder setDatastore(String datastore) {
            this.datastore = datastore;
            return this;
         }

         public LibraryItemsTypes.DeploySpecVmHomeStorage.Builder setStoragePolicy(LibraryItemsTypes.DeploySpecVmHomeStoragePolicy storagePolicy) {
            this.storagePolicy = storagePolicy;
            return this;
         }

         public LibraryItemsTypes.DeploySpecVmHomeStorage build() {
            LibraryItemsTypes.DeploySpecVmHomeStorage result = new LibraryItemsTypes.DeploySpecVmHomeStorage();
            result.setDatastore(this.datastore);
            result.setStoragePolicy(this.storagePolicy);
            return result;
         }
      }
   }

   public static final class DeploySpecVmHomeStoragePolicy implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private LibraryItemsTypes.DeploySpecVmHomeStoragePolicy.Type type;
      private String policy;
      protected final StructValue __dynamicStructureFields;

      public DeploySpecVmHomeStoragePolicy() {
         this(createEmptyStructValue());
      }

      protected DeploySpecVmHomeStoragePolicy(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public LibraryItemsTypes.DeploySpecVmHomeStoragePolicy.Type getType() {
         return this.type;
      }

      public void setType(LibraryItemsTypes.DeploySpecVmHomeStoragePolicy.Type type) {
         this.type = type;
      }

      public String getPolicy() {
         return this.policy;
      }

      public void setPolicy(String policy) {
         this.policy = policy;
      }

      public StructType _getType() {
         return LibraryItemsDefinitions.deploySpecVmHomeStoragePolicy;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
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
         return LibraryItemsDefinitions.deploySpecVmHomeStoragePolicy;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static LibraryItemsTypes.DeploySpecVmHomeStoragePolicy _newInstance(StructValue structValue) {
         return new LibraryItemsTypes.DeploySpecVmHomeStoragePolicy(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(LibraryItemsDefinitions.deploySpecVmHomeStoragePolicy.getName());
      }

      public static final class Builder {
         private LibraryItemsTypes.DeploySpecVmHomeStoragePolicy.Type type;
         private String policy;

         public Builder(LibraryItemsTypes.DeploySpecVmHomeStoragePolicy.Type type) {
            this.type = type;
         }

         public LibraryItemsTypes.DeploySpecVmHomeStoragePolicy.Builder setPolicy(String policy) {
            this.policy = policy;
            return this;
         }

         public LibraryItemsTypes.DeploySpecVmHomeStoragePolicy build() {
            LibraryItemsTypes.DeploySpecVmHomeStoragePolicy result = new LibraryItemsTypes.DeploySpecVmHomeStoragePolicy();
            result.setType(this.type);
            result.setPolicy(this.policy);
            return result;
         }
      }

      public static final class Type extends ApiEnumeration<LibraryItemsTypes.DeploySpecVmHomeStoragePolicy.Type> {
         public static final LibraryItemsTypes.DeploySpecVmHomeStoragePolicy.Type USE_SPECIFIED_POLICY = new LibraryItemsTypes.DeploySpecVmHomeStoragePolicy.Type("USE_SPECIFIED_POLICY");
         public static final LibraryItemsTypes.DeploySpecVmHomeStoragePolicy.Type USE_SOURCE_POLICY = new LibraryItemsTypes.DeploySpecVmHomeStoragePolicy.Type("USE_SOURCE_POLICY");
         private static final long serialVersionUID = 1L;
         private static final LibraryItemsTypes.DeploySpecVmHomeStoragePolicy.Type[] $VALUES;
         private static final Map<String, LibraryItemsTypes.DeploySpecVmHomeStoragePolicy.Type> $NAME_TO_VALUE_MAP;

         private Type() {
            super(LibraryItemsTypes.DeploySpecVmHomeStoragePolicy.Type.Values._UNKNOWN.name());
         }

         private Type(String name) {
            super(name);
         }

         public static LibraryItemsTypes.DeploySpecVmHomeStoragePolicy.Type[] values() {
            return (LibraryItemsTypes.DeploySpecVmHomeStoragePolicy.Type[])$VALUES.clone();
         }

         public static LibraryItemsTypes.DeploySpecVmHomeStoragePolicy.Type valueOf(String name) {
            if (name == null) {
               throw new NullPointerException();
            } else {
               LibraryItemsTypes.DeploySpecVmHomeStoragePolicy.Type predefined = (LibraryItemsTypes.DeploySpecVmHomeStoragePolicy.Type)$NAME_TO_VALUE_MAP.get(name);
               return predefined != null ? predefined : new LibraryItemsTypes.DeploySpecVmHomeStoragePolicy.Type(name);
            }
         }

         public boolean isUnknown() {
            return this.getEnumValue() == LibraryItemsTypes.DeploySpecVmHomeStoragePolicy.Type.Values._UNKNOWN;
         }

         public LibraryItemsTypes.DeploySpecVmHomeStoragePolicy.Type.Values getEnumValue() {
            try {
               return LibraryItemsTypes.DeploySpecVmHomeStoragePolicy.Type.Values.valueOf(this.name());
            } catch (IllegalArgumentException var2) {
               return LibraryItemsTypes.DeploySpecVmHomeStoragePolicy.Type.Values._UNKNOWN;
            }
         }

         private Object readResolve() {
            return valueOf(this.name());
         }

         static {
            $VALUES = new LibraryItemsTypes.DeploySpecVmHomeStoragePolicy.Type[]{USE_SPECIFIED_POLICY, USE_SOURCE_POLICY};
            $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
         }

         public static enum Values {
            USE_SPECIFIED_POLICY,
            USE_SOURCE_POLICY,
            _UNKNOWN;
         }
      }
   }

   public static final class DeployPlacementSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String folder;
      private String resourcePool;
      private String host;
      private String cluster;
      protected final StructValue __dynamicStructureFields;

      public DeployPlacementSpec() {
         this(createEmptyStructValue());
      }

      protected DeployPlacementSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getFolder() {
         return this.folder;
      }

      public void setFolder(String folder) {
         this.folder = folder;
      }

      public String getResourcePool() {
         return this.resourcePool;
      }

      public void setResourcePool(String resourcePool) {
         this.resourcePool = resourcePool;
      }

      public String getHost() {
         return this.host;
      }

      public void setHost(String host) {
         this.host = host;
      }

      public String getCluster() {
         return this.cluster;
      }

      public void setCluster(String cluster) {
         this.cluster = cluster;
      }

      public StructType _getType() {
         return LibraryItemsDefinitions.deployPlacementSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("folder", BindingsUtil.toDataValue(this.folder, this._getType().getField("folder")));
         structValue.setField("resource_pool", BindingsUtil.toDataValue(this.resourcePool, this._getType().getField("resource_pool")));
         structValue.setField("host", BindingsUtil.toDataValue(this.host, this._getType().getField("host")));
         structValue.setField("cluster", BindingsUtil.toDataValue(this.cluster, this._getType().getField("cluster")));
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
         return LibraryItemsDefinitions.deployPlacementSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static LibraryItemsTypes.DeployPlacementSpec _newInstance(StructValue structValue) {
         return new LibraryItemsTypes.DeployPlacementSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(LibraryItemsDefinitions.deployPlacementSpec.getName());
      }

      public static final class Builder {
         private String folder;
         private String resourcePool;
         private String host;
         private String cluster;

         public LibraryItemsTypes.DeployPlacementSpec.Builder setFolder(String folder) {
            this.folder = folder;
            return this;
         }

         public LibraryItemsTypes.DeployPlacementSpec.Builder setResourcePool(String resourcePool) {
            this.resourcePool = resourcePool;
            return this;
         }

         public LibraryItemsTypes.DeployPlacementSpec.Builder setHost(String host) {
            this.host = host;
            return this;
         }

         public LibraryItemsTypes.DeployPlacementSpec.Builder setCluster(String cluster) {
            this.cluster = cluster;
            return this;
         }

         public LibraryItemsTypes.DeployPlacementSpec build() {
            LibraryItemsTypes.DeployPlacementSpec result = new LibraryItemsTypes.DeployPlacementSpec();
            result.setFolder(this.folder);
            result.setResourcePool(this.resourcePool);
            result.setHost(this.host);
            result.setCluster(this.cluster);
            return result;
         }
      }
   }

   public static final class EthernetUpdateSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String network;
      protected final StructValue __dynamicStructureFields;

      public EthernetUpdateSpec() {
         this(createEmptyStructValue());
      }

      protected EthernetUpdateSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getNetwork() {
         return this.network;
      }

      public void setNetwork(String network) {
         this.network = network;
      }

      public StructType _getType() {
         return LibraryItemsDefinitions.ethernetUpdateSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("network", BindingsUtil.toDataValue(this.network, this._getType().getField("network")));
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
         return LibraryItemsDefinitions.ethernetUpdateSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static LibraryItemsTypes.EthernetUpdateSpec _newInstance(StructValue structValue) {
         return new LibraryItemsTypes.EthernetUpdateSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(LibraryItemsDefinitions.ethernetUpdateSpec.getName());
      }

      public static final class Builder {
         private String network;

         public LibraryItemsTypes.EthernetUpdateSpec.Builder setNetwork(String network) {
            this.network = network;
            return this;
         }

         public LibraryItemsTypes.EthernetUpdateSpec build() {
            LibraryItemsTypes.EthernetUpdateSpec result = new LibraryItemsTypes.EthernetUpdateSpec();
            result.setNetwork(this.network);
            return result;
         }
      }
   }

   public static final class MemoryUpdateSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private Long memory;
      protected final StructValue __dynamicStructureFields;

      public MemoryUpdateSpec() {
         this(createEmptyStructValue());
      }

      protected MemoryUpdateSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public Long getMemory() {
         return this.memory;
      }

      public void setMemory(Long memory) {
         this.memory = memory;
      }

      public StructType _getType() {
         return LibraryItemsDefinitions.memoryUpdateSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("memory", BindingsUtil.toDataValue(this.memory, this._getType().getField("memory")));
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
         return LibraryItemsDefinitions.memoryUpdateSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static LibraryItemsTypes.MemoryUpdateSpec _newInstance(StructValue structValue) {
         return new LibraryItemsTypes.MemoryUpdateSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(LibraryItemsDefinitions.memoryUpdateSpec.getName());
      }

      public static final class Builder {
         private Long memory;

         public LibraryItemsTypes.MemoryUpdateSpec.Builder setMemory(Long memory) {
            this.memory = memory;
            return this;
         }

         public LibraryItemsTypes.MemoryUpdateSpec build() {
            LibraryItemsTypes.MemoryUpdateSpec result = new LibraryItemsTypes.MemoryUpdateSpec();
            result.setMemory(this.memory);
            return result;
         }
      }
   }

   public static final class CpuUpdateSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private Long numCpus;
      private Long numCoresPerSocket;
      protected final StructValue __dynamicStructureFields;

      public CpuUpdateSpec() {
         this(createEmptyStructValue());
      }

      protected CpuUpdateSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public Long getNumCpus() {
         return this.numCpus;
      }

      public void setNumCpus(Long numCpus) {
         this.numCpus = numCpus;
      }

      public Long getNumCoresPerSocket() {
         return this.numCoresPerSocket;
      }

      public void setNumCoresPerSocket(Long numCoresPerSocket) {
         this.numCoresPerSocket = numCoresPerSocket;
      }

      public StructType _getType() {
         return LibraryItemsDefinitions.cpuUpdateSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("num_cpus", BindingsUtil.toDataValue(this.numCpus, this._getType().getField("num_cpus")));
         structValue.setField("num_cores_per_socket", BindingsUtil.toDataValue(this.numCoresPerSocket, this._getType().getField("num_cores_per_socket")));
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
         return LibraryItemsDefinitions.cpuUpdateSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static LibraryItemsTypes.CpuUpdateSpec _newInstance(StructValue structValue) {
         return new LibraryItemsTypes.CpuUpdateSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(LibraryItemsDefinitions.cpuUpdateSpec.getName());
      }

      public static final class Builder {
         private Long numCpus;
         private Long numCoresPerSocket;

         public LibraryItemsTypes.CpuUpdateSpec.Builder setNumCpus(Long numCpus) {
            this.numCpus = numCpus;
            return this;
         }

         public LibraryItemsTypes.CpuUpdateSpec.Builder setNumCoresPerSocket(Long numCoresPerSocket) {
            this.numCoresPerSocket = numCoresPerSocket;
            return this;
         }

         public LibraryItemsTypes.CpuUpdateSpec build() {
            LibraryItemsTypes.CpuUpdateSpec result = new LibraryItemsTypes.CpuUpdateSpec();
            result.setNumCpus(this.numCpus);
            result.setNumCoresPerSocket(this.numCoresPerSocket);
            return result;
         }
      }
   }

   public static final class DiskUpdateSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private long capacity;
      protected final StructValue __dynamicStructureFields;

      public DiskUpdateSpec() {
         this(createEmptyStructValue());
      }

      protected DiskUpdateSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public long getCapacity() {
         return this.capacity;
      }

      public void setCapacity(long capacity) {
         this.capacity = capacity;
      }

      public StructType _getType() {
         return LibraryItemsDefinitions.diskUpdateSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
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
         return LibraryItemsDefinitions.diskUpdateSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static LibraryItemsTypes.DiskUpdateSpec _newInstance(StructValue structValue) {
         return new LibraryItemsTypes.DiskUpdateSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(LibraryItemsDefinitions.diskUpdateSpec.getName());
      }

      public static final class Builder {
         private long capacity;

         public Builder(long capacity) {
            this.capacity = capacity;
         }

         public LibraryItemsTypes.DiskUpdateSpec build() {
            LibraryItemsTypes.DiskUpdateSpec result = new LibraryItemsTypes.DiskUpdateSpec();
            result.setCapacity(this.capacity);
            return result;
         }
      }
   }

   public static final class HardwareCustomizationSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private Map<String, LibraryItemsTypes.EthernetUpdateSpec> nics;
      private Set<String> disksToRemove;
      private Map<String, LibraryItemsTypes.DiskUpdateSpec> disksToUpdate;
      private LibraryItemsTypes.CpuUpdateSpec cpuUpdate;
      private LibraryItemsTypes.MemoryUpdateSpec memoryUpdate;
      protected final StructValue __dynamicStructureFields;

      public HardwareCustomizationSpec() {
         this(createEmptyStructValue());
      }

      protected HardwareCustomizationSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public Map<String, LibraryItemsTypes.EthernetUpdateSpec> getNics() {
         return this.nics;
      }

      public void setNics(Map<String, LibraryItemsTypes.EthernetUpdateSpec> nics) {
         this.nics = nics;
      }

      public Set<String> getDisksToRemove() {
         return this.disksToRemove;
      }

      public void setDisksToRemove(Set<String> disksToRemove) {
         this.disksToRemove = disksToRemove;
      }

      public Map<String, LibraryItemsTypes.DiskUpdateSpec> getDisksToUpdate() {
         return this.disksToUpdate;
      }

      public void setDisksToUpdate(Map<String, LibraryItemsTypes.DiskUpdateSpec> disksToUpdate) {
         this.disksToUpdate = disksToUpdate;
      }

      public LibraryItemsTypes.CpuUpdateSpec getCpuUpdate() {
         return this.cpuUpdate;
      }

      public void setCpuUpdate(LibraryItemsTypes.CpuUpdateSpec cpuUpdate) {
         this.cpuUpdate = cpuUpdate;
      }

      public LibraryItemsTypes.MemoryUpdateSpec getMemoryUpdate() {
         return this.memoryUpdate;
      }

      public void setMemoryUpdate(LibraryItemsTypes.MemoryUpdateSpec memoryUpdate) {
         this.memoryUpdate = memoryUpdate;
      }

      public StructType _getType() {
         return LibraryItemsDefinitions.hardwareCustomizationSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("nics", BindingsUtil.toDataValue(this.nics, this._getType().getField("nics")));
         structValue.setField("disks_to_remove", BindingsUtil.toDataValue(this.disksToRemove, this._getType().getField("disks_to_remove")));
         structValue.setField("disks_to_update", BindingsUtil.toDataValue(this.disksToUpdate, this._getType().getField("disks_to_update")));
         structValue.setField("cpu_update", BindingsUtil.toDataValue(this.cpuUpdate, this._getType().getField("cpu_update")));
         structValue.setField("memory_update", BindingsUtil.toDataValue(this.memoryUpdate, this._getType().getField("memory_update")));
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
         return LibraryItemsDefinitions.hardwareCustomizationSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static LibraryItemsTypes.HardwareCustomizationSpec _newInstance(StructValue structValue) {
         return new LibraryItemsTypes.HardwareCustomizationSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(LibraryItemsDefinitions.hardwareCustomizationSpec.getName());
      }

      public static final class Builder {
         private Map<String, LibraryItemsTypes.EthernetUpdateSpec> nics;
         private Set<String> disksToRemove;
         private Map<String, LibraryItemsTypes.DiskUpdateSpec> disksToUpdate;
         private LibraryItemsTypes.CpuUpdateSpec cpuUpdate;
         private LibraryItemsTypes.MemoryUpdateSpec memoryUpdate;

         public LibraryItemsTypes.HardwareCustomizationSpec.Builder setNics(Map<String, LibraryItemsTypes.EthernetUpdateSpec> nics) {
            this.nics = nics;
            return this;
         }

         public LibraryItemsTypes.HardwareCustomizationSpec.Builder setDisksToRemove(Set<String> disksToRemove) {
            this.disksToRemove = disksToRemove;
            return this;
         }

         public LibraryItemsTypes.HardwareCustomizationSpec.Builder setDisksToUpdate(Map<String, LibraryItemsTypes.DiskUpdateSpec> disksToUpdate) {
            this.disksToUpdate = disksToUpdate;
            return this;
         }

         public LibraryItemsTypes.HardwareCustomizationSpec.Builder setCpuUpdate(LibraryItemsTypes.CpuUpdateSpec cpuUpdate) {
            this.cpuUpdate = cpuUpdate;
            return this;
         }

         public LibraryItemsTypes.HardwareCustomizationSpec.Builder setMemoryUpdate(LibraryItemsTypes.MemoryUpdateSpec memoryUpdate) {
            this.memoryUpdate = memoryUpdate;
            return this;
         }

         public LibraryItemsTypes.HardwareCustomizationSpec build() {
            LibraryItemsTypes.HardwareCustomizationSpec result = new LibraryItemsTypes.HardwareCustomizationSpec();
            result.setNics(this.nics);
            result.setDisksToRemove(this.disksToRemove);
            result.setDisksToUpdate(this.disksToUpdate);
            result.setCpuUpdate(this.cpuUpdate);
            result.setMemoryUpdate(this.memoryUpdate);
            return result;
         }
      }
   }

   public static final class DeploySpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String name;
      private String description;
      private LibraryItemsTypes.DeploySpecVmHomeStorage vmHomeStorage;
      private LibraryItemsTypes.DeploySpecDiskStorage diskStorage;
      private Map<String, LibraryItemsTypes.DeploySpecDiskStorage> diskStorageOverrides;
      private LibraryItemsTypes.DeployPlacementSpec placement;
      private Boolean poweredOn;
      private LibraryItemsTypes.GuestCustomizationSpec guestCustomization;
      private LibraryItemsTypes.HardwareCustomizationSpec hardwareCustomization;
      protected final StructValue __dynamicStructureFields;

      public DeploySpec() {
         this(createEmptyStructValue());
      }

      protected DeploySpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getName() {
         return this.name;
      }

      public void setName(String name) {
         this.name = name;
      }

      public String getDescription() {
         return this.description;
      }

      public void setDescription(String description) {
         this.description = description;
      }

      public LibraryItemsTypes.DeploySpecVmHomeStorage getVmHomeStorage() {
         return this.vmHomeStorage;
      }

      public void setVmHomeStorage(LibraryItemsTypes.DeploySpecVmHomeStorage vmHomeStorage) {
         this.vmHomeStorage = vmHomeStorage;
      }

      public LibraryItemsTypes.DeploySpecDiskStorage getDiskStorage() {
         return this.diskStorage;
      }

      public void setDiskStorage(LibraryItemsTypes.DeploySpecDiskStorage diskStorage) {
         this.diskStorage = diskStorage;
      }

      public Map<String, LibraryItemsTypes.DeploySpecDiskStorage> getDiskStorageOverrides() {
         return this.diskStorageOverrides;
      }

      public void setDiskStorageOverrides(Map<String, LibraryItemsTypes.DeploySpecDiskStorage> diskStorageOverrides) {
         this.diskStorageOverrides = diskStorageOverrides;
      }

      public LibraryItemsTypes.DeployPlacementSpec getPlacement() {
         return this.placement;
      }

      public void setPlacement(LibraryItemsTypes.DeployPlacementSpec placement) {
         this.placement = placement;
      }

      public Boolean getPoweredOn() {
         return this.poweredOn;
      }

      public void setPoweredOn(Boolean poweredOn) {
         this.poweredOn = poweredOn;
      }

      public LibraryItemsTypes.GuestCustomizationSpec getGuestCustomization() {
         return this.guestCustomization;
      }

      public void setGuestCustomization(LibraryItemsTypes.GuestCustomizationSpec guestCustomization) {
         this.guestCustomization = guestCustomization;
      }

      public LibraryItemsTypes.HardwareCustomizationSpec getHardwareCustomization() {
         return this.hardwareCustomization;
      }

      public void setHardwareCustomization(LibraryItemsTypes.HardwareCustomizationSpec hardwareCustomization) {
         this.hardwareCustomization = hardwareCustomization;
      }

      public StructType _getType() {
         return LibraryItemsDefinitions.deploySpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
         structValue.setField("description", BindingsUtil.toDataValue(this.description, this._getType().getField("description")));
         structValue.setField("vm_home_storage", BindingsUtil.toDataValue(this.vmHomeStorage, this._getType().getField("vm_home_storage")));
         structValue.setField("disk_storage", BindingsUtil.toDataValue(this.diskStorage, this._getType().getField("disk_storage")));
         structValue.setField("disk_storage_overrides", BindingsUtil.toDataValue(this.diskStorageOverrides, this._getType().getField("disk_storage_overrides")));
         structValue.setField("placement", BindingsUtil.toDataValue(this.placement, this._getType().getField("placement")));
         structValue.setField("powered_on", BindingsUtil.toDataValue(this.poweredOn, this._getType().getField("powered_on")));
         structValue.setField("guest_customization", BindingsUtil.toDataValue(this.guestCustomization, this._getType().getField("guest_customization")));
         structValue.setField("hardware_customization", BindingsUtil.toDataValue(this.hardwareCustomization, this._getType().getField("hardware_customization")));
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
         return LibraryItemsDefinitions.deploySpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static LibraryItemsTypes.DeploySpec _newInstance(StructValue structValue) {
         return new LibraryItemsTypes.DeploySpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(LibraryItemsDefinitions.deploySpec.getName());
      }

      public static final class Builder {
         private String name;
         private String description;
         private LibraryItemsTypes.DeploySpecVmHomeStorage vmHomeStorage;
         private LibraryItemsTypes.DeploySpecDiskStorage diskStorage;
         private Map<String, LibraryItemsTypes.DeploySpecDiskStorage> diskStorageOverrides;
         private LibraryItemsTypes.DeployPlacementSpec placement;
         private Boolean poweredOn;
         private LibraryItemsTypes.GuestCustomizationSpec guestCustomization;
         private LibraryItemsTypes.HardwareCustomizationSpec hardwareCustomization;

         public Builder(String name) {
            this.name = name;
         }

         public LibraryItemsTypes.DeploySpec.Builder setDescription(String description) {
            this.description = description;
            return this;
         }

         public LibraryItemsTypes.DeploySpec.Builder setVmHomeStorage(LibraryItemsTypes.DeploySpecVmHomeStorage vmHomeStorage) {
            this.vmHomeStorage = vmHomeStorage;
            return this;
         }

         public LibraryItemsTypes.DeploySpec.Builder setDiskStorage(LibraryItemsTypes.DeploySpecDiskStorage diskStorage) {
            this.diskStorage = diskStorage;
            return this;
         }

         public LibraryItemsTypes.DeploySpec.Builder setDiskStorageOverrides(Map<String, LibraryItemsTypes.DeploySpecDiskStorage> diskStorageOverrides) {
            this.diskStorageOverrides = diskStorageOverrides;
            return this;
         }

         public LibraryItemsTypes.DeploySpec.Builder setPlacement(LibraryItemsTypes.DeployPlacementSpec placement) {
            this.placement = placement;
            return this;
         }

         public LibraryItemsTypes.DeploySpec.Builder setPoweredOn(Boolean poweredOn) {
            this.poweredOn = poweredOn;
            return this;
         }

         public LibraryItemsTypes.DeploySpec.Builder setGuestCustomization(LibraryItemsTypes.GuestCustomizationSpec guestCustomization) {
            this.guestCustomization = guestCustomization;
            return this;
         }

         public LibraryItemsTypes.DeploySpec.Builder setHardwareCustomization(LibraryItemsTypes.HardwareCustomizationSpec hardwareCustomization) {
            this.hardwareCustomization = hardwareCustomization;
            return this;
         }

         public LibraryItemsTypes.DeploySpec build() {
            LibraryItemsTypes.DeploySpec result = new LibraryItemsTypes.DeploySpec();
            result.setName(this.name);
            result.setDescription(this.description);
            result.setVmHomeStorage(this.vmHomeStorage);
            result.setDiskStorage(this.diskStorage);
            result.setDiskStorageOverrides(this.diskStorageOverrides);
            result.setPlacement(this.placement);
            result.setPoweredOn(this.poweredOn);
            result.setGuestCustomization(this.guestCustomization);
            result.setHardwareCustomization(this.hardwareCustomization);
            return result;
         }
      }
   }

   public static final class CreateSpecDiskStorage implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String datastore;
      private LibraryItemsTypes.CreateSpecDiskStoragePolicy storagePolicy;
      protected final StructValue __dynamicStructureFields;

      public CreateSpecDiskStorage() {
         this(createEmptyStructValue());
      }

      protected CreateSpecDiskStorage(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getDatastore() {
         return this.datastore;
      }

      public void setDatastore(String datastore) {
         this.datastore = datastore;
      }

      public LibraryItemsTypes.CreateSpecDiskStoragePolicy getStoragePolicy() {
         return this.storagePolicy;
      }

      public void setStoragePolicy(LibraryItemsTypes.CreateSpecDiskStoragePolicy storagePolicy) {
         this.storagePolicy = storagePolicy;
      }

      public StructType _getType() {
         return LibraryItemsDefinitions.createSpecDiskStorage;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("datastore", BindingsUtil.toDataValue(this.datastore, this._getType().getField("datastore")));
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
         return LibraryItemsDefinitions.createSpecDiskStorage;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static LibraryItemsTypes.CreateSpecDiskStorage _newInstance(StructValue structValue) {
         return new LibraryItemsTypes.CreateSpecDiskStorage(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(LibraryItemsDefinitions.createSpecDiskStorage.getName());
      }

      public static final class Builder {
         private String datastore;
         private LibraryItemsTypes.CreateSpecDiskStoragePolicy storagePolicy;

         public LibraryItemsTypes.CreateSpecDiskStorage.Builder setDatastore(String datastore) {
            this.datastore = datastore;
            return this;
         }

         public LibraryItemsTypes.CreateSpecDiskStorage.Builder setStoragePolicy(LibraryItemsTypes.CreateSpecDiskStoragePolicy storagePolicy) {
            this.storagePolicy = storagePolicy;
            return this;
         }

         public LibraryItemsTypes.CreateSpecDiskStorage build() {
            LibraryItemsTypes.CreateSpecDiskStorage result = new LibraryItemsTypes.CreateSpecDiskStorage();
            result.setDatastore(this.datastore);
            result.setStoragePolicy(this.storagePolicy);
            return result;
         }
      }
   }

   public static final class CreateSpecDiskStoragePolicy implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private LibraryItemsTypes.CreateSpecDiskStoragePolicy.Type type;
      private String policy;
      protected final StructValue __dynamicStructureFields;

      public CreateSpecDiskStoragePolicy() {
         this(createEmptyStructValue());
      }

      protected CreateSpecDiskStoragePolicy(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public LibraryItemsTypes.CreateSpecDiskStoragePolicy.Type getType() {
         return this.type;
      }

      public void setType(LibraryItemsTypes.CreateSpecDiskStoragePolicy.Type type) {
         this.type = type;
      }

      public String getPolicy() {
         return this.policy;
      }

      public void setPolicy(String policy) {
         this.policy = policy;
      }

      public StructType _getType() {
         return LibraryItemsDefinitions.createSpecDiskStoragePolicy;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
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
         return LibraryItemsDefinitions.createSpecDiskStoragePolicy;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static LibraryItemsTypes.CreateSpecDiskStoragePolicy _newInstance(StructValue structValue) {
         return new LibraryItemsTypes.CreateSpecDiskStoragePolicy(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(LibraryItemsDefinitions.createSpecDiskStoragePolicy.getName());
      }

      public static final class Builder {
         private LibraryItemsTypes.CreateSpecDiskStoragePolicy.Type type;
         private String policy;

         public Builder(LibraryItemsTypes.CreateSpecDiskStoragePolicy.Type type) {
            this.type = type;
         }

         public LibraryItemsTypes.CreateSpecDiskStoragePolicy.Builder setPolicy(String policy) {
            this.policy = policy;
            return this;
         }

         public LibraryItemsTypes.CreateSpecDiskStoragePolicy build() {
            LibraryItemsTypes.CreateSpecDiskStoragePolicy result = new LibraryItemsTypes.CreateSpecDiskStoragePolicy();
            result.setType(this.type);
            result.setPolicy(this.policy);
            return result;
         }
      }

      public static final class Type extends ApiEnumeration<LibraryItemsTypes.CreateSpecDiskStoragePolicy.Type> {
         public static final LibraryItemsTypes.CreateSpecDiskStoragePolicy.Type USE_SPECIFIED_POLICY = new LibraryItemsTypes.CreateSpecDiskStoragePolicy.Type("USE_SPECIFIED_POLICY");
         private static final long serialVersionUID = 1L;
         private static final LibraryItemsTypes.CreateSpecDiskStoragePolicy.Type[] $VALUES;
         private static final Map<String, LibraryItemsTypes.CreateSpecDiskStoragePolicy.Type> $NAME_TO_VALUE_MAP;

         private Type() {
            super(LibraryItemsTypes.CreateSpecDiskStoragePolicy.Type.Values._UNKNOWN.name());
         }

         private Type(String name) {
            super(name);
         }

         public static LibraryItemsTypes.CreateSpecDiskStoragePolicy.Type[] values() {
            return (LibraryItemsTypes.CreateSpecDiskStoragePolicy.Type[])$VALUES.clone();
         }

         public static LibraryItemsTypes.CreateSpecDiskStoragePolicy.Type valueOf(String name) {
            if (name == null) {
               throw new NullPointerException();
            } else {
               LibraryItemsTypes.CreateSpecDiskStoragePolicy.Type predefined = (LibraryItemsTypes.CreateSpecDiskStoragePolicy.Type)$NAME_TO_VALUE_MAP.get(name);
               return predefined != null ? predefined : new LibraryItemsTypes.CreateSpecDiskStoragePolicy.Type(name);
            }
         }

         public boolean isUnknown() {
            return this.getEnumValue() == LibraryItemsTypes.CreateSpecDiskStoragePolicy.Type.Values._UNKNOWN;
         }

         public LibraryItemsTypes.CreateSpecDiskStoragePolicy.Type.Values getEnumValue() {
            try {
               return LibraryItemsTypes.CreateSpecDiskStoragePolicy.Type.Values.valueOf(this.name());
            } catch (IllegalArgumentException var2) {
               return LibraryItemsTypes.CreateSpecDiskStoragePolicy.Type.Values._UNKNOWN;
            }
         }

         private Object readResolve() {
            return valueOf(this.name());
         }

         static {
            $VALUES = new LibraryItemsTypes.CreateSpecDiskStoragePolicy.Type[]{USE_SPECIFIED_POLICY};
            $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
         }

         public static enum Values {
            USE_SPECIFIED_POLICY,
            _UNKNOWN;
         }
      }
   }

   public static final class CreateSpecVmHomeStorage implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String datastore;
      private LibraryItemsTypes.CreateSpecVmHomeStoragePolicy storagePolicy;
      protected final StructValue __dynamicStructureFields;

      public CreateSpecVmHomeStorage() {
         this(createEmptyStructValue());
      }

      protected CreateSpecVmHomeStorage(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getDatastore() {
         return this.datastore;
      }

      public void setDatastore(String datastore) {
         this.datastore = datastore;
      }

      public LibraryItemsTypes.CreateSpecVmHomeStoragePolicy getStoragePolicy() {
         return this.storagePolicy;
      }

      public void setStoragePolicy(LibraryItemsTypes.CreateSpecVmHomeStoragePolicy storagePolicy) {
         this.storagePolicy = storagePolicy;
      }

      public StructType _getType() {
         return LibraryItemsDefinitions.createSpecVmHomeStorage;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("datastore", BindingsUtil.toDataValue(this.datastore, this._getType().getField("datastore")));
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
         return LibraryItemsDefinitions.createSpecVmHomeStorage;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static LibraryItemsTypes.CreateSpecVmHomeStorage _newInstance(StructValue structValue) {
         return new LibraryItemsTypes.CreateSpecVmHomeStorage(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(LibraryItemsDefinitions.createSpecVmHomeStorage.getName());
      }

      public static final class Builder {
         private String datastore;
         private LibraryItemsTypes.CreateSpecVmHomeStoragePolicy storagePolicy;

         public LibraryItemsTypes.CreateSpecVmHomeStorage.Builder setDatastore(String datastore) {
            this.datastore = datastore;
            return this;
         }

         public LibraryItemsTypes.CreateSpecVmHomeStorage.Builder setStoragePolicy(LibraryItemsTypes.CreateSpecVmHomeStoragePolicy storagePolicy) {
            this.storagePolicy = storagePolicy;
            return this;
         }

         public LibraryItemsTypes.CreateSpecVmHomeStorage build() {
            LibraryItemsTypes.CreateSpecVmHomeStorage result = new LibraryItemsTypes.CreateSpecVmHomeStorage();
            result.setDatastore(this.datastore);
            result.setStoragePolicy(this.storagePolicy);
            return result;
         }
      }
   }

   public static final class CreateSpecVmHomeStoragePolicy implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private LibraryItemsTypes.CreateSpecVmHomeStoragePolicy.Type type;
      private String policy;
      protected final StructValue __dynamicStructureFields;

      public CreateSpecVmHomeStoragePolicy() {
         this(createEmptyStructValue());
      }

      protected CreateSpecVmHomeStoragePolicy(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public LibraryItemsTypes.CreateSpecVmHomeStoragePolicy.Type getType() {
         return this.type;
      }

      public void setType(LibraryItemsTypes.CreateSpecVmHomeStoragePolicy.Type type) {
         this.type = type;
      }

      public String getPolicy() {
         return this.policy;
      }

      public void setPolicy(String policy) {
         this.policy = policy;
      }

      public StructType _getType() {
         return LibraryItemsDefinitions.createSpecVmHomeStoragePolicy;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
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
         return LibraryItemsDefinitions.createSpecVmHomeStoragePolicy;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static LibraryItemsTypes.CreateSpecVmHomeStoragePolicy _newInstance(StructValue structValue) {
         return new LibraryItemsTypes.CreateSpecVmHomeStoragePolicy(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(LibraryItemsDefinitions.createSpecVmHomeStoragePolicy.getName());
      }

      public static final class Builder {
         private LibraryItemsTypes.CreateSpecVmHomeStoragePolicy.Type type;
         private String policy;

         public Builder(LibraryItemsTypes.CreateSpecVmHomeStoragePolicy.Type type) {
            this.type = type;
         }

         public LibraryItemsTypes.CreateSpecVmHomeStoragePolicy.Builder setPolicy(String policy) {
            this.policy = policy;
            return this;
         }

         public LibraryItemsTypes.CreateSpecVmHomeStoragePolicy build() {
            LibraryItemsTypes.CreateSpecVmHomeStoragePolicy result = new LibraryItemsTypes.CreateSpecVmHomeStoragePolicy();
            result.setType(this.type);
            result.setPolicy(this.policy);
            return result;
         }
      }

      public static final class Type extends ApiEnumeration<LibraryItemsTypes.CreateSpecVmHomeStoragePolicy.Type> {
         public static final LibraryItemsTypes.CreateSpecVmHomeStoragePolicy.Type USE_SPECIFIED_POLICY = new LibraryItemsTypes.CreateSpecVmHomeStoragePolicy.Type("USE_SPECIFIED_POLICY");
         private static final long serialVersionUID = 1L;
         private static final LibraryItemsTypes.CreateSpecVmHomeStoragePolicy.Type[] $VALUES;
         private static final Map<String, LibraryItemsTypes.CreateSpecVmHomeStoragePolicy.Type> $NAME_TO_VALUE_MAP;

         private Type() {
            super(LibraryItemsTypes.CreateSpecVmHomeStoragePolicy.Type.Values._UNKNOWN.name());
         }

         private Type(String name) {
            super(name);
         }

         public static LibraryItemsTypes.CreateSpecVmHomeStoragePolicy.Type[] values() {
            return (LibraryItemsTypes.CreateSpecVmHomeStoragePolicy.Type[])$VALUES.clone();
         }

         public static LibraryItemsTypes.CreateSpecVmHomeStoragePolicy.Type valueOf(String name) {
            if (name == null) {
               throw new NullPointerException();
            } else {
               LibraryItemsTypes.CreateSpecVmHomeStoragePolicy.Type predefined = (LibraryItemsTypes.CreateSpecVmHomeStoragePolicy.Type)$NAME_TO_VALUE_MAP.get(name);
               return predefined != null ? predefined : new LibraryItemsTypes.CreateSpecVmHomeStoragePolicy.Type(name);
            }
         }

         public boolean isUnknown() {
            return this.getEnumValue() == LibraryItemsTypes.CreateSpecVmHomeStoragePolicy.Type.Values._UNKNOWN;
         }

         public LibraryItemsTypes.CreateSpecVmHomeStoragePolicy.Type.Values getEnumValue() {
            try {
               return LibraryItemsTypes.CreateSpecVmHomeStoragePolicy.Type.Values.valueOf(this.name());
            } catch (IllegalArgumentException var2) {
               return LibraryItemsTypes.CreateSpecVmHomeStoragePolicy.Type.Values._UNKNOWN;
            }
         }

         private Object readResolve() {
            return valueOf(this.name());
         }

         static {
            $VALUES = new LibraryItemsTypes.CreateSpecVmHomeStoragePolicy.Type[]{USE_SPECIFIED_POLICY};
            $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
         }

         public static enum Values {
            USE_SPECIFIED_POLICY,
            _UNKNOWN;
         }
      }
   }

   public static final class CreatePlacementSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String folder;
      private String resourcePool;
      private String host;
      private String cluster;
      protected final StructValue __dynamicStructureFields;

      public CreatePlacementSpec() {
         this(createEmptyStructValue());
      }

      protected CreatePlacementSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getFolder() {
         return this.folder;
      }

      public void setFolder(String folder) {
         this.folder = folder;
      }

      public String getResourcePool() {
         return this.resourcePool;
      }

      public void setResourcePool(String resourcePool) {
         this.resourcePool = resourcePool;
      }

      public String getHost() {
         return this.host;
      }

      public void setHost(String host) {
         this.host = host;
      }

      public String getCluster() {
         return this.cluster;
      }

      public void setCluster(String cluster) {
         this.cluster = cluster;
      }

      public StructType _getType() {
         return LibraryItemsDefinitions.createPlacementSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("folder", BindingsUtil.toDataValue(this.folder, this._getType().getField("folder")));
         structValue.setField("resource_pool", BindingsUtil.toDataValue(this.resourcePool, this._getType().getField("resource_pool")));
         structValue.setField("host", BindingsUtil.toDataValue(this.host, this._getType().getField("host")));
         structValue.setField("cluster", BindingsUtil.toDataValue(this.cluster, this._getType().getField("cluster")));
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
         return LibraryItemsDefinitions.createPlacementSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static LibraryItemsTypes.CreatePlacementSpec _newInstance(StructValue structValue) {
         return new LibraryItemsTypes.CreatePlacementSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(LibraryItemsDefinitions.createPlacementSpec.getName());
      }

      public static final class Builder {
         private String folder;
         private String resourcePool;
         private String host;
         private String cluster;

         public LibraryItemsTypes.CreatePlacementSpec.Builder setFolder(String folder) {
            this.folder = folder;
            return this;
         }

         public LibraryItemsTypes.CreatePlacementSpec.Builder setResourcePool(String resourcePool) {
            this.resourcePool = resourcePool;
            return this;
         }

         public LibraryItemsTypes.CreatePlacementSpec.Builder setHost(String host) {
            this.host = host;
            return this;
         }

         public LibraryItemsTypes.CreatePlacementSpec.Builder setCluster(String cluster) {
            this.cluster = cluster;
            return this;
         }

         public LibraryItemsTypes.CreatePlacementSpec build() {
            LibraryItemsTypes.CreatePlacementSpec result = new LibraryItemsTypes.CreatePlacementSpec();
            result.setFolder(this.folder);
            result.setResourcePool(this.resourcePool);
            result.setHost(this.host);
            result.setCluster(this.cluster);
            return result;
         }
      }
   }

   public static final class CreateSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String sourceVm;
      private String name;
      private String description;
      private String library;
      private LibraryItemsTypes.CreateSpecVmHomeStorage vmHomeStorage;
      private LibraryItemsTypes.CreateSpecDiskStorage diskStorage;
      private Map<String, LibraryItemsTypes.CreateSpecDiskStorage> diskStorageOverrides;
      private LibraryItemsTypes.CreatePlacementSpec placement;
      protected final StructValue __dynamicStructureFields;

      public CreateSpec() {
         this(createEmptyStructValue());
      }

      protected CreateSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getSourceVm() {
         return this.sourceVm;
      }

      public void setSourceVm(String sourceVm) {
         this.sourceVm = sourceVm;
      }

      public String getName() {
         return this.name;
      }

      public void setName(String name) {
         this.name = name;
      }

      public String getDescription() {
         return this.description;
      }

      public void setDescription(String description) {
         this.description = description;
      }

      public String getLibrary() {
         return this.library;
      }

      public void setLibrary(String library) {
         this.library = library;
      }

      public LibraryItemsTypes.CreateSpecVmHomeStorage getVmHomeStorage() {
         return this.vmHomeStorage;
      }

      public void setVmHomeStorage(LibraryItemsTypes.CreateSpecVmHomeStorage vmHomeStorage) {
         this.vmHomeStorage = vmHomeStorage;
      }

      public LibraryItemsTypes.CreateSpecDiskStorage getDiskStorage() {
         return this.diskStorage;
      }

      public void setDiskStorage(LibraryItemsTypes.CreateSpecDiskStorage diskStorage) {
         this.diskStorage = diskStorage;
      }

      public Map<String, LibraryItemsTypes.CreateSpecDiskStorage> getDiskStorageOverrides() {
         return this.diskStorageOverrides;
      }

      public void setDiskStorageOverrides(Map<String, LibraryItemsTypes.CreateSpecDiskStorage> diskStorageOverrides) {
         this.diskStorageOverrides = diskStorageOverrides;
      }

      public LibraryItemsTypes.CreatePlacementSpec getPlacement() {
         return this.placement;
      }

      public void setPlacement(LibraryItemsTypes.CreatePlacementSpec placement) {
         this.placement = placement;
      }

      public StructType _getType() {
         return LibraryItemsDefinitions.createSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("source_vm", BindingsUtil.toDataValue(this.sourceVm, this._getType().getField("source_vm")));
         structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
         structValue.setField("description", BindingsUtil.toDataValue(this.description, this._getType().getField("description")));
         structValue.setField("library", BindingsUtil.toDataValue(this.library, this._getType().getField("library")));
         structValue.setField("vm_home_storage", BindingsUtil.toDataValue(this.vmHomeStorage, this._getType().getField("vm_home_storage")));
         structValue.setField("disk_storage", BindingsUtil.toDataValue(this.diskStorage, this._getType().getField("disk_storage")));
         structValue.setField("disk_storage_overrides", BindingsUtil.toDataValue(this.diskStorageOverrides, this._getType().getField("disk_storage_overrides")));
         structValue.setField("placement", BindingsUtil.toDataValue(this.placement, this._getType().getField("placement")));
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
         return LibraryItemsDefinitions.createSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static LibraryItemsTypes.CreateSpec _newInstance(StructValue structValue) {
         return new LibraryItemsTypes.CreateSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(LibraryItemsDefinitions.createSpec.getName());
      }

      public static final class Builder {
         private String sourceVm;
         private String name;
         private String description;
         private String library;
         private LibraryItemsTypes.CreateSpecVmHomeStorage vmHomeStorage;
         private LibraryItemsTypes.CreateSpecDiskStorage diskStorage;
         private Map<String, LibraryItemsTypes.CreateSpecDiskStorage> diskStorageOverrides;
         private LibraryItemsTypes.CreatePlacementSpec placement;

         public Builder(String sourceVm, String library) {
            this.sourceVm = sourceVm;
            this.library = library;
         }

         public LibraryItemsTypes.CreateSpec.Builder setName(String name) {
            this.name = name;
            return this;
         }

         public LibraryItemsTypes.CreateSpec.Builder setDescription(String description) {
            this.description = description;
            return this;
         }

         public LibraryItemsTypes.CreateSpec.Builder setVmHomeStorage(LibraryItemsTypes.CreateSpecVmHomeStorage vmHomeStorage) {
            this.vmHomeStorage = vmHomeStorage;
            return this;
         }

         public LibraryItemsTypes.CreateSpec.Builder setDiskStorage(LibraryItemsTypes.CreateSpecDiskStorage diskStorage) {
            this.diskStorage = diskStorage;
            return this;
         }

         public LibraryItemsTypes.CreateSpec.Builder setDiskStorageOverrides(Map<String, LibraryItemsTypes.CreateSpecDiskStorage> diskStorageOverrides) {
            this.diskStorageOverrides = diskStorageOverrides;
            return this;
         }

         public LibraryItemsTypes.CreateSpec.Builder setPlacement(LibraryItemsTypes.CreatePlacementSpec placement) {
            this.placement = placement;
            return this;
         }

         public LibraryItemsTypes.CreateSpec build() {
            LibraryItemsTypes.CreateSpec result = new LibraryItemsTypes.CreateSpec();
            result.setSourceVm(this.sourceVm);
            result.setName(this.name);
            result.setDescription(this.description);
            result.setLibrary(this.library);
            result.setVmHomeStorage(this.vmHomeStorage);
            result.setDiskStorage(this.diskStorage);
            result.setDiskStorageOverrides(this.diskStorageOverrides);
            result.setPlacement(this.placement);
            return result;
         }
      }
   }
}
