package com.vmware.vcenter;

import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.util.Set;
import org.apache.commons.lang.Validate;

public interface DatacenterTypes {
   String RESOURCE_TYPE = "Datacenter";

   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String name;
      private String datastoreFolder;
      private String hostFolder;
      private String networkFolder;
      private String vmFolder;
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

      public String getDatastoreFolder() {
         return this.datastoreFolder;
      }

      public void setDatastoreFolder(String datastoreFolder) {
         this.datastoreFolder = datastoreFolder;
      }

      public String getHostFolder() {
         return this.hostFolder;
      }

      public void setHostFolder(String hostFolder) {
         this.hostFolder = hostFolder;
      }

      public String getNetworkFolder() {
         return this.networkFolder;
      }

      public void setNetworkFolder(String networkFolder) {
         this.networkFolder = networkFolder;
      }

      public String getVmFolder() {
         return this.vmFolder;
      }

      public void setVmFolder(String vmFolder) {
         this.vmFolder = vmFolder;
      }

      public StructType _getType() {
         return DatacenterDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
         structValue.setField("datastore_folder", BindingsUtil.toDataValue(this.datastoreFolder, this._getType().getField("datastore_folder")));
         structValue.setField("host_folder", BindingsUtil.toDataValue(this.hostFolder, this._getType().getField("host_folder")));
         structValue.setField("network_folder", BindingsUtil.toDataValue(this.networkFolder, this._getType().getField("network_folder")));
         structValue.setField("vm_folder", BindingsUtil.toDataValue(this.vmFolder, this._getType().getField("vm_folder")));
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
         return DatacenterDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static DatacenterTypes.Info _newInstance(StructValue structValue) {
         return new DatacenterTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(DatacenterDefinitions.info.getName());
      }

      public static final class Builder {
         private String name;
         private String datastoreFolder;
         private String hostFolder;
         private String networkFolder;
         private String vmFolder;

         public Builder(String name, String datastoreFolder, String hostFolder, String networkFolder, String vmFolder) {
            this.name = name;
            this.datastoreFolder = datastoreFolder;
            this.hostFolder = hostFolder;
            this.networkFolder = networkFolder;
            this.vmFolder = vmFolder;
         }

         public DatacenterTypes.Info build() {
            DatacenterTypes.Info result = new DatacenterTypes.Info();
            result.setName(this.name);
            result.setDatastoreFolder(this.datastoreFolder);
            result.setHostFolder(this.hostFolder);
            result.setNetworkFolder(this.networkFolder);
            result.setVmFolder(this.vmFolder);
            return result;
         }
      }
   }

   public static final class Summary implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String datacenter;
      private String name;
      protected final StructValue __dynamicStructureFields;

      public Summary() {
         this(createEmptyStructValue());
      }

      protected Summary(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getDatacenter() {
         return this.datacenter;
      }

      public void setDatacenter(String datacenter) {
         this.datacenter = datacenter;
      }

      public String getName() {
         return this.name;
      }

      public void setName(String name) {
         this.name = name;
      }

      public StructType _getType() {
         return DatacenterDefinitions.summary;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("datacenter", BindingsUtil.toDataValue(this.datacenter, this._getType().getField("datacenter")));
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
         return DatacenterDefinitions.summary;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static DatacenterTypes.Summary _newInstance(StructValue structValue) {
         return new DatacenterTypes.Summary(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(DatacenterDefinitions.summary.getName());
      }

      public static final class Builder {
         private String datacenter;
         private String name;

         public Builder(String datacenter, String name) {
            this.datacenter = datacenter;
            this.name = name;
         }

         public DatacenterTypes.Summary build() {
            DatacenterTypes.Summary result = new DatacenterTypes.Summary();
            result.setDatacenter(this.datacenter);
            result.setName(this.name);
            return result;
         }
      }
   }

   public static final class FilterSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private Set<String> datacenters;
      private Set<String> names;
      private Set<String> folders;
      protected final StructValue __dynamicStructureFields;

      public FilterSpec() {
         this(createEmptyStructValue());
      }

      protected FilterSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public Set<String> getDatacenters() {
         return this.datacenters;
      }

      public void setDatacenters(Set<String> datacenters) {
         this.datacenters = datacenters;
      }

      public Set<String> getNames() {
         return this.names;
      }

      public void setNames(Set<String> names) {
         this.names = names;
      }

      public Set<String> getFolders() {
         return this.folders;
      }

      public void setFolders(Set<String> folders) {
         this.folders = folders;
      }

      public StructType _getType() {
         return DatacenterDefinitions.filterSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("datacenters", BindingsUtil.toDataValue(this.datacenters, this._getType().getField("datacenters")));
         structValue.setField("names", BindingsUtil.toDataValue(this.names, this._getType().getField("names")));
         structValue.setField("folders", BindingsUtil.toDataValue(this.folders, this._getType().getField("folders")));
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
         return DatacenterDefinitions.filterSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static DatacenterTypes.FilterSpec _newInstance(StructValue structValue) {
         return new DatacenterTypes.FilterSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(DatacenterDefinitions.filterSpec.getName());
      }

      public static final class Builder {
         private Set<String> datacenters;
         private Set<String> names;
         private Set<String> folders;

         public DatacenterTypes.FilterSpec.Builder setDatacenters(Set<String> datacenters) {
            this.datacenters = datacenters;
            return this;
         }

         public DatacenterTypes.FilterSpec.Builder setNames(Set<String> names) {
            this.names = names;
            return this;
         }

         public DatacenterTypes.FilterSpec.Builder setFolders(Set<String> folders) {
            this.folders = folders;
            return this;
         }

         public DatacenterTypes.FilterSpec build() {
            DatacenterTypes.FilterSpec result = new DatacenterTypes.FilterSpec();
            result.setDatacenters(this.datacenters);
            result.setNames(this.names);
            result.setFolders(this.folders);
            return result;
         }
      }
   }

   public static final class CreateSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String name;
      private String folder;
      protected final StructValue __dynamicStructureFields;

      public CreateSpec() {
         this(createEmptyStructValue());
      }

      protected CreateSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getName() {
         return this.name;
      }

      public void setName(String name) {
         this.name = name;
      }

      public String getFolder() {
         return this.folder;
      }

      public void setFolder(String folder) {
         this.folder = folder;
      }

      public StructType _getType() {
         return DatacenterDefinitions.createSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
         structValue.setField("folder", BindingsUtil.toDataValue(this.folder, this._getType().getField("folder")));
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
         return DatacenterDefinitions.createSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static DatacenterTypes.CreateSpec _newInstance(StructValue structValue) {
         return new DatacenterTypes.CreateSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(DatacenterDefinitions.createSpec.getName());
      }

      public static final class Builder {
         private String name;
         private String folder;

         public Builder(String name) {
            this.name = name;
         }

         public DatacenterTypes.CreateSpec.Builder setFolder(String folder) {
            this.folder = folder;
            return this;
         }

         public DatacenterTypes.CreateSpec build() {
            DatacenterTypes.CreateSpec result = new DatacenterTypes.CreateSpec();
            result.setName(this.name);
            result.setFolder(this.folder);
            return result;
         }
      }
   }
}
