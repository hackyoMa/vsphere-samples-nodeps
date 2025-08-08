package com.vmware.vcenter.hvc;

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

public interface LinksTypes {
   public static final class CertificateInfo implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String sslThumbprint;
      protected final StructValue __dynamicStructureFields;

      public CertificateInfo() {
         this(createEmptyStructValue());
      }

      protected CertificateInfo(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getSslThumbprint() {
         return this.sslThumbprint;
      }

      public void setSslThumbprint(String sslThumbprint) {
         this.sslThumbprint = sslThumbprint;
      }

      public StructType _getType() {
         return LinksDefinitions.certificateInfo;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("ssl_thumbprint", BindingsUtil.toDataValue(this.sslThumbprint, this._getType().getField("ssl_thumbprint")));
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
         return LinksDefinitions.certificateInfo;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static LinksTypes.CertificateInfo _newInstance(StructValue structValue) {
         return new LinksTypes.CertificateInfo(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(LinksDefinitions.certificateInfo.getName());
      }

      public static final class Builder {
         private String sslThumbprint;

         public Builder(String sslThumbprint) {
            this.sslThumbprint = sslThumbprint;
         }

         public LinksTypes.CertificateInfo build() {
            LinksTypes.CertificateInfo result = new LinksTypes.CertificateInfo();
            result.setSslThumbprint(this.sslThumbprint);
            return result;
         }
      }
   }

   public static final class CreateSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String pscHostname;
      private String port;
      private String domainName;
      private String username;
      private char[] password;
      private String sslThumbprint;
      private Set<String> adminGroups;
      protected final StructValue __dynamicStructureFields;

      public CreateSpec() {
         this(createEmptyStructValue());
      }

      protected CreateSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getPscHostname() {
         return this.pscHostname;
      }

      public void setPscHostname(String pscHostname) {
         this.pscHostname = pscHostname;
      }

      public String getPort() {
         return this.port;
      }

      public void setPort(String port) {
         this.port = port;
      }

      public String getDomainName() {
         return this.domainName;
      }

      public void setDomainName(String domainName) {
         this.domainName = domainName;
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

      public String getSslThumbprint() {
         return this.sslThumbprint;
      }

      public void setSslThumbprint(String sslThumbprint) {
         this.sslThumbprint = sslThumbprint;
      }

      public Set<String> getAdminGroups() {
         return this.adminGroups;
      }

      public void setAdminGroups(Set<String> adminGroups) {
         this.adminGroups = adminGroups;
      }

      public StructType _getType() {
         return LinksDefinitions.createSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("psc_hostname", BindingsUtil.toDataValue(this.pscHostname, this._getType().getField("psc_hostname")));
         structValue.setField("port", BindingsUtil.toDataValue(this.port, this._getType().getField("port")));
         structValue.setField("domain_name", BindingsUtil.toDataValue(this.domainName, this._getType().getField("domain_name")));
         structValue.setField("username", BindingsUtil.toDataValue(this.username, this._getType().getField("username")));
         structValue.setField("password", BindingsUtil.toDataValue(this.password, this._getType().getField("password")));
         structValue.setField("ssl_thumbprint", BindingsUtil.toDataValue(this.sslThumbprint, this._getType().getField("ssl_thumbprint")));
         structValue.setField("admin_groups", BindingsUtil.toDataValue(this.adminGroups, this._getType().getField("admin_groups")));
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
         return LinksDefinitions.createSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static LinksTypes.CreateSpec _newInstance(StructValue structValue) {
         return new LinksTypes.CreateSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(LinksDefinitions.createSpec.getName());
      }

      public static final class Builder {
         private String pscHostname;
         private String port;
         private String domainName;
         private String username;
         private char[] password;
         private String sslThumbprint;
         private Set<String> adminGroups;

         public Builder(String pscHostname, String domainName, String username, char[] password) {
            this.pscHostname = pscHostname;
            this.domainName = domainName;
            this.username = username;
            this.password = password;
         }

         public LinksTypes.CreateSpec.Builder setPort(String port) {
            this.port = port;
            return this;
         }

         public LinksTypes.CreateSpec.Builder setSslThumbprint(String sslThumbprint) {
            this.sslThumbprint = sslThumbprint;
            return this;
         }

         public LinksTypes.CreateSpec.Builder setAdminGroups(Set<String> adminGroups) {
            this.adminGroups = adminGroups;
            return this;
         }

         public LinksTypes.CreateSpec build() {
            LinksTypes.CreateSpec result = new LinksTypes.CreateSpec();
            result.setPscHostname(this.pscHostname);
            result.setPort(this.port);
            result.setDomainName(this.domainName);
            result.setUsername(this.username);
            result.setPassword(this.password);
            result.setSslThumbprint(this.sslThumbprint);
            result.setAdminGroups(this.adminGroups);
            return result;
         }
      }
   }

   public static final class Summary implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String link;
      private String displayName;
      protected final StructValue __dynamicStructureFields;

      public Summary() {
         this(createEmptyStructValue());
      }

      protected Summary(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getLink() {
         return this.link;
      }

      public void setLink(String link) {
         this.link = link;
      }

      public String getDisplayName() {
         return this.displayName;
      }

      public void setDisplayName(String displayName) {
         this.displayName = displayName;
      }

      public StructType _getType() {
         return LinksDefinitions.summary;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("link", BindingsUtil.toDataValue(this.link, this._getType().getField("link")));
         structValue.setField("display_name", BindingsUtil.toDataValue(this.displayName, this._getType().getField("display_name")));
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
         return LinksDefinitions.summary;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static LinksTypes.Summary _newInstance(StructValue structValue) {
         return new LinksTypes.Summary(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(LinksDefinitions.summary.getName());
      }

      public static final class Builder {
         private String link;
         private String displayName;

         public Builder(String link, String displayName) {
            this.link = link;
            this.displayName = displayName;
         }

         public LinksTypes.Summary build() {
            LinksTypes.Summary result = new LinksTypes.Summary();
            result.setLink(this.link);
            result.setDisplayName(this.displayName);
            return result;
         }
      }
   }
}
