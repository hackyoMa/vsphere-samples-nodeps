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

public interface FolderTypes {
   String RESOURCE_TYPE = "Folder";

   public static final class Summary implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String folder;
      private String name;
      private FolderTypes.Type type;
      protected final StructValue __dynamicStructureFields;

      public Summary() {
         this(createEmptyStructValue());
      }

      protected Summary(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getFolder() {
         return this.folder;
      }

      public void setFolder(String folder) {
         this.folder = folder;
      }

      public String getName() {
         return this.name;
      }

      public void setName(String name) {
         this.name = name;
      }

      public FolderTypes.Type getType() {
         return this.type;
      }

      public void setType(FolderTypes.Type type) {
         this.type = type;
      }

      public StructType _getType() {
         return FolderDefinitions.summary;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("folder", BindingsUtil.toDataValue(this.folder, this._getType().getField("folder")));
         structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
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
         return FolderDefinitions.summary;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static FolderTypes.Summary _newInstance(StructValue structValue) {
         return new FolderTypes.Summary(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(FolderDefinitions.summary.getName());
      }

      public static final class Builder {
         private String folder;
         private String name;
         private FolderTypes.Type type;

         public Builder(String folder, String name, FolderTypes.Type type) {
            this.folder = folder;
            this.name = name;
            this.type = type;
         }

         public FolderTypes.Summary build() {
            FolderTypes.Summary result = new FolderTypes.Summary();
            result.setFolder(this.folder);
            result.setName(this.name);
            result.setType(this.type);
            return result;
         }
      }
   }

   public static final class FilterSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private Set<String> folders;
      private Set<String> names;
      private FolderTypes.Type type;
      private Set<String> parentFolders;
      private Set<String> datacenters;
      protected final StructValue __dynamicStructureFields;

      public FilterSpec() {
         this(createEmptyStructValue());
      }

      protected FilterSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public Set<String> getFolders() {
         return this.folders;
      }

      public void setFolders(Set<String> folders) {
         this.folders = folders;
      }

      public Set<String> getNames() {
         return this.names;
      }

      public void setNames(Set<String> names) {
         this.names = names;
      }

      public FolderTypes.Type getType() {
         return this.type;
      }

      public void setType(FolderTypes.Type type) {
         this.type = type;
      }

      public Set<String> getParentFolders() {
         return this.parentFolders;
      }

      public void setParentFolders(Set<String> parentFolders) {
         this.parentFolders = parentFolders;
      }

      public Set<String> getDatacenters() {
         return this.datacenters;
      }

      public void setDatacenters(Set<String> datacenters) {
         this.datacenters = datacenters;
      }

      public StructType _getType() {
         return FolderDefinitions.filterSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("folders", BindingsUtil.toDataValue(this.folders, this._getType().getField("folders")));
         structValue.setField("names", BindingsUtil.toDataValue(this.names, this._getType().getField("names")));
         structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
         structValue.setField("parent_folders", BindingsUtil.toDataValue(this.parentFolders, this._getType().getField("parent_folders")));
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
         return FolderDefinitions.filterSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static FolderTypes.FilterSpec _newInstance(StructValue structValue) {
         return new FolderTypes.FilterSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(FolderDefinitions.filterSpec.getName());
      }

      public static final class Builder {
         private Set<String> folders;
         private Set<String> names;
         private FolderTypes.Type type;
         private Set<String> parentFolders;
         private Set<String> datacenters;

         public FolderTypes.FilterSpec.Builder setFolders(Set<String> folders) {
            this.folders = folders;
            return this;
         }

         public FolderTypes.FilterSpec.Builder setNames(Set<String> names) {
            this.names = names;
            return this;
         }

         public FolderTypes.FilterSpec.Builder setType(FolderTypes.Type type) {
            this.type = type;
            return this;
         }

         public FolderTypes.FilterSpec.Builder setParentFolders(Set<String> parentFolders) {
            this.parentFolders = parentFolders;
            return this;
         }

         public FolderTypes.FilterSpec.Builder setDatacenters(Set<String> datacenters) {
            this.datacenters = datacenters;
            return this;
         }

         public FolderTypes.FilterSpec build() {
            FolderTypes.FilterSpec result = new FolderTypes.FilterSpec();
            result.setFolders(this.folders);
            result.setNames(this.names);
            result.setType(this.type);
            result.setParentFolders(this.parentFolders);
            result.setDatacenters(this.datacenters);
            return result;
         }
      }
   }

   public static final class Type extends ApiEnumeration<FolderTypes.Type> {
      public static final FolderTypes.Type DATACENTER = new FolderTypes.Type("DATACENTER");
      public static final FolderTypes.Type DATASTORE = new FolderTypes.Type("DATASTORE");
      public static final FolderTypes.Type HOST = new FolderTypes.Type("HOST");
      public static final FolderTypes.Type NETWORK = new FolderTypes.Type("NETWORK");
      public static final FolderTypes.Type VIRTUAL_MACHINE = new FolderTypes.Type("VIRTUAL_MACHINE");
      private static final long serialVersionUID = 1L;
      private static final FolderTypes.Type[] $VALUES;
      private static final Map<String, FolderTypes.Type> $NAME_TO_VALUE_MAP;

      private Type() {
         super(FolderTypes.Type.Values._UNKNOWN.name());
      }

      private Type(String name) {
         super(name);
      }

      public static FolderTypes.Type[] values() {
         return (FolderTypes.Type[])$VALUES.clone();
      }

      public static FolderTypes.Type valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            FolderTypes.Type predefined = (FolderTypes.Type)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new FolderTypes.Type(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == FolderTypes.Type.Values._UNKNOWN;
      }

      public FolderTypes.Type.Values getEnumValue() {
         try {
            return FolderTypes.Type.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return FolderTypes.Type.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new FolderTypes.Type[]{DATACENTER, DATASTORE, HOST, NETWORK, VIRTUAL_MACHINE};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         DATACENTER,
         DATASTORE,
         HOST,
         NETWORK,
         VIRTUAL_MACHINE,
         _UNKNOWN;
      }
   }
}
