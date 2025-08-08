package com.vmware.appliance.system;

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

public interface VersionTypes {
   public static final class VersionStruct implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String version;
      private String product;
      private String build;
      private String type;
      private String summary;
      private String releasedate;
      private String installTime;
      protected final StructValue __dynamicStructureFields;

      public VersionStruct() {
         this(createEmptyStructValue());
      }

      protected VersionStruct(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getVersion() {
         return this.version;
      }

      public void setVersion(String version) {
         this.version = version;
      }

      public String getProduct() {
         return this.product;
      }

      public void setProduct(String product) {
         this.product = product;
      }

      public String getBuild() {
         return this.build;
      }

      public void setBuild(String build) {
         this.build = build;
      }

      public String getType() {
         return this.type;
      }

      public void setType(String type) {
         this.type = type;
      }

      public String getSummary() {
         return this.summary;
      }

      public void setSummary(String summary) {
         this.summary = summary;
      }

      public String getReleasedate() {
         return this.releasedate;
      }

      public void setReleasedate(String releasedate) {
         this.releasedate = releasedate;
      }

      public String getInstallTime() {
         return this.installTime;
      }

      public void setInstallTime(String installTime) {
         this.installTime = installTime;
      }

      public StructType _getType() {
         return VersionDefinitions.versionStruct;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("version", BindingsUtil.toDataValue(this.version, this._getType().getField("version")));
         structValue.setField("product", BindingsUtil.toDataValue(this.product, this._getType().getField("product")));
         structValue.setField("build", BindingsUtil.toDataValue(this.build, this._getType().getField("build")));
         structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
         structValue.setField("summary", BindingsUtil.toDataValue(this.summary, this._getType().getField("summary")));
         structValue.setField("releasedate", BindingsUtil.toDataValue(this.releasedate, this._getType().getField("releasedate")));
         structValue.setField("install_time", BindingsUtil.toDataValue(this.installTime, this._getType().getField("install_time")));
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
         return VersionDefinitions.versionStruct;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static VersionTypes.VersionStruct _newInstance(StructValue structValue) {
         return new VersionTypes.VersionStruct(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(VersionDefinitions.versionStruct.getName());
      }

      public static final class Builder {
         private String version;
         private String product;
         private String build;
         private String type;
         private String summary;
         private String releasedate;
         private String installTime;

         public Builder(String version, String product, String build, String type, String summary, String releasedate, String installTime) {
            this.version = version;
            this.product = product;
            this.build = build;
            this.type = type;
            this.summary = summary;
            this.releasedate = releasedate;
            this.installTime = installTime;
         }

         public VersionTypes.VersionStruct build() {
            VersionTypes.VersionStruct result = new VersionTypes.VersionStruct();
            result.setVersion(this.version);
            result.setProduct(this.product);
            result.setBuild(this.build);
            result.setType(this.type);
            result.setSummary(this.summary);
            result.setReleasedate(this.releasedate);
            result.setInstallTime(this.installTime);
            return result;
         }
      }
   }
}
