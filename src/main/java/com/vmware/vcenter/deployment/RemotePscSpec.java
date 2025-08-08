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

public final class RemotePscSpec implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String pscHostname;
   private Long httpsPort;
   private String ssoAdminPassword;
   private String sslThumbprint;
   private Boolean sslVerify;
   protected final StructValue __dynamicStructureFields;

   public RemotePscSpec() {
      this(createEmptyStructValue());
   }

   protected RemotePscSpec(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getPscHostname() {
      return this.pscHostname;
   }

   public void setPscHostname(String pscHostname) {
      this.pscHostname = pscHostname;
   }

   public Long getHttpsPort() {
      return this.httpsPort;
   }

   public void setHttpsPort(Long httpsPort) {
      this.httpsPort = httpsPort;
   }

   public String getSsoAdminPassword() {
      return this.ssoAdminPassword;
   }

   public void setSsoAdminPassword(String ssoAdminPassword) {
      this.ssoAdminPassword = ssoAdminPassword;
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

   public StructType _getType() {
      return StructDefinitions.remotePscSpec;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("psc_hostname", BindingsUtil.toDataValue(this.pscHostname, this._getType().getField("psc_hostname")));
      structValue.setField("https_port", BindingsUtil.toDataValue(this.httpsPort, this._getType().getField("https_port")));
      structValue.setField("sso_admin_password", BindingsUtil.toDataValue(this.ssoAdminPassword, this._getType().getField("sso_admin_password")));
      structValue.setField("ssl_thumbprint", BindingsUtil.toDataValue(this.sslThumbprint, this._getType().getField("ssl_thumbprint")));
      structValue.setField("ssl_verify", BindingsUtil.toDataValue(this.sslVerify, this._getType().getField("ssl_verify")));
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
      return StructDefinitions.remotePscSpec;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static RemotePscSpec _newInstance(StructValue structValue) {
      return new RemotePscSpec(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.remotePscSpec.getName());
   }

   public static final class Builder {
      private String pscHostname;
      private Long httpsPort;
      private String ssoAdminPassword;
      private String sslThumbprint;
      private Boolean sslVerify;

      public Builder(String pscHostname, String ssoAdminPassword) {
         this.pscHostname = pscHostname;
         this.ssoAdminPassword = ssoAdminPassword;
      }

      public RemotePscSpec.Builder setHttpsPort(Long httpsPort) {
         this.httpsPort = httpsPort;
         return this;
      }

      public RemotePscSpec.Builder setSslThumbprint(String sslThumbprint) {
         this.sslThumbprint = sslThumbprint;
         return this;
      }

      public RemotePscSpec.Builder setSslVerify(Boolean sslVerify) {
         this.sslVerify = sslVerify;
         return this;
      }

      public RemotePscSpec build() {
         RemotePscSpec result = new RemotePscSpec();
         result.setPscHostname(this.pscHostname);
         result.setHttpsPort(this.httpsPort);
         result.setSsoAdminPassword(this.ssoAdminPassword);
         result.setSslThumbprint(this.sslThumbprint);
         result.setSslVerify(this.sslVerify);
         return result;
      }
   }
}
