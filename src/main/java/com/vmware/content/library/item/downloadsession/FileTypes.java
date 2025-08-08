package com.vmware.content.library.item.downloadsession;

import com.vmware.content.library.item.TransferEndpoint;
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
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;

public interface FileTypes {
   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String name;
      private Long size;
      private long bytesTransferred;
      private FileTypes.PrepareStatus status;
      private TransferEndpoint downloadEndpoint;
      private com.vmware.content.library.item.FileTypes.ChecksumInfo checksumInfo;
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

      public Long getSize() {
         return this.size;
      }

      public void setSize(Long size) {
         this.size = size;
      }

      public long getBytesTransferred() {
         return this.bytesTransferred;
      }

      public void setBytesTransferred(long bytesTransferred) {
         this.bytesTransferred = bytesTransferred;
      }

      public FileTypes.PrepareStatus getStatus() {
         return this.status;
      }

      public void setStatus(FileTypes.PrepareStatus status) {
         this.status = status;
      }

      public TransferEndpoint getDownloadEndpoint() {
         return this.downloadEndpoint;
      }

      public void setDownloadEndpoint(TransferEndpoint downloadEndpoint) {
         this.downloadEndpoint = downloadEndpoint;
      }

      public com.vmware.content.library.item.FileTypes.ChecksumInfo getChecksumInfo() {
         return this.checksumInfo;
      }

      public void setChecksumInfo(com.vmware.content.library.item.FileTypes.ChecksumInfo checksumInfo) {
         this.checksumInfo = checksumInfo;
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
         structValue.setField("size", BindingsUtil.toDataValue(this.size, this._getType().getField("size")));
         structValue.setField("bytes_transferred", BindingsUtil.toDataValue(this.bytesTransferred, this._getType().getField("bytes_transferred")));
         structValue.setField("status", BindingsUtil.toDataValue(this.status, this._getType().getField("status")));
         structValue.setField("download_endpoint", BindingsUtil.toDataValue(this.downloadEndpoint, this._getType().getField("download_endpoint")));
         structValue.setField("checksum_info", BindingsUtil.toDataValue(this.checksumInfo, this._getType().getField("checksum_info")));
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
         private Long size;
         private long bytesTransferred;
         private FileTypes.PrepareStatus status;
         private TransferEndpoint downloadEndpoint;
         private com.vmware.content.library.item.FileTypes.ChecksumInfo checksumInfo;
         private LocalizableMessage errorMessage;

         public Builder(String name, long bytesTransferred, FileTypes.PrepareStatus status) {
            this.name = name;
            this.bytesTransferred = bytesTransferred;
            this.status = status;
         }

         public FileTypes.Info.Builder setSize(Long size) {
            this.size = size;
            return this;
         }

         public FileTypes.Info.Builder setDownloadEndpoint(TransferEndpoint downloadEndpoint) {
            this.downloadEndpoint = downloadEndpoint;
            return this;
         }

         public FileTypes.Info.Builder setChecksumInfo(com.vmware.content.library.item.FileTypes.ChecksumInfo checksumInfo) {
            this.checksumInfo = checksumInfo;
            return this;
         }

         public FileTypes.Info.Builder setErrorMessage(LocalizableMessage errorMessage) {
            this.errorMessage = errorMessage;
            return this;
         }

         public FileTypes.Info build() {
            FileTypes.Info result = new FileTypes.Info();
            result.setName(this.name);
            result.setSize(this.size);
            result.setBytesTransferred(this.bytesTransferred);
            result.setStatus(this.status);
            result.setDownloadEndpoint(this.downloadEndpoint);
            result.setChecksumInfo(this.checksumInfo);
            result.setErrorMessage(this.errorMessage);
            return result;
         }
      }
   }

   public static final class EndpointType extends ApiEnumeration<FileTypes.EndpointType> {
      public static final FileTypes.EndpointType HTTPS = new FileTypes.EndpointType("HTTPS");
      public static final FileTypes.EndpointType DIRECT = new FileTypes.EndpointType("DIRECT");
      private static final long serialVersionUID = 1L;
      private static final FileTypes.EndpointType[] $VALUES;
      private static final Map<String, FileTypes.EndpointType> $NAME_TO_VALUE_MAP;

      private EndpointType() {
         super(FileTypes.EndpointType.Values._UNKNOWN.name());
      }

      private EndpointType(String name) {
         super(name);
      }

      public static FileTypes.EndpointType[] values() {
         return (FileTypes.EndpointType[])$VALUES.clone();
      }

      public static FileTypes.EndpointType valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            FileTypes.EndpointType predefined = (FileTypes.EndpointType)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new FileTypes.EndpointType(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == FileTypes.EndpointType.Values._UNKNOWN;
      }

      public FileTypes.EndpointType.Values getEnumValue() {
         try {
            return FileTypes.EndpointType.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return FileTypes.EndpointType.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new FileTypes.EndpointType[]{HTTPS, DIRECT};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         HTTPS,
         DIRECT,
         _UNKNOWN;
      }
   }

   public static final class PrepareStatus extends ApiEnumeration<FileTypes.PrepareStatus> {
      public static final FileTypes.PrepareStatus UNPREPARED = new FileTypes.PrepareStatus("UNPREPARED");
      public static final FileTypes.PrepareStatus PREPARE_REQUESTED = new FileTypes.PrepareStatus("PREPARE_REQUESTED");
      public static final FileTypes.PrepareStatus PREPARING = new FileTypes.PrepareStatus("PREPARING");
      public static final FileTypes.PrepareStatus PREPARED = new FileTypes.PrepareStatus("PREPARED");
      public static final FileTypes.PrepareStatus ERROR = new FileTypes.PrepareStatus("ERROR");
      private static final long serialVersionUID = 1L;
      private static final FileTypes.PrepareStatus[] $VALUES;
      private static final Map<String, FileTypes.PrepareStatus> $NAME_TO_VALUE_MAP;

      private PrepareStatus() {
         super(FileTypes.PrepareStatus.Values._UNKNOWN.name());
      }

      private PrepareStatus(String name) {
         super(name);
      }

      public static FileTypes.PrepareStatus[] values() {
         return (FileTypes.PrepareStatus[])$VALUES.clone();
      }

      public static FileTypes.PrepareStatus valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            FileTypes.PrepareStatus predefined = (FileTypes.PrepareStatus)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new FileTypes.PrepareStatus(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == FileTypes.PrepareStatus.Values._UNKNOWN;
      }

      public FileTypes.PrepareStatus.Values getEnumValue() {
         try {
            return FileTypes.PrepareStatus.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return FileTypes.PrepareStatus.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new FileTypes.PrepareStatus[]{UNPREPARED, PREPARE_REQUESTED, PREPARING, PREPARED, ERROR};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         UNPREPARED,
         PREPARE_REQUESTED,
         PREPARING,
         PREPARED,
         ERROR,
         _UNKNOWN;
      }
   }
}
