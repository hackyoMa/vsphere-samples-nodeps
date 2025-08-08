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

public interface UpgradeTypes {
   public static final class UpgradeSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private UpgradeTypes.SourceApplianceSpec sourceAppliance;
      private LocationSpec sourceLocation;
      private HistoryMigrationSpec history;
      private UpgradeTypes.VcsaEmbeddedSpec vcsaEmbedded;
      private UpgradeTypes.PscSpec psc;
      private Boolean autoAnswer;
      protected final StructValue __dynamicStructureFields;

      public UpgradeSpec() {
         this(createEmptyStructValue());
      }

      protected UpgradeSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public UpgradeTypes.SourceApplianceSpec getSourceAppliance() {
         return this.sourceAppliance;
      }

      public void setSourceAppliance(UpgradeTypes.SourceApplianceSpec sourceAppliance) {
         this.sourceAppliance = sourceAppliance;
      }

      public LocationSpec getSourceLocation() {
         return this.sourceLocation;
      }

      public void setSourceLocation(LocationSpec sourceLocation) {
         this.sourceLocation = sourceLocation;
      }

      public HistoryMigrationSpec getHistory() {
         return this.history;
      }

      public void setHistory(HistoryMigrationSpec history) {
         this.history = history;
      }

      public UpgradeTypes.VcsaEmbeddedSpec getVcsaEmbedded() {
         return this.vcsaEmbedded;
      }

      public void setVcsaEmbedded(UpgradeTypes.VcsaEmbeddedSpec vcsaEmbedded) {
         this.vcsaEmbedded = vcsaEmbedded;
      }

      public UpgradeTypes.PscSpec getPsc() {
         return this.psc;
      }

      public void setPsc(UpgradeTypes.PscSpec psc) {
         this.psc = psc;
      }

      public Boolean getAutoAnswer() {
         return this.autoAnswer;
      }

      public void setAutoAnswer(Boolean autoAnswer) {
         this.autoAnswer = autoAnswer;
      }

      public StructType _getType() {
         return UpgradeDefinitions.upgradeSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("source_appliance", BindingsUtil.toDataValue(this.sourceAppliance, this._getType().getField("source_appliance")));
         structValue.setField("source_location", BindingsUtil.toDataValue(this.sourceLocation, this._getType().getField("source_location")));
         structValue.setField("history", BindingsUtil.toDataValue(this.history, this._getType().getField("history")));
         structValue.setField("vcsa_embedded", BindingsUtil.toDataValue(this.vcsaEmbedded, this._getType().getField("vcsa_embedded")));
         structValue.setField("psc", BindingsUtil.toDataValue(this.psc, this._getType().getField("psc")));
         structValue.setField("auto_answer", BindingsUtil.toDataValue(this.autoAnswer, this._getType().getField("auto_answer")));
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
         return UpgradeDefinitions.upgradeSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static UpgradeTypes.UpgradeSpec _newInstance(StructValue structValue) {
         return new UpgradeTypes.UpgradeSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(UpgradeDefinitions.upgradeSpec.getName());
      }

      public static final class Builder {
         private UpgradeTypes.SourceApplianceSpec sourceAppliance;
         private LocationSpec sourceLocation;
         private HistoryMigrationSpec history;
         private UpgradeTypes.VcsaEmbeddedSpec vcsaEmbedded;
         private UpgradeTypes.PscSpec psc;
         private Boolean autoAnswer;

         public Builder(UpgradeTypes.SourceApplianceSpec sourceAppliance, LocationSpec sourceLocation) {
            this.sourceAppliance = sourceAppliance;
            this.sourceLocation = sourceLocation;
         }

         public UpgradeTypes.UpgradeSpec.Builder setHistory(HistoryMigrationSpec history) {
            this.history = history;
            return this;
         }

         public UpgradeTypes.UpgradeSpec.Builder setVcsaEmbedded(UpgradeTypes.VcsaEmbeddedSpec vcsaEmbedded) {
            this.vcsaEmbedded = vcsaEmbedded;
            return this;
         }

         public UpgradeTypes.UpgradeSpec.Builder setPsc(UpgradeTypes.PscSpec psc) {
            this.psc = psc;
            return this;
         }

         public UpgradeTypes.UpgradeSpec.Builder setAutoAnswer(Boolean autoAnswer) {
            this.autoAnswer = autoAnswer;
            return this;
         }

         public UpgradeTypes.UpgradeSpec build() {
            UpgradeTypes.UpgradeSpec result = new UpgradeTypes.UpgradeSpec();
            result.setSourceAppliance(this.sourceAppliance);
            result.setSourceLocation(this.sourceLocation);
            result.setHistory(this.history);
            result.setVcsaEmbedded(this.vcsaEmbedded);
            result.setPsc(this.psc);
            result.setAutoAnswer(this.autoAnswer);
            return result;
         }
      }
   }

