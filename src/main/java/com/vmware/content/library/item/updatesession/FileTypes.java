package com.vmware.content.library.item.updatesession;

import com.vmware.content.library.item.TransferEndpoint;
import com.vmware.content.library.item.TransferStatus;
import com.vmware.vapi.bindings.ApiEnumeration;
import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import com.vmware.vapi.std.LocalizableMessage;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;

public interface FileTypes {
   public static final class ValidationResult implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private boolean hasErrors;
      private Set<String> missingFiles;
      private List<FileTypes.ValidationError> invalidFiles;
      protected final StructValue __dynamicStructureFields;

      public ValidationResult() {
         this(createEmptyStructValue());
      }

      protected ValidationResult(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public boolean getHasErrors() {
         return this.hasErrors;
      }

      public void setHasErrors(boolean hasErrors) {
         this.hasErrors = hasErrors;
      }

      public Set<String> getMissingFiles() {
         return this.missingFiles;
      }

      public void setMissingFiles(Set<String> missingFiles) {
         this.missingFiles = missingFiles;
      }

      public List<FileTypes.ValidationError> getInvalidFiles() {
         return this.invalidFiles;
      }

      public void setInvalidFiles(List<FileTypes.ValidationError> invalidFiles) {
         this.invalidFiles = invalidFiles;
      }

      public StructType _getType() {
         return FileDefinitions.validationResult;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("has_errors", BindingsUtil.toDataValue(this.hasErrors, this._getType().getField("has_errors")));
         structValue.setField("missing_files", BindingsUtil.toDataValue(this.missingFiles, this._getType().getField("missing_files")));
         structValue.setField("invalid_files", BindingsUtil.toDataValue(this.invalidFiles, this._getType().getField("invalid_files")));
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
         return FileDefinitions.validationResult;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static FileTypes.ValidationResult _newInstance(StructValue structValue) {
         return new FileTypes.ValidationResult(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(FileDefinitions.validationResult.getName());
      }

      public static final class Builder {
         private boolean hasErrors;
         private Set<String> missingFiles;
         private List<FileTypes.ValidationError> invalidFiles;

         public Builder(boolean hasErrors, Set<String> missingFiles, List<FileTypes.ValidationError> invalidFiles) {
            this.hasErrors = hasErrors;
            this.missingFiles = missingFiles;
            this.invalidFiles = invalidFiles;
         }

         public FileTypes.ValidationResult build() {
            FileTypes.ValidationResult result = new FileTypes.ValidationResult();
            result.setHasErrors(this.hasErrors);
            result.setMissingFiles(this.missingFiles);
            result.setInvalidFiles(this.invalidFiles);
            return result;
         }
      }
   }

   public static final class ValidationError implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String name;
      private LocalizableMessage errorMessage;
      protected final StructValue __dynamicStructureFields;

      public ValidationError() {
         this(createEmptyStructValue());
      }

      protected ValidationError(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getName() {
         return this.name;
      }

      public void setName(String name) {
         this.name = name;
      }

      public LocalizableMessage getErrorMessage() {
         return this.errorMessage;
      }

      public void setErrorMessage(LocalizableMessage errorMessage) {
         this.errorMessage = errorMessage;
      }

      public StructType _getType() {
         return FileDefinitions.validationError;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
         structValue.setField("error_message", BindingsUtil.toDataValue(this.errorMessage, this._getType().getField("error_message")));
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
         return FileDefinitions.validationError;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static FileTypes.ValidationError _newInstance(StructValue structValue) {
         return new FileTypes.ValidationError(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(FileDefinitions.validationError.getName());
      }

      public static final class Builder {
         private String name;
         private LocalizableMessage errorMessage;

         public Builder(String name, LocalizableMessage errorMessage) {
            this.name = name;
            this.errorMessage = errorMessage;
         }

         public FileTypes.ValidationError build() {
            FileTypes.ValidationError result = new FileTypes.ValidationError();
            result.setName(this.name);
            result.setErrorMessage(this.errorMessage);
            return result;
         }
      }
   }

   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String name;
      private FileTypes.SourceType sourceType;
      private Long size;
      private com.vmware.content.library.item.FileTypes.ChecksumInfo checksumInfo;
      private TransferEndpoint sourceEndpoint;
      private TransferEndpoint uploadEndpoint;
      private long bytesTransferred;
      private TransferStatus status;
      private LocalizableMessage errorMessage;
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

      public FileTypes.SourceType getSourceType() {
         return this.sourceType;
      }

      public void setSourceType(FileTypes.SourceType sourceType) {
         this.sourceType = sourceType;
      }

      public Long getSize() {
         return this.size;
      }

      public void setSize(Long size) {
         this.size = size;
      }

      public com.vmware.content.library.item.FileTypes.ChecksumInfo getChecksumInfo() {
         return this.checksumInfo;
      }

      public void setChecksumInfo(com.vmware.content.library.item.FileTypes.ChecksumInfo checksumInfo) {
         this.checksumInfo = checksumInfo;
      }

      public TransferEndpoint getSourceEndpoint() {
         return this.sourceEndpoint;
      }

      public void setSourceEndpoint(TransferEndpoint sourceEndpoint) {
         this.sourceEndpoint = sourceEndpoint;
      }

      public TransferEndpoint getUploadEndpoint() {
         return this.uploadEndpoint;
      }

      public void setUploadEndpoint(TransferEndpoint uploadEndpoint) {
         this.uploadEndpoint = uploadEndpoint;
      }

      public long getBytesTransferred() {
         return this.bytesTransferred;
      }

      public void setBytesTransferred(long bytesTransferred) {
         this.bytesTransferred = bytesTransferred;
      }

      public TransferStatus getStatus() {
         return this.status;
      }

      public void setStatus(TransferStatus status) {
         this.status = status;
      }

      public LocalizableMessage getErrorMessage() {
         return this.errorMessage;
      }

      public void setErrorMessage(LocalizableMessage errorMessage) {
         this.errorMessage = errorMessage;
      }

      public StructType _getType() {
         return FileDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
         structValue.setField("source_type", BindingsUtil.toDataValue(this.sourceType, this._getType().getField("source_type")));
         structValue.setField("size", BindingsUtil.toDataValue(this.size, this._getType().getField("size")));
         structValue.setField("checksum_info", BindingsUtil.toDataValue(this.checksumInfo, this._getType().getField("checksum_info")));
         structValue.setField("source_endpoint", BindingsUtil.toDataValue(this.sourceEndpoint, this._getType().getField("source_endpoint")));
         structValue.setField("upload_endpoint", BindingsUtil.toDataValue(this.uploadEndpoint, this._getType().getField("upload_endpoint")));
         structValue.setField("bytes_transferred", BindingsUtil.toDataValue(this.bytesTransferred, this._getType().getField("bytes_transferred")));
         structValue.setField("status", BindingsUtil.toDataValue(this.status, this._getType().getField("status")));
         structValue.setField("error_message", BindingsUtil.toDataValue(this.errorMessage, this._getType().getField("error_message")));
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
         return FileDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static FileTypes.Info _newInstance(StructValue structValue) {
         return new FileTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(FileDefinitions.info.getName());
      }

      public static final class Builder {
         private String name;
         private FileTypes.SourceType sourceType;
         private Long size;
         private com.vmware.content.library.item.FileTypes.ChecksumInfo checksumInfo;
         private TransferEndpoint sourceEndpoint;
         private TransferEndpoint uploadEndpoint;
         private long bytesTransferred;
         private TransferStatus status;
         private LocalizableMessage errorMessage;

         public Builder(String name, FileTypes.SourceType sourceType, long bytesTransferred, TransferStatus status) {
            this.name = name;
            this.sourceType = sourceType;
            this.bytesTransferred = bytesTransferred;
            this.status = status;
         }

         public FileTypes.Info.Builder setSize(Long size) {
            this.size = size;
            return this;
         }

         public FileTypes.Info.Builder setChecksumInfo(com.vmware.content.library.item.FileTypes.ChecksumInfo checksumInfo) {
            this.checksumInfo = checksumInfo;
            return this;
         }

         public FileTypes.Info.Builder setSourceEndpoint(TransferEndpoint sourceEndpoint) {
            this.sourceEndpoint = sourceEndpoint;
            return this;
         }

         public FileTypes.Info.Builder setUploadEndpoint(TransferEndpoint uploadEndpoint) {
            this.uploadEndpoint = uploadEndpoint;
            return this;
         }

         public FileTypes.Info.Builder setErrorMessage(LocalizableMessage errorMessage) {
            this.errorMessage = errorMessage;
            return this;
         }

         public FileTypes.Info build() {
            FileTypes.Info result = new FileTypes.Info();
            result.setName(this.name);
            result.setSourceType(this.sourceType);
            result.setSize(this.size);
            result.setChecksumInfo(this.checksumInfo);
            result.setSourceEndpoint(this.sourceEndpoint);
            result.setUploadEndpoint(this.uploadEndpoint);
            result.setBytesTransferred(this.bytesTransferred);
            result.setStatus(this.status);
            result.setErrorMessage(this.errorMessage);
            return result;
         }
      }
   }

   public static final class AddSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String name;
      private FileTypes.SourceType sourceType;
      private TransferEndpoint sourceEndpoint;
      private Long size;
      private com.vmware.content.library.item.FileTypes.ChecksumInfo checksumInfo;
      protected final StructValue __dynamicStructureFields;

      public AddSpec() {
         this(createEmptyStructValue());
      }

      protected AddSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getName() {
         return this.name;
      }

      public void setName(String name) {
         this.name = name;
      }

      public FileTypes.SourceType getSourceType() {
         return this.sourceType;
      }

      public void setSourceType(FileTypes.SourceType sourceType) {
         this.sourceType = sourceType;
      }

      public TransferEndpoint getSourceEndpoint() {
         return this.sourceEndpoint;
      }

      public void setSourceEndpoint(TransferEndpoint sourceEndpoint) {
         this.sourceEndpoint = sourceEndpoint;
      }

      public Long getSize() {
         return this.size;
      }

      public void setSize(Long size) {
         this.size = size;
      }

      public com.vmware.content.library.item.FileTypes.ChecksumInfo getChecksumInfo() {
         return this.checksumInfo;
      }

      public void setChecksumInfo(com.vmware.content.library.item.FileTypes.ChecksumInfo checksumInfo) {
         this.checksumInfo = checksumInfo;
      }

      public StructType _getType() {
         return FileDefinitions.addSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
         structValue.setField("source_type", BindingsUtil.toDataValue(this.sourceType, this._getType().getField("source_type")));
         structValue.setField("source_endpoint", BindingsUtil.toDataValue(this.sourceEndpoint, this._getType().getField("source_endpoint")));
         structValue.setField("size", BindingsUtil.toDataValue(this.size, this._getType().getField("size")));
         structValue.setField("checksum_info", BindingsUtil.toDataValue(this.checksumInfo, this._getType().getField("checksum_info")));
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
         return FileDefinitions.addSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static FileTypes.AddSpec _newInstance(StructValue structValue) {
         return new FileTypes.AddSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(FileDefinitions.addSpec.getName());
      }

      public static final class Builder {
         private String name;
         private FileTypes.SourceType sourceType;
         private TransferEndpoint sourceEndpoint;
         private Long size;
         private com.vmware.content.library.item.FileTypes.ChecksumInfo checksumInfo;

         public Builder(String name, FileTypes.SourceType sourceType) {
            this.name = name;
            this.sourceType = sourceType;
         }

         public FileTypes.AddSpec.Builder setSourceEndpoint(TransferEndpoint sourceEndpoint) {
            this.sourceEndpoint = sourceEndpoint;
            return this;
         }

         public FileTypes.AddSpec.Builder setSize(Long size) {
            this.size = size;
            return this;
         }

         public FileTypes.AddSpec.Builder setChecksumInfo(com.vmware.content.library.item.FileTypes.ChecksumInfo checksumInfo) {
            this.checksumInfo = checksumInfo;
            return this;
         }

         public FileTypes.AddSpec build() {
            FileTypes.AddSpec result = new FileTypes.AddSpec();
            result.setName(this.name);
            result.setSourceType(this.sourceType);
            result.setSourceEndpoint(this.sourceEndpoint);
            result.setSize(this.size);
            result.setChecksumInfo(this.checksumInfo);
            return result;
         }
      }
   }

   public static final class SourceType extends ApiEnumeration<FileTypes.SourceType> {
      public static final FileTypes.SourceType NONE = new FileTypes.SourceType("NONE");
      public static final FileTypes.SourceType PUSH = new FileTypes.SourceType("PUSH");
      public static final FileTypes.SourceType PULL = new FileTypes.SourceType("PULL");
      private static final long serialVersionUID = 1L;
      private static final FileTypes.SourceType[] $VALUES;
      private static final Map<String, FileTypes.SourceType> $NAME_TO_VALUE_MAP;

      private SourceType() {
         super(FileTypes.SourceType.Values._UNKNOWN.name());
      }

      private SourceType(String name) {
         super(name);
      }

      public static FileTypes.SourceType[] values() {
         return (FileTypes.SourceType[])$VALUES.clone();
      }

      public static FileTypes.SourceType valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            FileTypes.SourceType predefined = (FileTypes.SourceType)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new FileTypes.SourceType(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == FileTypes.SourceType.Values._UNKNOWN;
      }

      public FileTypes.SourceType.Values getEnumValue() {
         try {
            return FileTypes.SourceType.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return FileTypes.SourceType.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new FileTypes.SourceType[]{NONE, PUSH, PULL};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         NONE,
         PUSH,
         PULL,
         _UNKNOWN;
      }
   }
}
