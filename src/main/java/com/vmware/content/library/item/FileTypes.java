package com.vmware.content.library.item;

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

public interface FileTypes {
   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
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
         return FileDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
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
         private FileTypes.ChecksumInfo checksumInfo;
         private String name;
         private long size;
         private boolean cached;
         private String version;

         public Builder(String name, long size, boolean cached, String version) {
            this.name = name;
            this.size = size;
            this.cached = cached;
            this.version = version;
         }

         public FileTypes.Info.Builder setChecksumInfo(FileTypes.ChecksumInfo checksumInfo) {
            this.checksumInfo = checksumInfo;
            return this;
         }

         public FileTypes.Info build() {
            FileTypes.Info result = new FileTypes.Info();
            result.setChecksumInfo(this.checksumInfo);
            result.setName(this.name);
            result.setSize(this.size);
            result.setCached(this.cached);
            result.setVersion(this.version);
            return result;
         }
      }
   }

   public static final class ChecksumInfo implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private FileTypes.ChecksumAlgorithm algorithm;
      private String checksum;
      protected final StructValue __dynamicStructureFields;

      public ChecksumInfo() {
         this(createEmptyStructValue());
      }

      protected ChecksumInfo(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public FileTypes.ChecksumAlgorithm getAlgorithm() {
         return this.algorithm;
      }

      public void setAlgorithm(FileTypes.ChecksumAlgorithm algorithm) {
         this.algorithm = algorithm;
      }

      public String getChecksum() {
         return this.checksum;
      }

      public void setChecksum(String checksum) {
         this.checksum = checksum;
      }

      public StructType _getType() {
         return FileDefinitions.checksumInfo;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("algorithm", BindingsUtil.toDataValue(this.algorithm, this._getType().getField("algorithm")));
         structValue.setField("checksum", BindingsUtil.toDataValue(this.checksum, this._getType().getField("checksum")));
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
         return FileDefinitions.checksumInfo;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static FileTypes.ChecksumInfo _newInstance(StructValue structValue) {
         return new FileTypes.ChecksumInfo(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(FileDefinitions.checksumInfo.getName());
      }

      public static final class Builder {
         private FileTypes.ChecksumAlgorithm algorithm;
         private String checksum;

         public Builder(String checksum) {
            this.checksum = checksum;
         }

         public FileTypes.ChecksumInfo.Builder setAlgorithm(FileTypes.ChecksumAlgorithm algorithm) {
            this.algorithm = algorithm;
            return this;
         }

         public FileTypes.ChecksumInfo build() {
            FileTypes.ChecksumInfo result = new FileTypes.ChecksumInfo();
            result.setAlgorithm(this.algorithm);
            result.setChecksum(this.checksum);
            return result;
         }
      }
   }

   public static final class ChecksumAlgorithm extends ApiEnumeration<FileTypes.ChecksumAlgorithm> {
      public static final FileTypes.ChecksumAlgorithm SHA1 = new FileTypes.ChecksumAlgorithm("SHA1");
      public static final FileTypes.ChecksumAlgorithm MD5 = new FileTypes.ChecksumAlgorithm("MD5");
      private static final long serialVersionUID = 1L;
      private static final FileTypes.ChecksumAlgorithm[] $VALUES;
      private static final Map<String, FileTypes.ChecksumAlgorithm> $NAME_TO_VALUE_MAP;

      private ChecksumAlgorithm() {
         super(FileTypes.ChecksumAlgorithm.Values._UNKNOWN.name());
      }

      private ChecksumAlgorithm(String name) {
         super(name);
      }

      public static FileTypes.ChecksumAlgorithm[] values() {
         return (FileTypes.ChecksumAlgorithm[])$VALUES.clone();
      }

      public static FileTypes.ChecksumAlgorithm valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            FileTypes.ChecksumAlgorithm predefined = (FileTypes.ChecksumAlgorithm)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new FileTypes.ChecksumAlgorithm(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == FileTypes.ChecksumAlgorithm.Values._UNKNOWN;
      }

      public FileTypes.ChecksumAlgorithm.Values getEnumValue() {
         try {
            return FileTypes.ChecksumAlgorithm.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return FileTypes.ChecksumAlgorithm.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new FileTypes.ChecksumAlgorithm[]{SHA1, MD5};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         SHA1,
         MD5,
         _UNKNOWN;
      }
   }
}
