package com.vmware.vcenter.ovf;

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

public interface LibraryItemTypes {
   String[] DEPLOYABLE = new String[]{"VirtualMachine", "VirtualApp"};

   public static final class CreateResult implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private boolean succeeded;
      private String ovfLibraryItemId;
      private LibraryItemTypes.ResultInfo error;
      protected final StructValue __dynamicStructureFields;

      public CreateResult() {
         this(createEmptyStructValue());
      }

      protected CreateResult(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public boolean getSucceeded() {
         return this.succeeded;
      }

      public void setSucceeded(boolean succeeded) {
         this.succeeded = succeeded;
      }

      public String getOvfLibraryItemId() {
         return this.ovfLibraryItemId;
      }

      public void setOvfLibraryItemId(String ovfLibraryItemId) {
         this.ovfLibraryItemId = ovfLibraryItemId;
      }

      public LibraryItemTypes.ResultInfo getError() {
         return this.error;
      }

      public void setError(LibraryItemTypes.ResultInfo error) {
         this.error = error;
      }

      public StructType _getType() {
         return LibraryItemDefinitions.createResult;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("succeeded", BindingsUtil.toDataValue(this.succeeded, this._getType().getField("succeeded")));
         structValue.setField("ovf_library_item_id", BindingsUtil.toDataValue(this.ovfLibraryItemId, this._getType().getField("ovf_library_item_id")));
         structValue.setField("error", BindingsUtil.toDataValue(this.error, this._getType().getField("error")));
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
         return LibraryItemDefinitions.createResult;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static LibraryItemTypes.CreateResult _newInstance(StructValue structValue) {
         return new LibraryItemTypes.CreateResult(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(LibraryItemDefinitions.createResult.getName());
      }

      public static final class Builder {
         private boolean succeeded;
         private String ovfLibraryItemId;
         private LibraryItemTypes.ResultInfo error;

         public Builder(boolean succeeded) {
            this.succeeded = succeeded;
         }

         public LibraryItemTypes.CreateResult.Builder setOvfLibraryItemId(String ovfLibraryItemId) {
            this.ovfLibraryItemId = ovfLibraryItemId;
            return this;
         }

         public LibraryItemTypes.CreateResult.Builder setError(LibraryItemTypes.ResultInfo error) {
            this.error = error;
            return this;
         }

         public LibraryItemTypes.CreateResult build() {
            LibraryItemTypes.CreateResult result = new LibraryItemTypes.CreateResult();
            result.setSucceeded(this.succeeded);
            result.setOvfLibraryItemId(this.ovfLibraryItemId);
            result.setError(this.error);
            return result;
         }
      }
   }

   public static final class CreateSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String name;
      private String description;
      private List<String> flags;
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

      public String getDescription() {
         return this.description;
      }

      public void setDescription(String description) {
         this.description = description;
      }

      public List<String> getFlags() {
         return this.flags;
      }

      public void setFlags(List<String> flags) {
         this.flags = flags;
      }

      public StructType _getType() {
         return LibraryItemDefinitions.createSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
         structValue.setField("description", BindingsUtil.toDataValue(this.description, this._getType().getField("description")));
         structValue.setField("flags", BindingsUtil.toDataValue(this.flags, this._getType().getField("flags")));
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
         return LibraryItemDefinitions.createSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static LibraryItemTypes.CreateSpec _newInstance(StructValue structValue) {
         return new LibraryItemTypes.CreateSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(LibraryItemDefinitions.createSpec.getName());
      }

      public static final class Builder {
         private String name;
         private String description;
         private List<String> flags;

         public LibraryItemTypes.CreateSpec.Builder setName(String name) {
            this.name = name;
            return this;
         }

         public LibraryItemTypes.CreateSpec.Builder setDescription(String description) {
            this.description = description;
            return this;
         }

         public LibraryItemTypes.CreateSpec.Builder setFlags(List<String> flags) {
            this.flags = flags;
            return this;
         }

         public LibraryItemTypes.CreateSpec build() {
            LibraryItemTypes.CreateSpec result = new LibraryItemTypes.CreateSpec();
            result.setName(this.name);
            result.setDescription(this.description);
            result.setFlags(this.flags);
            return result;
         }
      }
   }

   public static final class CreateTarget implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String libraryId;
      private String libraryItemId;
      protected final StructValue __dynamicStructureFields;

      public CreateTarget() {
         this(createEmptyStructValue());
      }

      protected CreateTarget(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getLibraryId() {
         return this.libraryId;
      }

      public void setLibraryId(String libraryId) {
         this.libraryId = libraryId;
      }

      public String getLibraryItemId() {
         return this.libraryItemId;
      }

      public void setLibraryItemId(String libraryItemId) {
         this.libraryItemId = libraryItemId;
      }

      public StructType _getType() {
         return LibraryItemDefinitions.createTarget;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("library_id", BindingsUtil.toDataValue(this.libraryId, this._getType().getField("library_id")));
         structValue.setField("library_item_id", BindingsUtil.toDataValue(this.libraryItemId, this._getType().getField("library_item_id")));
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
         return LibraryItemDefinitions.createTarget;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static LibraryItemTypes.CreateTarget _newInstance(StructValue structValue) {
         return new LibraryItemTypes.CreateTarget(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(LibraryItemDefinitions.createTarget.getName());
      }

      public static final class Builder {
         private String libraryId;
         private String libraryItemId;

         public LibraryItemTypes.CreateTarget.Builder setLibraryId(String libraryId) {
            this.libraryId = libraryId;
            return this;
         }

         public LibraryItemTypes.CreateTarget.Builder setLibraryItemId(String libraryItemId) {
            this.libraryItemId = libraryItemId;
            return this;
         }

         public LibraryItemTypes.CreateTarget build() {
            LibraryItemTypes.CreateTarget result = new LibraryItemTypes.CreateTarget();
            result.setLibraryId(this.libraryId);
            result.setLibraryItemId(this.libraryItemId);
            return result;
         }
      }
   }

   public static final class OvfSummary implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String name;
      private String annotation;
      private List<String> eULAs;
      private List<String> networks;
      private List<String> storageGroups;
      private List<Structure> additionalParams;
      protected final StructValue __dynamicStructureFields;

      public OvfSummary() {
         this(createEmptyStructValue());
      }

      protected OvfSummary(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getName() {
         return this.name;
      }

      public void setName(String name) {
         this.name = name;
      }

      public String getAnnotation() {
         return this.annotation;
      }

      public void setAnnotation(String annotation) {
         this.annotation = annotation;
      }

      public List<String> getEULAs() {
         return this.eULAs;
      }

      public void setEULAs(List<String> eULAs) {
         this.eULAs = eULAs;
      }

      public List<String> getNetworks() {
         return this.networks;
      }

      public void setNetworks(List<String> networks) {
         this.networks = networks;
      }

      public List<String> getStorageGroups() {
         return this.storageGroups;
      }

      public void setStorageGroups(List<String> storageGroups) {
         this.storageGroups = storageGroups;
      }

      public List<Structure> getAdditionalParams() {
         return this.additionalParams;
      }

      public void setAdditionalParams(List<Structure> additionalParams) {
         this.additionalParams = additionalParams;
      }

      public StructType _getType() {
         return LibraryItemDefinitions.ovfSummary;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
         structValue.setField("annotation", BindingsUtil.toDataValue(this.annotation, this._getType().getField("annotation")));
         structValue.setField("EULAs", BindingsUtil.toDataValue(this.eULAs, this._getType().getField("EULAs")));
         structValue.setField("networks", BindingsUtil.toDataValue(this.networks, this._getType().getField("networks")));
         structValue.setField("storage_groups", BindingsUtil.toDataValue(this.storageGroups, this._getType().getField("storage_groups")));
         structValue.setField("additional_params", BindingsUtil.toDataValue(this.additionalParams, this._getType().getField("additional_params")));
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
         return LibraryItemDefinitions.ovfSummary;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static LibraryItemTypes.OvfSummary _newInstance(StructValue structValue) {
         return new LibraryItemTypes.OvfSummary(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(LibraryItemDefinitions.ovfSummary.getName());
      }

      public static final class Builder {
         private String name;
         private String annotation;
         private List<String> eULAs;
         private List<String> networks;
         private List<String> storageGroups;
         private List<Structure> additionalParams;

         public Builder(List<String> eULAs) {
            this.eULAs = eULAs;
         }

         public LibraryItemTypes.OvfSummary.Builder setName(String name) {
            this.name = name;
            return this;
         }

         public LibraryItemTypes.OvfSummary.Builder setAnnotation(String annotation) {
            this.annotation = annotation;
            return this;
         }

         public LibraryItemTypes.OvfSummary.Builder setNetworks(List<String> networks) {
            this.networks = networks;
            return this;
         }

         public LibraryItemTypes.OvfSummary.Builder setStorageGroups(List<String> storageGroups) {
            this.storageGroups = storageGroups;
            return this;
         }

         public LibraryItemTypes.OvfSummary.Builder setAdditionalParams(List<Structure> additionalParams) {
            this.additionalParams = additionalParams;
            return this;
         }

         public LibraryItemTypes.OvfSummary build() {
            LibraryItemTypes.OvfSummary result = new LibraryItemTypes.OvfSummary();
            result.setName(this.name);
            result.setAnnotation(this.annotation);
            result.setEULAs(this.eULAs);
            result.setNetworks(this.networks);
            result.setStorageGroups(this.storageGroups);
            result.setAdditionalParams(this.additionalParams);
            return result;
         }
      }
   }

   public static final class DeploymentTarget implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String resourcePoolId;
      private String hostId;
      private String folderId;
      protected final StructValue __dynamicStructureFields;

      public DeploymentTarget() {
         this(createEmptyStructValue());
      }

      protected DeploymentTarget(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getResourcePoolId() {
         return this.resourcePoolId;
      }

      public void setResourcePoolId(String resourcePoolId) {
         this.resourcePoolId = resourcePoolId;
      }

      public String getHostId() {
         return this.hostId;
      }

      public void setHostId(String hostId) {
         this.hostId = hostId;
      }

      public String getFolderId() {
         return this.folderId;
      }

      public void setFolderId(String folderId) {
         this.folderId = folderId;
      }

      public StructType _getType() {
         return LibraryItemDefinitions.deploymentTarget;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("resource_pool_id", BindingsUtil.toDataValue(this.resourcePoolId, this._getType().getField("resource_pool_id")));
         structValue.setField("host_id", BindingsUtil.toDataValue(this.hostId, this._getType().getField("host_id")));
         structValue.setField("folder_id", BindingsUtil.toDataValue(this.folderId, this._getType().getField("folder_id")));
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
         return LibraryItemDefinitions.deploymentTarget;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static LibraryItemTypes.DeploymentTarget _newInstance(StructValue structValue) {
         return new LibraryItemTypes.DeploymentTarget(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(LibraryItemDefinitions.deploymentTarget.getName());
      }

      public static final class Builder {
         private String resourcePoolId;
         private String hostId;
         private String folderId;

         public Builder(String resourcePoolId) {
            this.resourcePoolId = resourcePoolId;
         }

         public LibraryItemTypes.DeploymentTarget.Builder setHostId(String hostId) {
            this.hostId = hostId;
            return this;
         }

         public LibraryItemTypes.DeploymentTarget.Builder setFolderId(String folderId) {
            this.folderId = folderId;
            return this;
         }

         public LibraryItemTypes.DeploymentTarget build() {
            LibraryItemTypes.DeploymentTarget result = new LibraryItemTypes.DeploymentTarget();
            result.setResourcePoolId(this.resourcePoolId);
            result.setHostId(this.hostId);
            result.setFolderId(this.folderId);
            return result;
         }
      }
   }

   public static final class DeploymentResult implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private boolean succeeded;
      private LibraryItemTypes.DeployableIdentity resourceId;
      private LibraryItemTypes.ResultInfo error;
      protected final StructValue __dynamicStructureFields;

      public DeploymentResult() {
         this(createEmptyStructValue());
      }

      protected DeploymentResult(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public boolean getSucceeded() {
         return this.succeeded;
      }

      public void setSucceeded(boolean succeeded) {
         this.succeeded = succeeded;
      }

      public LibraryItemTypes.DeployableIdentity getResourceId() {
         return this.resourceId;
      }

      public void setResourceId(LibraryItemTypes.DeployableIdentity resourceId) {
         this.resourceId = resourceId;
      }

      public LibraryItemTypes.ResultInfo getError() {
         return this.error;
      }

      public void setError(LibraryItemTypes.ResultInfo error) {
         this.error = error;
      }

      public StructType _getType() {
         return LibraryItemDefinitions.deploymentResult;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("succeeded", BindingsUtil.toDataValue(this.succeeded, this._getType().getField("succeeded")));
         structValue.setField("resource_id", BindingsUtil.toDataValue(this.resourceId, this._getType().getField("resource_id")));
         structValue.setField("error", BindingsUtil.toDataValue(this.error, this._getType().getField("error")));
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
         return LibraryItemDefinitions.deploymentResult;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static LibraryItemTypes.DeploymentResult _newInstance(StructValue structValue) {
         return new LibraryItemTypes.DeploymentResult(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(LibraryItemDefinitions.deploymentResult.getName());
      }

      public static final class Builder {
         private boolean succeeded;
         private LibraryItemTypes.DeployableIdentity resourceId;
         private LibraryItemTypes.ResultInfo error;

         public Builder(boolean succeeded) {
            this.succeeded = succeeded;
         }

         public LibraryItemTypes.DeploymentResult.Builder setResourceId(LibraryItemTypes.DeployableIdentity resourceId) {
            this.resourceId = resourceId;
            return this;
         }

         public LibraryItemTypes.DeploymentResult.Builder setError(LibraryItemTypes.ResultInfo error) {
            this.error = error;
            return this;
         }

         public LibraryItemTypes.DeploymentResult build() {
            LibraryItemTypes.DeploymentResult result = new LibraryItemTypes.DeploymentResult();
            result.setSucceeded(this.succeeded);
            result.setResourceId(this.resourceId);
            result.setError(this.error);
            return result;
         }
      }
   }

   public static final class ResultInfo implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private List<OvfError> errors;
      private List<OvfWarning> warnings;
      private List<OvfInfo> information;
      protected final StructValue __dynamicStructureFields;

      public ResultInfo() {
         this(createEmptyStructValue());
      }

      protected ResultInfo(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public List<OvfError> getErrors() {
         return this.errors;
      }

      public void setErrors(List<OvfError> errors) {
         this.errors = errors;
      }

      public List<OvfWarning> getWarnings() {
         return this.warnings;
      }

      public void setWarnings(List<OvfWarning> warnings) {
         this.warnings = warnings;
      }

      public List<OvfInfo> getInformation() {
         return this.information;
      }

      public void setInformation(List<OvfInfo> information) {
         this.information = information;
      }

      public StructType _getType() {
         return LibraryItemDefinitions.resultInfo;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("errors", BindingsUtil.toDataValue(this.errors, this._getType().getField("errors")));
         structValue.setField("warnings", BindingsUtil.toDataValue(this.warnings, this._getType().getField("warnings")));
         structValue.setField("information", BindingsUtil.toDataValue(this.information, this._getType().getField("information")));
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
         return LibraryItemDefinitions.resultInfo;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static LibraryItemTypes.ResultInfo _newInstance(StructValue structValue) {
         return new LibraryItemTypes.ResultInfo(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(LibraryItemDefinitions.resultInfo.getName());
      }

      public static final class Builder {
         private List<OvfError> errors;
         private List<OvfWarning> warnings;
         private List<OvfInfo> information;

         public Builder(List<OvfError> errors, List<OvfWarning> warnings, List<OvfInfo> information) {
            this.errors = errors;
            this.warnings = warnings;
            this.information = information;
         }

         public LibraryItemTypes.ResultInfo build() {
            LibraryItemTypes.ResultInfo result = new LibraryItemTypes.ResultInfo();
            result.setErrors(this.errors);
            result.setWarnings(this.warnings);
            result.setInformation(this.information);
            return result;
         }
      }
   }

   public static final class StorageGroupMapping implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private LibraryItemTypes.StorageGroupMapping.Type type;
      private String datastoreId;
      private String storageProfileId;
      private DiskProvisioningType provisioning;
      protected final StructValue __dynamicStructureFields;

      public StorageGroupMapping() {
         this(createEmptyStructValue());
      }

      protected StorageGroupMapping(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public LibraryItemTypes.StorageGroupMapping.Type getType() {
         return this.type;
      }

      public void setType(LibraryItemTypes.StorageGroupMapping.Type type) {
         this.type = type;
      }

      public String getDatastoreId() {
         return this.datastoreId;
      }

      public void setDatastoreId(String datastoreId) {
         this.datastoreId = datastoreId;
      }

      public String getStorageProfileId() {
         return this.storageProfileId;
      }

      public void setStorageProfileId(String storageProfileId) {
         this.storageProfileId = storageProfileId;
      }

      public DiskProvisioningType getProvisioning() {
         return this.provisioning;
      }

      public void setProvisioning(DiskProvisioningType provisioning) {
         this.provisioning = provisioning;
      }

      public StructType _getType() {
         return LibraryItemDefinitions.storageGroupMapping;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
         structValue.setField("datastore_id", BindingsUtil.toDataValue(this.datastoreId, this._getType().getField("datastore_id")));
         structValue.setField("storage_profile_id", BindingsUtil.toDataValue(this.storageProfileId, this._getType().getField("storage_profile_id")));
         structValue.setField("provisioning", BindingsUtil.toDataValue(this.provisioning, this._getType().getField("provisioning")));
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
         return LibraryItemDefinitions.storageGroupMapping;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static LibraryItemTypes.StorageGroupMapping _newInstance(StructValue structValue) {
         return new LibraryItemTypes.StorageGroupMapping(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(LibraryItemDefinitions.storageGroupMapping.getName());
      }

      public static final class Builder {
         private LibraryItemTypes.StorageGroupMapping.Type type;
         private String datastoreId;
         private String storageProfileId;
         private DiskProvisioningType provisioning;

         public Builder(LibraryItemTypes.StorageGroupMapping.Type type) {
            this.type = type;
         }

         public LibraryItemTypes.StorageGroupMapping.Builder setDatastoreId(String datastoreId) {
            this.datastoreId = datastoreId;
            return this;
         }

         public LibraryItemTypes.StorageGroupMapping.Builder setStorageProfileId(String storageProfileId) {
            this.storageProfileId = storageProfileId;
            return this;
         }

         public LibraryItemTypes.StorageGroupMapping.Builder setProvisioning(DiskProvisioningType provisioning) {
            this.provisioning = provisioning;
            return this;
         }

         public LibraryItemTypes.StorageGroupMapping build() {
            LibraryItemTypes.StorageGroupMapping result = new LibraryItemTypes.StorageGroupMapping();
            result.setType(this.type);
            result.setDatastoreId(this.datastoreId);
            result.setStorageProfileId(this.storageProfileId);
            result.setProvisioning(this.provisioning);
            return result;
         }
      }

      public static final class Type extends ApiEnumeration<LibraryItemTypes.StorageGroupMapping.Type> {
         public static final LibraryItemTypes.StorageGroupMapping.Type DATASTORE = new LibraryItemTypes.StorageGroupMapping.Type("DATASTORE");
         public static final LibraryItemTypes.StorageGroupMapping.Type STORAGE_PROFILE = new LibraryItemTypes.StorageGroupMapping.Type("STORAGE_PROFILE");
         private static final long serialVersionUID = 1L;
         private static final LibraryItemTypes.StorageGroupMapping.Type[] $VALUES;
         private static final Map<String, LibraryItemTypes.StorageGroupMapping.Type> $NAME_TO_VALUE_MAP;

         private Type() {
            super(LibraryItemTypes.StorageGroupMapping.Type.Values._UNKNOWN.name());
         }

         private Type(String name) {
            super(name);
         }

         public static LibraryItemTypes.StorageGroupMapping.Type[] values() {
            return (LibraryItemTypes.StorageGroupMapping.Type[])$VALUES.clone();
         }

         public static LibraryItemTypes.StorageGroupMapping.Type valueOf(String name) {
            if (name == null) {
               throw new NullPointerException();
            } else {
               LibraryItemTypes.StorageGroupMapping.Type predefined = (LibraryItemTypes.StorageGroupMapping.Type)$NAME_TO_VALUE_MAP.get(name);
               return predefined != null ? predefined : new LibraryItemTypes.StorageGroupMapping.Type(name);
            }
         }

         public boolean isUnknown() {
            return this.getEnumValue() == LibraryItemTypes.StorageGroupMapping.Type.Values._UNKNOWN;
         }

         public LibraryItemTypes.StorageGroupMapping.Type.Values getEnumValue() {
            try {
               return LibraryItemTypes.StorageGroupMapping.Type.Values.valueOf(this.name());
            } catch (IllegalArgumentException var2) {
               return LibraryItemTypes.StorageGroupMapping.Type.Values._UNKNOWN;
            }
         }

         private Object readResolve() {
            return valueOf(this.name());
         }

         static {
            $VALUES = new LibraryItemTypes.StorageGroupMapping.Type[]{DATASTORE, STORAGE_PROFILE};
            $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
         }

         public static enum Values {
            DATASTORE,
            STORAGE_PROFILE,
            _UNKNOWN;
         }
      }
   }

   public static final class ResourcePoolDeploymentSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String name;
      private String annotation;
      private boolean acceptAllEULA;
      private Map<String, String> networkMappings;
      private Map<String, LibraryItemTypes.StorageGroupMapping> storageMappings;
      private DiskProvisioningType storageProvisioning;
      private String storageProfileId;
      private String locale;
      private List<String> flags;
      private List<Structure> additionalParameters;
      private String defaultDatastoreId;
      protected final StructValue __dynamicStructureFields;

      public ResourcePoolDeploymentSpec() {
         this(createEmptyStructValue());
      }

      protected ResourcePoolDeploymentSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getName() {
         return this.name;
      }

      public void setName(String name) {
         this.name = name;
      }

      public String getAnnotation() {
         return this.annotation;
      }

      public void setAnnotation(String annotation) {
         this.annotation = annotation;
      }

      public boolean getAcceptAllEULA() {
         return this.acceptAllEULA;
      }

      public void setAcceptAllEULA(boolean acceptAllEULA) {
         this.acceptAllEULA = acceptAllEULA;
      }

      public Map<String, String> getNetworkMappings() {
         return this.networkMappings;
      }

      public void setNetworkMappings(Map<String, String> networkMappings) {
         this.networkMappings = networkMappings;
      }

      public Map<String, LibraryItemTypes.StorageGroupMapping> getStorageMappings() {
         return this.storageMappings;
      }

      public void setStorageMappings(Map<String, LibraryItemTypes.StorageGroupMapping> storageMappings) {
         this.storageMappings = storageMappings;
      }

      public DiskProvisioningType getStorageProvisioning() {
         return this.storageProvisioning;
      }

      public void setStorageProvisioning(DiskProvisioningType storageProvisioning) {
         this.storageProvisioning = storageProvisioning;
      }

      public String getStorageProfileId() {
         return this.storageProfileId;
      }

      public void setStorageProfileId(String storageProfileId) {
         this.storageProfileId = storageProfileId;
      }

      public String getLocale() {
         return this.locale;
      }

      public void setLocale(String locale) {
         this.locale = locale;
      }

      public List<String> getFlags() {
         return this.flags;
      }

      public void setFlags(List<String> flags) {
         this.flags = flags;
      }

      public List<Structure> getAdditionalParameters() {
         return this.additionalParameters;
      }

      public void setAdditionalParameters(List<Structure> additionalParameters) {
         this.additionalParameters = additionalParameters;
      }

      public String getDefaultDatastoreId() {
         return this.defaultDatastoreId;
      }

      public void setDefaultDatastoreId(String defaultDatastoreId) {
         this.defaultDatastoreId = defaultDatastoreId;
      }

      public StructType _getType() {
         return LibraryItemDefinitions.resourcePoolDeploymentSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
         structValue.setField("annotation", BindingsUtil.toDataValue(this.annotation, this._getType().getField("annotation")));
         structValue.setField("accept_all_EULA", BindingsUtil.toDataValue(this.acceptAllEULA, this._getType().getField("accept_all_EULA")));
         structValue.setField("network_mappings", BindingsUtil.toDataValue(this.networkMappings, this._getType().getField("network_mappings")));
         structValue.setField("storage_mappings", BindingsUtil.toDataValue(this.storageMappings, this._getType().getField("storage_mappings")));
         structValue.setField("storage_provisioning", BindingsUtil.toDataValue(this.storageProvisioning, this._getType().getField("storage_provisioning")));
         structValue.setField("storage_profile_id", BindingsUtil.toDataValue(this.storageProfileId, this._getType().getField("storage_profile_id")));
         structValue.setField("locale", BindingsUtil.toDataValue(this.locale, this._getType().getField("locale")));
         structValue.setField("flags", BindingsUtil.toDataValue(this.flags, this._getType().getField("flags")));
         structValue.setField("additional_parameters", BindingsUtil.toDataValue(this.additionalParameters, this._getType().getField("additional_parameters")));
         structValue.setField("default_datastore_id", BindingsUtil.toDataValue(this.defaultDatastoreId, this._getType().getField("default_datastore_id")));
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
         return LibraryItemDefinitions.resourcePoolDeploymentSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static LibraryItemTypes.ResourcePoolDeploymentSpec _newInstance(StructValue structValue) {
         return new LibraryItemTypes.ResourcePoolDeploymentSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(LibraryItemDefinitions.resourcePoolDeploymentSpec.getName());
      }

      public static final class Builder {
         private String name;
         private String annotation;
         private boolean acceptAllEULA;
         private Map<String, String> networkMappings;
         private Map<String, LibraryItemTypes.StorageGroupMapping> storageMappings;
         private DiskProvisioningType storageProvisioning;
         private String storageProfileId;
         private String locale;
         private List<String> flags;
         private List<Structure> additionalParameters;
         private String defaultDatastoreId;

         public Builder(boolean acceptAllEULA) {
            this.acceptAllEULA = acceptAllEULA;
         }

         public LibraryItemTypes.ResourcePoolDeploymentSpec.Builder setName(String name) {
            this.name = name;
            return this;
         }

         public LibraryItemTypes.ResourcePoolDeploymentSpec.Builder setAnnotation(String annotation) {
            this.annotation = annotation;
            return this;
         }

         public LibraryItemTypes.ResourcePoolDeploymentSpec.Builder setNetworkMappings(Map<String, String> networkMappings) {
            this.networkMappings = networkMappings;
            return this;
         }

         public LibraryItemTypes.ResourcePoolDeploymentSpec.Builder setStorageMappings(Map<String, LibraryItemTypes.StorageGroupMapping> storageMappings) {
            this.storageMappings = storageMappings;
            return this;
         }

         public LibraryItemTypes.ResourcePoolDeploymentSpec.Builder setStorageProvisioning(DiskProvisioningType storageProvisioning) {
            this.storageProvisioning = storageProvisioning;
            return this;
         }

         public LibraryItemTypes.ResourcePoolDeploymentSpec.Builder setStorageProfileId(String storageProfileId) {
            this.storageProfileId = storageProfileId;
            return this;
         }

         public LibraryItemTypes.ResourcePoolDeploymentSpec.Builder setLocale(String locale) {
            this.locale = locale;
            return this;
         }

         public LibraryItemTypes.ResourcePoolDeploymentSpec.Builder setFlags(List<String> flags) {
            this.flags = flags;
            return this;
         }

         public LibraryItemTypes.ResourcePoolDeploymentSpec.Builder setAdditionalParameters(List<Structure> additionalParameters) {
            this.additionalParameters = additionalParameters;
            return this;
         }

         public LibraryItemTypes.ResourcePoolDeploymentSpec.Builder setDefaultDatastoreId(String defaultDatastoreId) {
            this.defaultDatastoreId = defaultDatastoreId;
            return this;
         }

         public LibraryItemTypes.ResourcePoolDeploymentSpec build() {
            LibraryItemTypes.ResourcePoolDeploymentSpec result = new LibraryItemTypes.ResourcePoolDeploymentSpec();
            result.setName(this.name);
            result.setAnnotation(this.annotation);
            result.setAcceptAllEULA(this.acceptAllEULA);
            result.setNetworkMappings(this.networkMappings);
            result.setStorageMappings(this.storageMappings);
            result.setStorageProvisioning(this.storageProvisioning);
            result.setStorageProfileId(this.storageProfileId);
            result.setLocale(this.locale);
            result.setFlags(this.flags);
            result.setAdditionalParameters(this.additionalParameters);
            result.setDefaultDatastoreId(this.defaultDatastoreId);
            return result;
         }
      }
   }

   public static final class DeployableIdentity implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String type;
      private String id;
      protected final StructValue __dynamicStructureFields;

      public DeployableIdentity() {
         this(createEmptyStructValue());
      }

      protected DeployableIdentity(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getType() {
         return this.type;
      }

      public void setType(String type) {
         this.type = type;
      }

      public String getId() {
         return this.id;
      }

      public void setId(String id) {
         this.id = id;
      }

      public StructType _getType() {
         return LibraryItemDefinitions.deployableIdentity;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
         structValue.setField("id", BindingsUtil.toDataValue(this.id, this._getType().getField("id")));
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
         return LibraryItemDefinitions.deployableIdentity;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static LibraryItemTypes.DeployableIdentity _newInstance(StructValue structValue) {
         return new LibraryItemTypes.DeployableIdentity(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(LibraryItemDefinitions.deployableIdentity.getName());
      }

      public static final class Builder {
         private String type;
         private String id;

         public Builder(String type, String id) {
            this.type = type;
            this.id = id;
         }

         public LibraryItemTypes.DeployableIdentity build() {
            LibraryItemTypes.DeployableIdentity result = new LibraryItemTypes.DeployableIdentity();
            result.setType(this.type);
            result.setId(this.id);
            return result;
         }
      }
   }
}
