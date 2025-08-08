package com.vmware.content;

import com.vmware.content.library.OptimizationInfo;
import com.vmware.content.library.PublishInfo;
import com.vmware.content.library.StorageBacking;
import com.vmware.content.library.SubscriptionInfo;
import com.vmware.vapi.bindings.ApiEnumeration;
import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.util.Calendar;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;

public final class LibraryModel implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String id;
   private Calendar creationTime;
   private String description;
   private Calendar lastModifiedTime;
   private Calendar lastSyncTime;
   private String name;
   private List<StorageBacking> storageBackings;
   private LibraryModel.LibraryType type;
   private OptimizationInfo optimizationInfo;
   private String version;
   private PublishInfo publishInfo;
   private SubscriptionInfo subscriptionInfo;
   private String serverGuid;
   protected final StructValue __dynamicStructureFields;

   public LibraryModel() {
      this(createEmptyStructValue());
   }

   protected LibraryModel(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getId() {
      return this.id;
   }

   public void setId(String id) {
      this.id = id;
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

   public String getName() {
      return this.name;
   }

   public void setName(String name) {
      this.name = name;
   }

   public List<StorageBacking> getStorageBackings() {
      return this.storageBackings;
   }

   public void setStorageBackings(List<StorageBacking> storageBackings) {
      this.storageBackings = storageBackings;
   }

   public LibraryModel.LibraryType getType() {
      return this.type;
   }

   public void setType(LibraryModel.LibraryType type) {
      this.type = type;
   }

   public OptimizationInfo getOptimizationInfo() {
      return this.optimizationInfo;
   }

   public void setOptimizationInfo(OptimizationInfo optimizationInfo) {
      this.optimizationInfo = optimizationInfo;
   }

   public String getVersion() {
      return this.version;
   }

   public void setVersion(String version) {
      this.version = version;
   }

   public PublishInfo getPublishInfo() {
      return this.publishInfo;
   }

   public void setPublishInfo(PublishInfo publishInfo) {
      this.publishInfo = publishInfo;
   }

   public SubscriptionInfo getSubscriptionInfo() {
      return this.subscriptionInfo;
   }

   public void setSubscriptionInfo(SubscriptionInfo subscriptionInfo) {
      this.subscriptionInfo = subscriptionInfo;
   }

   public String getServerGuid() {
      return this.serverGuid;
   }

   public void setServerGuid(String serverGuid) {
      this.serverGuid = serverGuid;
   }

   public StructType _getType() {
      return StructDefinitions.libraryModel;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("id", BindingsUtil.toDataValue(this.id, this._getType().getField("id")));
      structValue.setField("creation_time", BindingsUtil.toDataValue(this.creationTime, this._getType().getField("creation_time")));
      structValue.setField("description", BindingsUtil.toDataValue(this.description, this._getType().getField("description")));
      structValue.setField("last_modified_time", BindingsUtil.toDataValue(this.lastModifiedTime, this._getType().getField("last_modified_time")));
      structValue.setField("last_sync_time", BindingsUtil.toDataValue(this.lastSyncTime, this._getType().getField("last_sync_time")));
      structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
      structValue.setField("storage_backings", BindingsUtil.toDataValue(this.storageBackings, this._getType().getField("storage_backings")));
      structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
      structValue.setField("optimization_info", BindingsUtil.toDataValue(this.optimizationInfo, this._getType().getField("optimization_info")));
      structValue.setField("version", BindingsUtil.toDataValue(this.version, this._getType().getField("version")));
      structValue.setField("publish_info", BindingsUtil.toDataValue(this.publishInfo, this._getType().getField("publish_info")));
      structValue.setField("subscription_info", BindingsUtil.toDataValue(this.subscriptionInfo, this._getType().getField("subscription_info")));
      structValue.setField("server_guid", BindingsUtil.toDataValue(this.serverGuid, this._getType().getField("server_guid")));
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
      return StructDefinitions.libraryModel;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static LibraryModel _newInstance(StructValue structValue) {
      return new LibraryModel(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.libraryModel.getName());
   }

   public static final class Builder {
      private String id;
      private Calendar creationTime;
      private String description;
      private Calendar lastModifiedTime;
      private Calendar lastSyncTime;
      private String name;
      private List<StorageBacking> storageBackings;
      private LibraryModel.LibraryType type;
      private OptimizationInfo optimizationInfo;
      private String version;
      private PublishInfo publishInfo;
      private SubscriptionInfo subscriptionInfo;
      private String serverGuid;

      public LibraryModel.Builder setId(String id) {
         this.id = id;
         return this;
      }

      public LibraryModel.Builder setCreationTime(Calendar creationTime) {
         this.creationTime = creationTime;
         return this;
      }

      public LibraryModel.Builder setDescription(String description) {
         this.description = description;
         return this;
      }

      public LibraryModel.Builder setLastModifiedTime(Calendar lastModifiedTime) {
         this.lastModifiedTime = lastModifiedTime;
         return this;
      }

      public LibraryModel.Builder setLastSyncTime(Calendar lastSyncTime) {
         this.lastSyncTime = lastSyncTime;
         return this;
      }

      public LibraryModel.Builder setName(String name) {
         this.name = name;
         return this;
      }

      public LibraryModel.Builder setStorageBackings(List<StorageBacking> storageBackings) {
         this.storageBackings = storageBackings;
         return this;
      }

      public LibraryModel.Builder setType(LibraryModel.LibraryType type) {
         this.type = type;
         return this;
      }

      public LibraryModel.Builder setOptimizationInfo(OptimizationInfo optimizationInfo) {
         this.optimizationInfo = optimizationInfo;
         return this;
      }

      public LibraryModel.Builder setVersion(String version) {
         this.version = version;
         return this;
      }

      public LibraryModel.Builder setPublishInfo(PublishInfo publishInfo) {
         this.publishInfo = publishInfo;
         return this;
      }

      public LibraryModel.Builder setSubscriptionInfo(SubscriptionInfo subscriptionInfo) {
         this.subscriptionInfo = subscriptionInfo;
         return this;
      }

      public LibraryModel.Builder setServerGuid(String serverGuid) {
         this.serverGuid = serverGuid;
         return this;
      }

      public LibraryModel build() {
         LibraryModel result = new LibraryModel();
         result.setId(this.id);
         result.setCreationTime(this.creationTime);
         result.setDescription(this.description);
         result.setLastModifiedTime(this.lastModifiedTime);
         result.setLastSyncTime(this.lastSyncTime);
         result.setName(this.name);
         result.setStorageBackings(this.storageBackings);
         result.setType(this.type);
         result.setOptimizationInfo(this.optimizationInfo);
         result.setVersion(this.version);
         result.setPublishInfo(this.publishInfo);
         result.setSubscriptionInfo(this.subscriptionInfo);
         result.setServerGuid(this.serverGuid);
         return result;
      }
   }

   public static final class LibraryType extends ApiEnumeration<LibraryModel.LibraryType> {
      public static final LibraryModel.LibraryType LOCAL = new LibraryModel.LibraryType("LOCAL");
      public static final LibraryModel.LibraryType SUBSCRIBED = new LibraryModel.LibraryType("SUBSCRIBED");
      private static final long serialVersionUID = 1L;
      private static final LibraryModel.LibraryType[] $VALUES;
      private static final Map<String, LibraryModel.LibraryType> $NAME_TO_VALUE_MAP;

      private LibraryType() {
         super(LibraryModel.LibraryType.Values._UNKNOWN.name());
      }

      private LibraryType(String name) {
         super(name);
      }

      public static LibraryModel.LibraryType[] values() {
         return (LibraryModel.LibraryType[])$VALUES.clone();
      }

      public static LibraryModel.LibraryType valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            LibraryModel.LibraryType predefined = (LibraryModel.LibraryType)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new LibraryModel.LibraryType(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == LibraryModel.LibraryType.Values._UNKNOWN;
      }

      public LibraryModel.LibraryType.Values getEnumValue() {
         try {
            return LibraryModel.LibraryType.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return LibraryModel.LibraryType.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new LibraryModel.LibraryType[]{LOCAL, SUBSCRIBED};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         LOCAL,
         SUBSCRIBED,
         _UNKNOWN;
      }
   }
}
