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

public final class ReplicatedPscSpec implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String ssoSiteName;
   private String partnerHostname;
   private Long httpsPort;
   private String ssoAdminPassword;
   private String sslThumbprint;
   private Boolean sslVerify;
   protected final StructValue __dynamicStructureFields;

   public ReplicatedPscSpec() {
      this(createEmptyStructValue());
   }

   protected ReplicatedPscSpec(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getSsoSiteName() {
      return this.ssoSiteName;
   }

   public void setSsoSiteName(String ssoSiteName) {
      this.ssoSiteName = ssoSiteName;
   }

   public String getPartnerHostname() {
      return this.partnerHostname;
   }

   public void setPartnerHostname(String partnerHostname) {
      this.partnerHostname = partnerHostname;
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
      return StructDefinitions.replicatedPscSpec;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("sso_site_name", BindingsUtil.toDataValue(this.ssoSiteName, this._getType().getField("sso_site_name")));
      structValue.setField("partner_hostname", BindingsUtil.toDataValue(this.partnerHostname, this._getType().getField("partner_hostname")));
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
      return StructDefinitions.replicatedPscSpec;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static ReplicatedPscSpec _newInstance(StructValue structValue) {
      return new ReplicatedPscSpec(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.replicatedPscSpec.getName());
   }

   public static final class Builder {
      private String ssoSiteName;
      private String partnerHostname;
      private Long httpsPort;
      private String ssoAdminPassword;
      private String sslThumbprint;
      private Boolean sslVerify;

      public Builder(String partnerHostname, String ssoAdminPassword) {
         this.partnerHostname = partnerHostname;
         this.ssoAdminPassword = ssoAdminPassword;
      }

      public ReplicatedPscSpec.Builder setSsoSiteName(String ssoSiteName) {
         this.ssoSiteName = ssoSiteName;
         return this;
      }

      public ReplicatedPscSpec.Builder setHttpsPort(Long httpsPort) {
         this.httpsPort = httpsPort;
         return this;
      }

      public ReplicatedPscSpec.Builder setSslThumbprint(String sslThumbprint) {
         this.sslThumbprint = sslThumbprint;
         return this;
      }

      public ReplicatedPscSpec.Builder setSslVerify(Boolean sslVerify) {
         this.sslVerify = sslVerify;
         return this;
      }

      public ReplicatedPscSpec build() {
         ReplicatedPscSpec result = new ReplicatedPscSpec();
         result.setSsoSiteName(this.ssoSiteName);
         result.setPartnerHostname(this.partnerHostname);
         result.setHttpsPort(this.httpsPort);
         result.setSsoAdminPassword(this.ssoAdminPassword);
         result.setSslThumbprint(this.sslThumbprint);
         result.setSslVerify(this.sslVerify);
         return result;
      }
   }
}
