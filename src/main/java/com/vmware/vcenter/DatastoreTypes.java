package com.vmware.vcenter;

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

public interface DatastoreTypes {
   String RESOURCE_TYPE = "Datastore";

   public static final class Summary implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String datastore;
      private String name;
      private DatastoreTypes.Type type;
      private Long freeSpace;
      private Long capacity;
      protected final StructValue __dynamicStructureFields;

      public Summary() {
         this(createEmptyStructValue());
      }

      protected Summary(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getDatastore() {
         return this.datastore;
      }

      public void setDatastore(String datastore) {
         this.datastore = datastore;
      }

      public String getName() {
         return this.name;
      }

      public void setName(String name) {
         this.name = name;
      }

      public DatastoreTypes.Type getType() {
         return this.type;
      }

      public void setType(DatastoreTypes.Type type) {
         this.type = type;
      }

      public Long getFreeSpace() {
         return this.freeSpace;
      }

      public void setFreeSpace(Long freeSpace) {
         this.freeSpace = freeSpace;
      }

      public Long getCapacity() {
         return this.capacity;
      }

      public void setCapacity(Long capacity) {
         this.capacity = capacity;
      }

      public StructType _getType() {
         return DatastoreDefinitions.summary;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("datastore", BindingsUtil.toDataValue(this.datastore, this._getType().getField("datastore")));
         structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
         structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
         structValue.setField("free_space", BindingsUtil.toDataValue(this.freeSpace, this._getType().getField("free_space")));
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
         return DatastoreDefinitions.summary;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static DatastoreTypes.Summary _newInstance(StructValue structValue) {
         return new DatastoreTypes.Summary(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(DatastoreDefinitions.summary.getName());
      }

      public static final class Builder {
         private String datastore;
         private String name;
         private DatastoreTypes.Type type;
         private Long freeSpace;
         private Long capacity;

         public Builder(String datastore, String name, DatastoreTypes.Type type) {
            this.datastore = datastore;
            this.name = name;
            this.type = type;
         }

         public DatastoreTypes.Summary.Builder setFreeSpace(Long freeSpace) {
            this.freeSpace = freeSpace;
            return this;
         }

         public DatastoreTypes.Summary.Builder setCapacity(Long capacity) {
            this.capacity = capacity;
            return this;
         }

         public DatastoreTypes.Summary build() {
            DatastoreTypes.Summary result = new DatastoreTypes.Summary();
            result.setDatastore(this.datastore);
            result.setName(this.name);
            result.setType(this.type);
            result.setFreeSpace(this.freeSpace);
            result.setCapacity(this.capacity);
            return result;
         }
      }
   }

   public static final class FilterSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private Set<String> datastores;
      private Set<String> names;
      private Set<DatastoreTypes.Type> types;
      private Set<String> folders;
      private Set<String> datacenters;
      protected final StructValue __dynamicStructureFields;

      public FilterSpec() {
         this(createEmptyStructValue());
      }

      protected FilterSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public Set<String> getDatastores() {
         return this.datastores;
      }

      public void setDatastores(Set<String> datastores) {
         this.datastores = datastores;
      }

      public Set<String> getNames() {
         return this.names;
      }

      public void setNames(Set<String> names) {
         this.names = names;
      }

      public Set<DatastoreTypes.Type> getTypes() {
         return this.types;
      }

      public void setTypes(Set<DatastoreTypes.Type> types) {
         this.types = types;
      }

      public Set<String> getFolders() {
         return this.folders;
      }

      public void setFolders(Set<String> folders) {
         this.folders = folders;
      }

      public Set<String> getDatacenters() {
         return this.datacenters;
      }

      public void setDatacenters(Set<String> datacenters) {
         this.datacenters = datacenters;
      }

      public StructType _getType() {
         return DatastoreDefinitions.filterSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("datastores", BindingsUtil.toDataValue(this.datastores, this._getType().getField("datastores")));
         structValue.setField("names", BindingsUtil.toDataValue(this.names, this._getType().getField("names")));
         structValue.setField("types", BindingsUtil.toDataValue(this.types, this._getType().getField("types")));
         structValue.setField("folders", BindingsUtil.toDataValue(this.folders, this._getType().getField("folders")));
         structValue.setField("datacenters", BindingsUtil.toDataValue(this.datacenters, this._getType().getField("datacenters")));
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
         return DatastoreDefinitions.filterSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static DatastoreTypes.FilterSpec _newInstance(StructValue structValue) {
         return new DatastoreTypes.FilterSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(DatastoreDefinitions.filterSpec.getName());
      }

      public static final class Builder {
         private Set<String> datastores;
         private Set<String> names;
         private Set<DatastoreTypes.Type> types;
         private Set<String> folders;
         private Set<String> datacenters;

         public DatastoreTypes.FilterSpec.Builder setDatastores(Set<String> datastores) {
            this.datastores = datastores;
            return this;
         }

         public DatastoreTypes.FilterSpec.Builder setNames(Set<String> names) {
            this.names = names;
            return this;
         }

         public DatastoreTypes.FilterSpec.Builder setTypes(Set<DatastoreTypes.Type> types) {
            this.types = types;
            return this;
         }

         public DatastoreTypes.FilterSpec.Builder setFolders(Set<String> folders) {
            this.folders = folders;
            return this;
         }

         public DatastoreTypes.FilterSpec.Builder setDatacenters(Set<String> datacenters) {
            this.datacenters = datacenters;
            return this;
         }

         public DatastoreTypes.FilterSpec build() {
            DatastoreTypes.FilterSpec result = new DatastoreTypes.FilterSpec();
            result.setDatastores(this.datastores);
            result.setNames(this.names);
            result.setTypes(this.types);
            result.setFolders(this.folders);
            result.setDatacenters(this.datacenters);
            return result;
         }
      }
   }

   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String name;
      private DatastoreTypes.Type type;
      private boolean accessible;
      private Long freeSpace;
      private boolean multipleHostAccess;
      private boolean thinProvisioningSupported;
      protected final StructValue __dynamicStructureFields;

      public Info() {
         this(createEmptyStructValue());
      }

      protected Info(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getName() {
         return this.name;
      }

      public void setName(String name) {
         this.name = name;
      }

      public DatastoreTypes.Type getType() {
         return this.type;
      }

      public void setType(DatastoreTypes.Type type) {
         this.type = type;
      }

      public boolean getAccessible() {
         return this.accessible;
      }

      public void setAccessible(boolean accessible) {
         this.accessible = accessible;
      }

      public Long getFreeSpace() {
         return this.freeSpace;
      }

      public void setFreeSpace(Long freeSpace) {
         this.freeSpace = freeSpace;
      }

      public boolean getMultipleHostAccess() {
         return this.multipleHostAccess;
      }

      public void setMultipleHostAccess(boolean multipleHostAccess) {
         this.multipleHostAccess = multipleHostAccess;
      }

      public boolean getThinProvisioningSupported() {
         return this.thinProvisioningSupported;
      }

      public void setThinProvisioningSupported(boolean thinProvisioningSupported) {
         this.thinProvisioningSupported = thinProvisioningSupported;
      }

      public StructType _getType() {
         return DatastoreDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
         structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
         structValue.setField("accessible", BindingsUtil.toDataValue(this.accessible, this._getType().getField("accessible")));
         structValue.setField("free_space", BindingsUtil.toDataValue(this.freeSpace, this._getType().getField("free_space")));
         structValue.setField("multiple_host_access", BindingsUtil.toDataValue(this.multipleHostAccess, this._getType().getField("multiple_host_access")));
         structValue.setField("thin_provisioning_supported", BindingsUtil.toDataValue(this.thinProvisioningSupported, this._getType().getField("thin_provisioning_supported")));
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
         return DatastoreDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static DatastoreTypes.Info _newInstance(StructValue structValue) {
         return new DatastoreTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(DatastoreDefinitions.info.getName());
      }

      public static final class Builder {
         private String name;
         private DatastoreTypes.Type type;
         private boolean accessible;
         private Long freeSpace;
         private boolean multipleHostAccess;
         private boolean thinProvisioningSupported;

         public Builder(String name, DatastoreTypes.Type type, boolean accessible, boolean multipleHostAccess, boolean thinProvisioningSupported) {
            this.name = name;
            this.type = type;
            this.accessible = accessible;
            this.multipleHostAccess = multipleHostAccess;
            this.thinProvisioningSupported = thinProvisioningSupported;
         }

         public DatastoreTypes.Info.Builder setFreeSpace(Long freeSpace) {
            this.freeSpace = freeSpace;
            return this;
         }

         public DatastoreTypes.Info build() {
            DatastoreTypes.Info result = new DatastoreTypes.Info();
            result.setName(this.name);
            result.setType(this.type);
            result.setAccessible(this.accessible);
            result.setFreeSpace(this.freeSpace);
            result.setMultipleHostAccess(this.multipleHostAccess);
            result.setThinProvisioningSupported(this.thinProvisioningSupported);
            return result;
         }
      }
   }

   public static final class Type extends ApiEnumeration<DatastoreTypes.Type> {
      public static final DatastoreTypes.Type VMFS = new DatastoreTypes.Type("VMFS");
      public static final DatastoreTypes.Type NFS = new DatastoreTypes.Type("NFS");
      public static final DatastoreTypes.Type NFS41 = new DatastoreTypes.Type("NFS41");
      public static final DatastoreTypes.Type CIFS = new DatastoreTypes.Type("CIFS");
      public static final DatastoreTypes.Type VSAN = new DatastoreTypes.Type("VSAN");
      public static final DatastoreTypes.Type VFFS = new DatastoreTypes.Type("VFFS");
      public static final DatastoreTypes.Type VVOL = new DatastoreTypes.Type("VVOL");
      private static final long serialVersionUID = 1L;
      private static final DatastoreTypes.Type[] $VALUES;
      private static final Map<String, DatastoreTypes.Type> $NAME_TO_VALUE_MAP;

      private Type() {
         super(DatastoreTypes.Type.Values._UNKNOWN.name());
      }

      private Type(String name) {
         super(name);
      }

      public static DatastoreTypes.Type[] values() {
         return (DatastoreTypes.Type[])$VALUES.clone();
      }

      public static DatastoreTypes.Type valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            DatastoreTypes.Type predefined = (DatastoreTypes.Type)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new DatastoreTypes.Type(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == DatastoreTypes.Type.Values._UNKNOWN;
      }

      public DatastoreTypes.Type.Values getEnumValue() {
         try {
            return DatastoreTypes.Type.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return DatastoreTypes.Type.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new DatastoreTypes.Type[]{VMFS, NFS, NFS41, CIFS, VSAN, VFFS, VVOL};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         VMFS,
         NFS,
         NFS41,
         CIFS,
         VSAN,
         VFFS,
         VVOL,
         _UNKNOWN;
      }
   }
}
