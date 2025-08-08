package com.vmware.content.library.item;

import com.vmware.content.library.StorageBacking;
import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.net.URI;
import java.util.List;
import java.util.Set;
import org.apache.commons.lang.Validate;

public interface StorageTypes {
   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private StorageBacking storageBacking;
      private List<URI> storageUris;
      private FileTypes.ChecksumInfo checksumInfo;
      private String name;
      private long size;
      private boolean cached;
      private String version;
      protected final StructValue __dynamicStructureFields;

      public Info() {
         this(createEmptyStructValue());
      }

      protected Info(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public StorageBacking getStorageBacking() {
         return this.storageBacking;
      }

      public void setStorageBacking(StorageBacking storageBacking) {
         this.storageBacking = storageBacking;
      }

      public List<URI> getStorageUris() {
         return this.storageUris;
      }

      public void setStorageUris(List<URI> storageUris) {
         this.storageUris = storageUris;
      }

      public FileTypes.ChecksumInfo getChecksumInfo() {
         return this.checksumInfo;
      }

      public void setChecksumInfo(FileTypes.ChecksumInfo checksumInfo) {
         this.checksumInfo = checksumInfo;
      }

      public String getName() {
         return this.name;
      }

      public void setName(String name) {
         this.name = name;
      }

      public long getSize() {
         return this.size;
      }

      public void setSize(long size) {
         this.size = size;
      }

      public boolean getCached() {
         return this.cached;
      }

      public void setCached(boolean cached) {
         this.cached = cached;
      }

      public String getVersion() {
         return this.version;
      }

      public void setVersion(String version) {
         this.version = version;
      }

      public StructType _getType() {
         return StorageDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("storage_backing", BindingsUtil.toDataValue(this.storageBacking, this._getType().getField("storage_backing")));
         structValue.setField("storage_uris", BindingsUtil.toDataValue(this.storageUris, this._getType().getField("storage_uris")));
         structValue.setField("checksum_info", BindingsUtil.toDataValue(this.checksumInfo, this._getType().getField("checksum_info")));
         structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
         structValue.setField("size", BindingsUtil.toDataValue(this.size, this._getType().getField("size")));
         structValue.setField("cached", BindingsUtil.toDataValue(this.cached, this._getType().getField("cached")));
         structValue.setField("version", BindingsUtil.toDataValue(this.version, this._getType().getField("version")));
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
         return StorageDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static StorageTypes.Info _newInstance(StructValue structValue) {
         return new StorageTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(StorageDefinitions.info.getName());
      }

      public static final class Builder {
         private StorageBacking storageBacking;
         private List<URI> storageUris;
         private FileTypes.ChecksumInfo checksumInfo;
         private String name;
         private long size;
         private boolean cached;
         private String version;

         public Builder(StorageBacking storageBacking, List<URI> storageUris, String name, long size, boolean cached, String version) {
            this.storageBacking = storageBacking;
            this.storageUris = storageUris;
            this.name = name;
            this.size = size;
            this.cached = cached;
            this.version = version;
         }

         public StorageTypes.Info.Builder setChecksumInfo(FileTypes.ChecksumInfo checksumInfo) {
            this.checksumInfo = checksumInfo;
            return this;
         }

         public StorageTypes.Info build() {
            StorageTypes.Info result = new StorageTypes.Info();
            result.setStorageBacking(this.storageBacking);
            result.setStorageUris(this.storageUris);
            result.setChecksumInfo(this.checksumInfo);
            result.setName(this.name);
            result.setSize(this.size);
            result.setCached(this.cached);
            result.setVersion(this.version);
            return result;
         }
      }
   }
}
