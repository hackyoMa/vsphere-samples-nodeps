package com.vmware.vmc.model;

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

public final class PopServiceInfo implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   public static final String SERVICE_OS = "OS";
   public static final String SERVICE_AGENT = "AGENT";
   public static final String SERVICE_GLCM = "GLCM";
   public static final String SERVICE_S3_ADAPTER = "S3_ADAPTER";
   public static final String SERVICE_JRE = "JRE";
   public static final String SERVICE_DOCKER = "DOCKER";
   public static final String SERVICE_AIDE = "AIDE";
   public static final String SERVICE_RTS = "RTS";
   public static final String SERVICE_FM_MANAGEMENT = "FM_MANAGEMENT";
   public static final String SERVICE_FM_LOG_COLLECTOR = "FM_LOG_COLLECTOR";
   public static final String SERVICE_FM_METRICS_COLLECTOR = "FM_METRICS_COLLECTOR";
   public static final String SERVICE_BRE = "BRE";
   public static final String SERVICE_BRF = "BRF";
   public static final String SERVICE_REVERSE_PROXY = "REVERSE_PROXY";
   public static final String SERVICE_FORWARD_PROXY = "FORWARD_PROXY";
   public static final String SERVICE_DNS = "DNS";
   public static final String SERVICE_NTP = "NTP";
   public static final String SERVICE_LOGZ_LOG_COLLECTOR = "LOGZ_LOG_COLLECTOR";
   private String cln;
   private String version;
   private String build;
   private String service;
   protected final StructValue __dynamicStructureFields;

   public PopServiceInfo() {
      this(createEmptyStructValue());
   }

   protected PopServiceInfo(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getCln() {
      return this.cln;
   }

   public void setCln(String cln) {
      this.cln = cln;
   }

   public String getVersion() {
      return this.version;
   }

   public void setVersion(String version) {
      this.version = version;
   }

   public String getBuild() {
      return this.build;
   }

   public void setBuild(String build) {
      this.build = build;
   }

   public String getService() {
      return this.service;
   }

   public void setService(String service) {
      this.service = service;
   }

   public StructType _getType() {
      return StructDefinitions.popServiceInfo;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("cln", BindingsUtil.toDataValue(this.cln, this._getType().getField("cln")));
      structValue.setField("version", BindingsUtil.toDataValue(this.version, this._getType().getField("version")));
      structValue.setField("build", BindingsUtil.toDataValue(this.build, this._getType().getField("build")));
      structValue.setField("service", BindingsUtil.toDataValue(this.service, this._getType().getField("service")));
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
      return StructDefinitions.popServiceInfo;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static PopServiceInfo _newInstance(StructValue structValue) {
      return new PopServiceInfo(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.popServiceInfo.getName());
   }

   public static final class Builder {
      private String cln;
      private String version;
      private String build;
      private String service;

      public Builder(String service) {
         this.service = service;
      }

      public PopServiceInfo.Builder setCln(String cln) {
         this.cln = cln;
         return this;
      }

      public PopServiceInfo.Builder setVersion(String version) {
         this.version = version;
         return this;
      }

      public PopServiceInfo.Builder setBuild(String build) {
         this.build = build;
         return this;
      }

      public PopServiceInfo build() {
         PopServiceInfo result = new PopServiceInfo();
         result.setCln(this.cln);
         result.setVersion(this.version);
         result.setBuild(this.build);
         result.setService(this.service);
         return result;
      }
   }
}
