package com.vmware.vcenter.deployment;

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

public final class LocationSpec implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String hostname;
   private Long httpsPort;
   private String sslThumbprint;
   private Boolean sslVerify;
   private String username;
   private char[] password;
   protected final StructValue __dynamicStructureFields;

   public LocationSpec() {
      this(createEmptyStructValue());
   }

   protected LocationSpec(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getHostname() {
      return this.hostname;
   }

   public void setHostname(String hostname) {
      this.hostname = hostname;
   }

   public Long getHttpsPort() {
      return this.httpsPort;
   }

   public void setHttpsPort(Long httpsPort) {
      this.httpsPort = httpsPort;
   }

   public String getSslThumbprint() {
      return this.sslThumbprint;
   }

   public void setSslThumbprint(String sslThumbprint) {
      this.sslThumbprint = sslThumbprint;
   }

   public Boolean getSslVerify() {
      return this.sslVerify;
   }

   public void setSslVerify(Boolean sslVerify) {
      this.sslVerify = sslVerify;
   }

   public String getUsername() {
      return this.username;
   }

   public void setUsername(String username) {
      this.username = username;
   }

   public char[] getPassword() {
      return this.password;
   }

   public void setPassword(char[] password) {
      this.password = password;
   }

   public StructType _getType() {
      return StructDefinitions.locationSpec;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("hostname", BindingsUtil.toDataValue(this.hostname, this._getType().getField("hostname")));
      structValue.setField("https_port", BindingsUtil.toDataValue(this.httpsPort, this._getType().getField("https_port")));
      structValue.setField("ssl_thumbprint", BindingsUtil.toDataValue(this.sslThumbprint, this._getType().getField("ssl_thumbprint")));
      structValue.setField("ssl_verify", BindingsUtil.toDataValue(this.sslVerify, this._getType().getField("ssl_verify")));
      structValue.setField("username", BindingsUtil.toDataValue(this.username, this._getType().getField("username")));
      structValue.setField("password", BindingsUtil.toDataValue(this.password, this._getType().getField("password")));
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
      return StructDefinitions.locationSpec;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static LocationSpec _newInstance(StructValue structValue) {
      return new LocationSpec(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.locationSpec.getName());
   }

   public static final class Builder {
      private String hostname;
      private Long httpsPort;
      private String sslThumbprint;
      private Boolean sslVerify;
      private String username;
      private char[] password;

      public Builder(String hostname, String username, char[] password) {
         this.hostname = hostname;
         this.username = username;
         this.password = password;
      }

      public LocationSpec.Builder setHttpsPort(Long httpsPort) {
         this.httpsPort = httpsPort;
         return this;
      }

      public LocationSpec.Builder setSslThumbprint(String sslThumbprint) {
         this.sslThumbprint = sslThumbprint;
         return this;
      }

      public LocationSpec.Builder setSslVerify(Boolean sslVerify) {
         this.sslVerify = sslVerify;
         return this;
      }

      public LocationSpec build() {
         LocationSpec result = new LocationSpec();
         result.setHostname(this.hostname);
         result.setHttpsPort(this.httpsPort);
         result.setSslThumbprint(this.sslThumbprint);
         result.setSslVerify(this.sslVerify);
         result.setUsername(this.username);
         result.setPassword(this.password);
         return result;
      }
   }
}
