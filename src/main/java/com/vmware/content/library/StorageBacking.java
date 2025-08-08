package com.vmware.content.library;

import com.vmware.vapi.bindings.ApiEnumeration;
import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.net.URI;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;

public final class StorageBacking implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private StorageBacking.Type type;
   private String datastoreId;
   private URI storageUri;
   protected final StructValue __dynamicStructureFields;

   public StorageBacking() {
      this(createEmptyStructValue());
   }

   protected StorageBacking(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public StorageBacking.Type getType() {
      return this.type;
   }

   public void setType(StorageBacking.Type type) {
      this.type = type;
   }

   public String getDatastoreId() {
      return this.datastoreId;
   }

   public void setDatastoreId(String datastoreId) {
      this.datastoreId = datastoreId;
   }

   public URI getStorageUri() {
      return this.storageUri;
   }

   public void setStorageUri(URI storageUri) {
      this.storageUri = storageUri;
   }

   public StructType _getType() {
      return StructDefinitions.storageBacking;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
      structValue.setField("datastore_id", BindingsUtil.toDataValue(this.datastoreId, this._getType().getField("datastore_id")));
      structValue.setField("storage_uri", BindingsUtil.toDataValue(this.storageUri, this._getType().getField("storage_uri")));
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
      return StructDefinitions.storageBacking;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static StorageBacking _newInstance(StructValue structValue) {
      return new StorageBacking(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.storageBacking.getName());
   }

   public static final class Builder {
      private StorageBacking.Type type;
      private String datastoreId;
      private URI storageUri;

      public StorageBacking.Builder setType(StorageBacking.Type type) {
         this.type = type;
         return this;
      }

      public StorageBacking.Builder setDatastoreId(String datastoreId) {
         this.datastoreId = datastoreId;
         return this;
      }

      public StorageBacking.Builder setStorageUri(URI storageUri) {
         this.storageUri = storageUri;
         return this;
      }

      public StorageBacking build() {
         StorageBacking result = new StorageBacking();
         result.setType(this.type);
         result.setDatastoreId(this.datastoreId);
         result.setStorageUri(this.storageUri);
         return result;
      }
   }

   public static final class Type extends ApiEnumeration<StorageBacking.Type> {
      public static final StorageBacking.Type DATASTORE = new StorageBacking.Type("DATASTORE");
      public static final StorageBacking.Type OTHER = new StorageBacking.Type("OTHER");
      private static final long serialVersionUID = 1L;
      private static final StorageBacking.Type[] $VALUES;
      private static final Map<String, StorageBacking.Type> $NAME_TO_VALUE_MAP;

      private Type() {
         super(StorageBacking.Type.Values._UNKNOWN.name());
      }

      private Type(String name) {
         super(name);
      }

      public static StorageBacking.Type[] values() {
         return (StorageBacking.Type[])$VALUES.clone();
      }

      public static StorageBacking.Type valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            StorageBacking.Type predefined = (StorageBacking.Type)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new StorageBacking.Type(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == StorageBacking.Type.Values._UNKNOWN;
      }

      public StorageBacking.Type.Values getEnumValue() {
         try {
            return StorageBacking.Type.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return StorageBacking.Type.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new StorageBacking.Type[]{DATASTORE, OTHER};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         DATASTORE,
         OTHER,
         _UNKNOWN;
      }
   }
}
