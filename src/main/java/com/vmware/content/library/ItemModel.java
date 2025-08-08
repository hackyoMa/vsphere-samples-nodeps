package com.vmware.content.library;

import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.util.Calendar;
import java.util.Set;
import org.apache.commons.lang.Validate;

public final class ItemModel implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String id;
   private String libraryId;
   private String contentVersion;
   private Calendar creationTime;
   private String description;
   private Calendar lastModifiedTime;
   private Calendar lastSyncTime;
   private String metadataVersion;
   private String name;
   private Boolean cached;
   private Long size;
   private String type;
   private String version;
   private String sourceId;
   protected final StructValue __dynamicStructureFields;

   public ItemModel() {
      this(createEmptyStructValue());
   }

   protected ItemModel(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getId() {
      return this.id;
   }

   public void setId(String id) {
      this.id = id;
   }

   public String getLibraryId() {
      return this.libraryId;
   }

   public void setLibraryId(String libraryId) {
      this.libraryId = libraryId;
   }

   public String getContentVersion() {
      return this.contentVersion;
   }

   public void setContentVersion(String contentVersion) {
      this.contentVersion = contentVersion;
   }

   public Calendar getCreationTime() {
      return this.creationTime;
   }

   public void setCreationTime(Calendar creationTime) {
      this.creationTime = creationTime;
   }

   public String getDescription() {
      return this.description;
   }

   public void setDescription(String description) {
      this.description = description;
   }

   public Calendar getLastModifiedTime() {
      return this.lastModifiedTime;
   }

   public void setLastModifiedTime(Calendar lastModifiedTime) {
      this.lastModifiedTime = lastModifiedTime;
   }

   public Calendar getLastSyncTime() {
      return this.lastSyncTime;
   }

   public void setLastSyncTime(Calendar lastSyncTime) {
      this.lastSyncTime = lastSyncTime;
   }

   public String getMetadataVersion() {
      return this.metadataVersion;
   }

   public void setMetadataVersion(String metadataVersion) {
      this.metadataVersion = metadataVersion;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String name) {
      this.name = name;
   }

   public Boolean getCached() {
      return this.cached;
   }

   public void setCached(Boolean cached) {
      this.cached = cached;
   }

   public Long getSize() {
      return this.size;
   }

   public void setSize(Long size) {
      this.size = size;
   }

   public String getType() {
      return this.type;
   }

   public void setType(String type) {
      this.type = type;
   }

   public String getVersion() {
      return this.version;
   }

   public void setVersion(String version) {
      this.version = version;
   }

   public String getSourceId() {
      return this.sourceId;
   }

   public void setSourceId(String sourceId) {
      this.sourceId = sourceId;
   }

   public StructType _getType() {
      return StructDefinitions.itemModel;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("id", BindingsUtil.toDataValue(this.id, this._getType().getField("id")));
      structValue.setField("library_id", BindingsUtil.toDataValue(this.libraryId, this._getType().getField("library_id")));
      structValue.setField("content_version", BindingsUtil.toDataValue(this.contentVersion, this._getType().getField("content_version")));
      structValue.setField("creation_time", BindingsUtil.toDataValue(this.creationTime, this._getType().getField("creation_time")));
      structValue.setField("description", BindingsUtil.toDataValue(this.description, this._getType().getField("description")));
      structValue.setField("last_modified_time", BindingsUtil.toDataValue(this.lastModifiedTime, this._getType().getField("last_modified_time")));
      structValue.setField("last_sync_time", BindingsUtil.toDataValue(this.lastSyncTime, this._getType().getField("last_sync_time")));
      structValue.setField("metadata_version", BindingsUtil.toDataValue(this.metadataVersion, this._getType().getField("metadata_version")));
      structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
      structValue.setField("cached", BindingsUtil.toDataValue(this.cached, this._getType().getField("cached")));
      structValue.setField("size", BindingsUtil.toDataValue(this.size, this._getType().getField("size")));
      structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
      structValue.setField("version", BindingsUtil.toDataValue(this.version, this._getType().getField("version")));
      structValue.setField("source_id", BindingsUtil.toDataValue(this.sourceId, this._getType().getField("source_id")));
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
      return StructDefinitions.itemModel;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static ItemModel _newInstance(StructValue structValue) {
      return new ItemModel(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.itemModel.getName());
   }

   public static final class Builder {
      private String id;
      private String libraryId;
      private String contentVersion;
      private Calendar creationTime;
      private String description;
      private Calendar lastModifiedTime;
      private Calendar lastSyncTime;
      private String metadataVersion;
      private String name;
      private Boolean cached;
      private Long size;
      private String type;
      private String version;
      private String sourceId;

      public ItemModel.Builder setId(String id) {
         this.id = id;
         return this;
      }

      public ItemModel.Builder setLibraryId(String libraryId) {
         this.libraryId = libraryId;
         return this;
      }

      public ItemModel.Builder setContentVersion(String contentVersion) {
         this.contentVersion = contentVersion;
         return this;
      }

      public ItemModel.Builder setCreationTime(Calendar creationTime) {
         this.creationTime = creationTime;
         return this;
      }

      public ItemModel.Builder setDescription(String description) {
         this.description = description;
         return this;
      }

      public ItemModel.Builder setLastModifiedTime(Calendar lastModifiedTime) {
         this.lastModifiedTime = lastModifiedTime;
         return this;
      }

      public ItemModel.Builder setLastSyncTime(Calendar lastSyncTime) {
         this.lastSyncTime = lastSyncTime;
         return this;
      }

      public ItemModel.Builder setMetadataVersion(String metadataVersion) {
         this.metadataVersion = metadataVersion;
         return this;
      }

      public ItemModel.Builder setName(String name) {
         this.name = name;
         return this;
      }

      public ItemModel.Builder setCached(Boolean cached) {
         this.cached = cached;
         return this;
      }

      public ItemModel.Builder setSize(Long size) {
         this.size = size;
         return this;
      }

      public ItemModel.Builder setType(String type) {
         this.type = type;
         return this;
      }

      public ItemModel.Builder setVersion(String version) {
         this.version = version;
         return this;
      }

      public ItemModel.Builder setSourceId(String sourceId) {
         this.sourceId = sourceId;
         return this;
      }

      public ItemModel build() {
         ItemModel result = new ItemModel();
         result.setId(this.id);
         result.setLibraryId(this.libraryId);
         result.setContentVersion(this.contentVersion);
         result.setCreationTime(this.creationTime);
         result.setDescription(this.description);
         result.setLastModifiedTime(this.lastModifiedTime);
         result.setLastSyncTime(this.lastSyncTime);
         result.setMetadataVersion(this.metadataVersion);
         result.setName(this.name);
         result.setCached(this.cached);
         result.setSize(this.size);
         result.setType(this.type);
         result.setVersion(this.version);
         result.setSourceId(this.sourceId);
         return result;
      }
   }
}