   public static final class SourceApplianceSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String hostname;
      private Long httpsPort;
      private String sslThumbprint;
      private Boolean sslVerify;
      private String ssoAdminUsername;
      private char[] ssoAdminPassword;
      private char[] rootPassword;
      private Boolean sshVerify;
      private String sshThumbprint;
      protected final StructValue __dynamicStructureFields;

      public SourceApplianceSpec() {
         this(createEmptyStructValue());
      }

      protected SourceApplianceSpec(StructValue __dynamicStructureFields) {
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

      public String getSsoAdminUsername() {
         return this.ssoAdminUsername;
      }

      public void setSsoAdminUsername(String ssoAdminUsername) {
         this.ssoAdminUsername = ssoAdminUsername;
      }

      public char[] getSsoAdminPassword() {
         return this.ssoAdminPassword;
      }

      public void setSsoAdminPassword(char[] ssoAdminPassword) {
         this.ssoAdminPassword = ssoAdminPassword;
      }

      public char[] getRootPassword() {
         return this.rootPassword;
      }

      public void setRootPassword(char[] rootPassword) {
         this.rootPassword = rootPassword;
      }

      public Boolean getSshVerify() {
         return this.sshVerify;
      }

      public void setSshVerify(Boolean sshVerify) {
         this.sshVerify = sshVerify;
      }

      public String getSshThumbprint() {
         return this.sshThumbprint;
      }

      public void setSshThumbprint(String sshThumbprint) {
         this.sshThumbprint = sshThumbprint;
      }

      public StructType _getType() {
         return UpgradeDefinitions.sourceApplianceSpec;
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
         structValue.setField("sso_admin_username", BindingsUtil.toDataValue(this.ssoAdminUsername, this._getType().getField("sso_admin_username")));
         structValue.setField("sso_admin_password", BindingsUtil.toDataValue(this.ssoAdminPassword, this._getType().getField("sso_admin_password")));
         structValue.setField("root_password", BindingsUtil.toDataValue(this.rootPassword, this._getType().getField("root_password")));
         structValue.setField("ssh_verify", BindingsUtil.toDataValue(this.sshVerify, this._getType().getField("ssh_verify")));
         structValue.setField("ssh_thumbprint", BindingsUtil.toDataValue(this.sshThumbprint, this._getType().getField("ssh_thumbprint")));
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
         return UpgradeDefinitions.sourceApplianceSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static UpgradeTypes.SourceApplianceSpec _newInstance(StructValue structValue) {
         return new UpgradeTypes.SourceApplianceSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(UpgradeDefinitions.sourceApplianceSpec.getName());
      }

      public static final class Builder {
         private String hostname;
         private Long httpsPort;
         private String sslThumbprint;
         private Boolean sslVerify;
         private String ssoAdminUsername;
         private char[] ssoAdminPassword;
         private char[] rootPassword;
         private Boolean sshVerify;
         private String sshThumbprint;

         public Builder(String hostname, String ssoAdminUsername, char[] ssoAdminPassword, char[] rootPassword) {
            this.hostname = hostname;
            this.ssoAdminUsername = ssoAdminUsername;
            this.ssoAdminPassword = ssoAdminPassword;
            this.rootPassword = rootPassword;
         }

         public UpgradeTypes.SourceApplianceSpec.Builder setHttpsPort(Long httpsPort) {
            this.httpsPort = httpsPort;
            return this;
         }

         public UpgradeTypes.SourceApplianceSpec.Builder setSslThumbprint(String sslThumbprint) {
            this.sslThumbprint = sslThumbprint;
            return this;
         }

         public UpgradeTypes.SourceApplianceSpec.Builder setSslVerify(Boolean sslVerify) {
            this.sslVerify = sslVerify;
            return this;
         }

         public UpgradeTypes.SourceApplianceSpec.Builder setSshVerify(Boolean sshVerify) {
            this.sshVerify = sshVerify;
            return this;
         }

         public UpgradeTypes.SourceApplianceSpec.Builder setSshThumbprint(String sshThumbprint) {
            this.sshThumbprint = sshThumbprint;
            return this;
         }

         public UpgradeTypes.SourceApplianceSpec build() {
            UpgradeTypes.SourceApplianceSpec result = new UpgradeTypes.SourceApplianceSpec();
            result.setHostname(this.hostname);
            result.setHttpsPort(this.httpsPort);
            result.setSslThumbprint(this.sslThumbprint);
            result.setSslVerify(this.sslVerify);
            result.setSsoAdminUsername(this.ssoAdminUsername);
            result.setSsoAdminPassword(this.ssoAdminPassword);
            result.setRootPassword(this.rootPassword);
            result.setSshVerify(this.sshVerify);
            result.setSshThumbprint(this.sshThumbprint);
            return result;
         }
      }
   }

   public static final class PscSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private boolean ceipEnabled;
      protected final StructValue __dynamicStructureFields;

      public PscSpec() {
         this(createEmptyStructValue());
      }

      protected PscSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public boolean getCeipEnabled() {
         return this.ceipEnabled;
      }

      public void setCeipEnabled(boolean ceipEnabled) {
         this.ceipEnabled = ceipEnabled;
      }

      public StructType _getType() {
         return UpgradeDefinitions.pscSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("ceip_enabled", BindingsUtil.toDataValue(this.ceipEnabled, this._getType().getField("ceip_enabled")));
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
         return UpgradeDefinitions.pscSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static UpgradeTypes.PscSpec _newInstance(StructValue structValue) {
         return new UpgradeTypes.PscSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(UpgradeDefinitions.pscSpec.getName());
      }

      public static final class Builder {
         private boolean ceipEnabled;

         public Builder(boolean ceipEnabled) {
            this.ceipEnabled = ceipEnabled;
         }

         public UpgradeTypes.PscSpec build() {
            UpgradeTypes.PscSpec result = new UpgradeTypes.PscSpec();
            result.setCeipEnabled(this.ceipEnabled);
            return result;
         }
      }
   }

   public static final class VcsaEmbeddedSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private boolean ceipEnabled;
      protected final StructValue __dynamicStructureFields;

      public VcsaEmbeddedSpec() {
         this(createEmptyStructValue());
      }

      protected VcsaEmbeddedSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public boolean getCeipEnabled() {
         return this.ceipEnabled;
      }

      public void setCeipEnabled(boolean ceipEnabled) {
         this.ceipEnabled = ceipEnabled;
      }

      public StructType _getType() {
         return UpgradeDefinitions.vcsaEmbeddedSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("ceip_enabled", BindingsUtil.toDataValue(this.ceipEnabled, this._getType().getField("ceip_enabled")));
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
         return UpgradeDefinitions.vcsaEmbeddedSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static UpgradeTypes.VcsaEmbeddedSpec _newInstance(StructValue structValue) {
         return new UpgradeTypes.VcsaEmbeddedSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(UpgradeDefinitions.vcsaEmbeddedSpec.getName());
      }

      public static final class Builder {
         private boolean ceipEnabled;

         public Builder(boolean ceipEnabled) {
            this.ceipEnabled = ceipEnabled;
         }

         public UpgradeTypes.VcsaEmbeddedSpec build() {
            UpgradeTypes.VcsaEmbeddedSpec result = new UpgradeTypes.VcsaEmbeddedSpec();
            result.setCeipEnabled(this.ceipEnabled);
            return result;
         }
      }
   }
}
