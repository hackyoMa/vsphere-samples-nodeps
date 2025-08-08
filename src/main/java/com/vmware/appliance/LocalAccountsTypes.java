package com.vmware.appliance;

import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.util.Calendar;
import java.util.List;
import java.util.Set;
import org.apache.commons.lang.Validate;

public interface LocalAccountsTypes {
   public static final class UpdateConfig implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private char[] password;
      private char[] oldPassword;
      private String fullName;
      private String email;
      private List<String> roles;
      private Boolean enabled;
      private Boolean passwordExpires;
      private Calendar passwordExpiresAt;
      private Boolean inactiveAfterPasswordExpiration;
      private Long daysAfterPasswordExpiration;
      private Long minDaysBetweenPasswordChange;
      private Long maxDaysBetweenPasswordChange;
      private Long warnDaysBeforePasswordExpiration;
      protected final StructValue __dynamicStructureFields;

      public UpdateConfig() {
         this(createEmptyStructValue());
      }

      protected UpdateConfig(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public char[] getPassword() {
         return this.password;
      }

      public void setPassword(char[] password) {
         this.password = password;
      }

      public char[] getOldPassword() {
         return this.oldPassword;
      }

      public void setOldPassword(char[] oldPassword) {
         this.oldPassword = oldPassword;
      }

      public String getFullName() {
         return this.fullName;
      }

      public void setFullName(String fullName) {
         this.fullName = fullName;
      }

      public String getEmail() {
         return this.email;
      }

      public void setEmail(String email) {
         this.email = email;
      }

      public List<String> getRoles() {
         return this.roles;
      }

      public void setRoles(List<String> roles) {
         this.roles = roles;
      }

      public Boolean getEnabled() {
         return this.enabled;
      }

      public void setEnabled(Boolean enabled) {
         this.enabled = enabled;
      }

      public Boolean getPasswordExpires() {
         return this.passwordExpires;
      }

      public void setPasswordExpires(Boolean passwordExpires) {
         this.passwordExpires = passwordExpires;
      }

      public Calendar getPasswordExpiresAt() {
         return this.passwordExpiresAt;
      }

      public void setPasswordExpiresAt(Calendar passwordExpiresAt) {
         this.passwordExpiresAt = passwordExpiresAt;
      }

      public Boolean getInactiveAfterPasswordExpiration() {
         return this.inactiveAfterPasswordExpiration;
      }

      public void setInactiveAfterPasswordExpiration(Boolean inactiveAfterPasswordExpiration) {
         this.inactiveAfterPasswordExpiration = inactiveAfterPasswordExpiration;
      }

      public Long getDaysAfterPasswordExpiration() {
         return this.daysAfterPasswordExpiration;
      }

      public void setDaysAfterPasswordExpiration(Long daysAfterPasswordExpiration) {
         this.daysAfterPasswordExpiration = daysAfterPasswordExpiration;
      }

      public Long getMinDaysBetweenPasswordChange() {
         return this.minDaysBetweenPasswordChange;
      }

      public void setMinDaysBetweenPasswordChange(Long minDaysBetweenPasswordChange) {
         this.minDaysBetweenPasswordChange = minDaysBetweenPasswordChange;
      }

      public Long getMaxDaysBetweenPasswordChange() {
         return this.maxDaysBetweenPasswordChange;
      }

      public void setMaxDaysBetweenPasswordChange(Long maxDaysBetweenPasswordChange) {
         this.maxDaysBetweenPasswordChange = maxDaysBetweenPasswordChange;
      }

      public Long getWarnDaysBeforePasswordExpiration() {
         return this.warnDaysBeforePasswordExpiration;
      }

      public void setWarnDaysBeforePasswordExpiration(Long warnDaysBeforePasswordExpiration) {
         this.warnDaysBeforePasswordExpiration = warnDaysBeforePasswordExpiration;
      }

      public StructType _getType() {
         return LocalAccountsDefinitions.updateConfig;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("password", BindingsUtil.toDataValue(this.password, this._getType().getField("password")));
         structValue.setField("old_password", BindingsUtil.toDataValue(this.oldPassword, this._getType().getField("old_password")));
         structValue.setField("full_name", BindingsUtil.toDataValue(this.fullName, this._getType().getField("full_name")));
         structValue.setField("email", BindingsUtil.toDataValue(this.email, this._getType().getField("email")));
         structValue.setField("roles", BindingsUtil.toDataValue(this.roles, this._getType().getField("roles")));
         structValue.setField("enabled", BindingsUtil.toDataValue(this.enabled, this._getType().getField("enabled")));
         structValue.setField("password_expires", BindingsUtil.toDataValue(this.passwordExpires, this._getType().getField("password_expires")));
         structValue.setField("password_expires_at", BindingsUtil.toDataValue(this.passwordExpiresAt, this._getType().getField("password_expires_at")));
         structValue.setField("inactive_after_password_expiration", BindingsUtil.toDataValue(this.inactiveAfterPasswordExpiration, this._getType().getField("inactive_after_password_expiration")));
         structValue.setField("days_after_password_expiration", BindingsUtil.toDataValue(this.daysAfterPasswordExpiration, this._getType().getField("days_after_password_expiration")));
         structValue.setField("min_days_between_password_change", BindingsUtil.toDataValue(this.minDaysBetweenPasswordChange, this._getType().getField("min_days_between_password_change")));
         structValue.setField("max_days_between_password_change", BindingsUtil.toDataValue(this.maxDaysBetweenPasswordChange, this._getType().getField("max_days_between_password_change")));
         structValue.setField("warn_days_before_password_expiration", BindingsUtil.toDataValue(this.warnDaysBeforePasswordExpiration, this._getType().getField("warn_days_before_password_expiration")));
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
         return LocalAccountsDefinitions.updateConfig;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static LocalAccountsTypes.UpdateConfig _newInstance(StructValue structValue) {
         return new LocalAccountsTypes.UpdateConfig(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(LocalAccountsDefinitions.updateConfig.getName());
      }

      public static final class Builder {
         private char[] password;
         private char[] oldPassword;
         private String fullName;
         private String email;
         private List<String> roles;
         private Boolean enabled;
         private Boolean passwordExpires;
         private Calendar passwordExpiresAt;
         private Boolean inactiveAfterPasswordExpiration;
         private Long daysAfterPasswordExpiration;
         private Long minDaysBetweenPasswordChange;
         private Long maxDaysBetweenPasswordChange;
         private Long warnDaysBeforePasswordExpiration;

         public LocalAccountsTypes.UpdateConfig.Builder setPassword(char[] password) {
            this.password = password;
            return this;
         }

         public LocalAccountsTypes.UpdateConfig.Builder setOldPassword(char[] oldPassword) {
            this.oldPassword = oldPassword;
            return this;
         }

         public LocalAccountsTypes.UpdateConfig.Builder setFullName(String fullName) {
            this.fullName = fullName;
            return this;
         }

         public LocalAccountsTypes.UpdateConfig.Builder setEmail(String email) {
            this.email = email;
            return this;
         }

         public LocalAccountsTypes.UpdateConfig.Builder setRoles(List<String> roles) {
            this.roles = roles;
            return this;
         }

         public LocalAccountsTypes.UpdateConfig.Builder setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
         }

         public LocalAccountsTypes.UpdateConfig.Builder setPasswordExpires(Boolean passwordExpires) {
            this.passwordExpires = passwordExpires;
            return this;
         }

         public LocalAccountsTypes.UpdateConfig.Builder setPasswordExpiresAt(Calendar passwordExpiresAt) {
            this.passwordExpiresAt = passwordExpiresAt;
            return this;
         }

         public LocalAccountsTypes.UpdateConfig.Builder setInactiveAfterPasswordExpiration(Boolean inactiveAfterPasswordExpiration) {
            this.inactiveAfterPasswordExpiration = inactiveAfterPasswordExpiration;
            return this;
         }

         public LocalAccountsTypes.UpdateConfig.Builder setDaysAfterPasswordExpiration(Long daysAfterPasswordExpiration) {
            this.daysAfterPasswordExpiration = daysAfterPasswordExpiration;
            return this;
         }

         public LocalAccountsTypes.UpdateConfig.Builder setMinDaysBetweenPasswordChange(Long minDaysBetweenPasswordChange) {
            this.minDaysBetweenPasswordChange = minDaysBetweenPasswordChange;
            return this;
         }

         public LocalAccountsTypes.UpdateConfig.Builder setMaxDaysBetweenPasswordChange(Long maxDaysBetweenPasswordChange) {
            this.maxDaysBetweenPasswordChange = maxDaysBetweenPasswordChange;
            return this;
         }

         public LocalAccountsTypes.UpdateConfig.Builder setWarnDaysBeforePasswordExpiration(Long warnDaysBeforePasswordExpiration) {
            this.warnDaysBeforePasswordExpiration = warnDaysBeforePasswordExpiration;
            return this;
         }

         public LocalAccountsTypes.UpdateConfig build() {
            LocalAccountsTypes.UpdateConfig result = new LocalAccountsTypes.UpdateConfig();
            result.setPassword(this.password);
            result.setOldPassword(this.oldPassword);
            result.setFullName(this.fullName);
            result.setEmail(this.email);
            result.setRoles(this.roles);
            result.setEnabled(this.enabled);
            result.setPasswordExpires(this.passwordExpires);
            result.setPasswordExpiresAt(this.passwordExpiresAt);
            result.setInactiveAfterPasswordExpiration(this.inactiveAfterPasswordExpiration);
            result.setDaysAfterPasswordExpiration(this.daysAfterPasswordExpiration);
            result.setMinDaysBetweenPasswordChange(this.minDaysBetweenPasswordChange);
            result.setMaxDaysBetweenPasswordChange(this.maxDaysBetweenPasswordChange);
            result.setWarnDaysBeforePasswordExpiration(this.warnDaysBeforePasswordExpiration);
            return result;
         }
      }
   }

   public static final class Config implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private char[] password;
      private char[] oldPassword;
      private String fullName;
      private String email;
      private List<String> roles;
      private Boolean enabled;
      private Boolean passwordExpires;
      private Calendar passwordExpiresAt;
      private Boolean inactiveAfterPasswordExpiration;
      private Long daysAfterPasswordExpiration;
      private Long minDaysBetweenPasswordChange;
      private Long maxDaysBetweenPasswordChange;
      private Long warnDaysBeforePasswordExpiration;
      protected final StructValue __dynamicStructureFields;

      public Config() {
         this(createEmptyStructValue());
      }

      protected Config(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public char[] getPassword() {
         return this.password;
      }

      public void setPassword(char[] password) {
         this.password = password;
      }

      public char[] getOldPassword() {
         return this.oldPassword;
      }

      public void setOldPassword(char[] oldPassword) {
         this.oldPassword = oldPassword;
      }

      public String getFullName() {
         return this.fullName;
      }

      public void setFullName(String fullName) {
         this.fullName = fullName;
      }

      public String getEmail() {
         return this.email;
      }

      public void setEmail(String email) {
         this.email = email;
      }

      public List<String> getRoles() {
         return this.roles;
      }

      public void setRoles(List<String> roles) {
         this.roles = roles;
      }

      public Boolean getEnabled() {
         return this.enabled;
      }

      public void setEnabled(Boolean enabled) {
         this.enabled = enabled;
      }

      public Boolean getPasswordExpires() {
         return this.passwordExpires;
      }

      public void setPasswordExpires(Boolean passwordExpires) {
         this.passwordExpires = passwordExpires;
      }

      public Calendar getPasswordExpiresAt() {
         return this.passwordExpiresAt;
      }

      public void setPasswordExpiresAt(Calendar passwordExpiresAt) {
         this.passwordExpiresAt = passwordExpiresAt;
      }

      public Boolean getInactiveAfterPasswordExpiration() {
         return this.inactiveAfterPasswordExpiration;
      }

      public void setInactiveAfterPasswordExpiration(Boolean inactiveAfterPasswordExpiration) {
         this.inactiveAfterPasswordExpiration = inactiveAfterPasswordExpiration;
      }

      public Long getDaysAfterPasswordExpiration() {
         return this.daysAfterPasswordExpiration;
      }

      public void setDaysAfterPasswordExpiration(Long daysAfterPasswordExpiration) {
         this.daysAfterPasswordExpiration = daysAfterPasswordExpiration;
      }

      public Long getMinDaysBetweenPasswordChange() {
         return this.minDaysBetweenPasswordChange;
      }

      public void setMinDaysBetweenPasswordChange(Long minDaysBetweenPasswordChange) {
         this.minDaysBetweenPasswordChange = minDaysBetweenPasswordChange;
      }

      public Long getMaxDaysBetweenPasswordChange() {
         return this.maxDaysBetweenPasswordChange;
      }

      public void setMaxDaysBetweenPasswordChange(Long maxDaysBetweenPasswordChange) {
         this.maxDaysBetweenPasswordChange = maxDaysBetweenPasswordChange;
      }

      public Long getWarnDaysBeforePasswordExpiration() {
         return this.warnDaysBeforePasswordExpiration;
      }

      public void setWarnDaysBeforePasswordExpiration(Long warnDaysBeforePasswordExpiration) {
         this.warnDaysBeforePasswordExpiration = warnDaysBeforePasswordExpiration;
      }

      public StructType _getType() {
         return LocalAccountsDefinitions.config;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("password", BindingsUtil.toDataValue(this.password, this._getType().getField("password")));
         structValue.setField("old_password", BindingsUtil.toDataValue(this.oldPassword, this._getType().getField("old_password")));
         structValue.setField("full_name", BindingsUtil.toDataValue(this.fullName, this._getType().getField("full_name")));
         structValue.setField("email", BindingsUtil.toDataValue(this.email, this._getType().getField("email")));
         structValue.setField("roles", BindingsUtil.toDataValue(this.roles, this._getType().getField("roles")));
         structValue.setField("enabled", BindingsUtil.toDataValue(this.enabled, this._getType().getField("enabled")));
         structValue.setField("password_expires", BindingsUtil.toDataValue(this.passwordExpires, this._getType().getField("password_expires")));
         structValue.setField("password_expires_at", BindingsUtil.toDataValue(this.passwordExpiresAt, this._getType().getField("password_expires_at")));
         structValue.setField("inactive_after_password_expiration", BindingsUtil.toDataValue(this.inactiveAfterPasswordExpiration, this._getType().getField("inactive_after_password_expiration")));
         structValue.setField("days_after_password_expiration", BindingsUtil.toDataValue(this.daysAfterPasswordExpiration, this._getType().getField("days_after_password_expiration")));
         structValue.setField("min_days_between_password_change", BindingsUtil.toDataValue(this.minDaysBetweenPasswordChange, this._getType().getField("min_days_between_password_change")));
         structValue.setField("max_days_between_password_change", BindingsUtil.toDataValue(this.maxDaysBetweenPasswordChange, this._getType().getField("max_days_between_password_change")));
         structValue.setField("warn_days_before_password_expiration", BindingsUtil.toDataValue(this.warnDaysBeforePasswordExpiration, this._getType().getField("warn_days_before_password_expiration")));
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
         return LocalAccountsDefinitions.config;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static LocalAccountsTypes.Config _newInstance(StructValue structValue) {
         return new LocalAccountsTypes.Config(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(LocalAccountsDefinitions.config.getName());
      }

      public static final class Builder {
         private char[] password;
         private char[] oldPassword;
         private String fullName;
         private String email;
         private List<String> roles;
         private Boolean enabled;
         private Boolean passwordExpires;
         private Calendar passwordExpiresAt;
         private Boolean inactiveAfterPasswordExpiration;
         private Long daysAfterPasswordExpiration;
         private Long minDaysBetweenPasswordChange;
         private Long maxDaysBetweenPasswordChange;
         private Long warnDaysBeforePasswordExpiration;

         public Builder(char[] password, List<String> roles) {
            this.password = password;
            this.roles = roles;
         }

         public LocalAccountsTypes.Config.Builder setOldPassword(char[] oldPassword) {
            this.oldPassword = oldPassword;
            return this;
         }

         public LocalAccountsTypes.Config.Builder setFullName(String fullName) {
            this.fullName = fullName;
            return this;
         }

         public LocalAccountsTypes.Config.Builder setEmail(String email) {
            this.email = email;
            return this;
         }

         public LocalAccountsTypes.Config.Builder setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
         }

         public LocalAccountsTypes.Config.Builder setPasswordExpires(Boolean passwordExpires) {
            this.passwordExpires = passwordExpires;
            return this;
         }

         public LocalAccountsTypes.Config.Builder setPasswordExpiresAt(Calendar passwordExpiresAt) {
            this.passwordExpiresAt = passwordExpiresAt;
            return this;
         }

         public LocalAccountsTypes.Config.Builder setInactiveAfterPasswordExpiration(Boolean inactiveAfterPasswordExpiration) {
            this.inactiveAfterPasswordExpiration = inactiveAfterPasswordExpiration;
            return this;
         }

         public LocalAccountsTypes.Config.Builder setDaysAfterPasswordExpiration(Long daysAfterPasswordExpiration) {
            this.daysAfterPasswordExpiration = daysAfterPasswordExpiration;
            return this;
         }

         public LocalAccountsTypes.Config.Builder setMinDaysBetweenPasswordChange(Long minDaysBetweenPasswordChange) {
            this.minDaysBetweenPasswordChange = minDaysBetweenPasswordChange;
            return this;
         }

         public LocalAccountsTypes.Config.Builder setMaxDaysBetweenPasswordChange(Long maxDaysBetweenPasswordChange) {
            this.maxDaysBetweenPasswordChange = maxDaysBetweenPasswordChange;
            return this;
         }

         public LocalAccountsTypes.Config.Builder setWarnDaysBeforePasswordExpiration(Long warnDaysBeforePasswordExpiration) {
            this.warnDaysBeforePasswordExpiration = warnDaysBeforePasswordExpiration;
            return this;
         }

         public LocalAccountsTypes.Config build() {
            LocalAccountsTypes.Config result = new LocalAccountsTypes.Config();
            result.setPassword(this.password);
            result.setOldPassword(this.oldPassword);
            result.setFullName(this.fullName);
            result.setEmail(this.email);
            result.setRoles(this.roles);
            result.setEnabled(this.enabled);
            result.setPasswordExpires(this.passwordExpires);
            result.setPasswordExpiresAt(this.passwordExpiresAt);
            result.setInactiveAfterPasswordExpiration(this.inactiveAfterPasswordExpiration);
            result.setDaysAfterPasswordExpiration(this.daysAfterPasswordExpiration);
            result.setMinDaysBetweenPasswordChange(this.minDaysBetweenPasswordChange);
            result.setMaxDaysBetweenPasswordChange(this.maxDaysBetweenPasswordChange);
            result.setWarnDaysBeforePasswordExpiration(this.warnDaysBeforePasswordExpiration);
            return result;
         }
      }
   }

   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String fullname;
      private String email;
      private List<String> roles;
      private boolean enabled;
      private boolean hasPassword;
      private Calendar lastPasswordChange;
      private Calendar passwordExpiresAt;
      private Calendar inactiveAt;
      private Long minDaysBetweenPasswordChange;
      private Long maxDaysBetweenPasswordChange;
      private Long warnDaysBeforePasswordExpiration;
      protected final StructValue __dynamicStructureFields;

      public Info() {
         this(createEmptyStructValue());
      }

      protected Info(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getFullname() {
         return this.fullname;
      }

      public void setFullname(String fullname) {
         this.fullname = fullname;
      }

      public String getEmail() {
         return this.email;
      }

      public void setEmail(String email) {
         this.email = email;
      }

      public List<String> getRoles() {
         return this.roles;
      }

      public void setRoles(List<String> roles) {
         this.roles = roles;
      }

      public boolean getEnabled() {
         return this.enabled;
      }

      public void setEnabled(boolean enabled) {
         this.enabled = enabled;
      }

      public boolean getHasPassword() {
         return this.hasPassword;
      }

      public void setHasPassword(boolean hasPassword) {
         this.hasPassword = hasPassword;
      }

      public Calendar getLastPasswordChange() {
         return this.lastPasswordChange;
      }

      public void setLastPasswordChange(Calendar lastPasswordChange) {
         this.lastPasswordChange = lastPasswordChange;
      }

      public Calendar getPasswordExpiresAt() {
         return this.passwordExpiresAt;
      }

      public void setPasswordExpiresAt(Calendar passwordExpiresAt) {
         this.passwordExpiresAt = passwordExpiresAt;
      }

      public Calendar getInactiveAt() {
         return this.inactiveAt;
      }

      public void setInactiveAt(Calendar inactiveAt) {
         this.inactiveAt = inactiveAt;
      }

      public Long getMinDaysBetweenPasswordChange() {
         return this.minDaysBetweenPasswordChange;
      }

      public void setMinDaysBetweenPasswordChange(Long minDaysBetweenPasswordChange) {
         this.minDaysBetweenPasswordChange = minDaysBetweenPasswordChange;
      }

      public Long getMaxDaysBetweenPasswordChange() {
         return this.maxDaysBetweenPasswordChange;
      }

      public void setMaxDaysBetweenPasswordChange(Long maxDaysBetweenPasswordChange) {
         this.maxDaysBetweenPasswordChange = maxDaysBetweenPasswordChange;
      }

      public Long getWarnDaysBeforePasswordExpiration() {
         return this.warnDaysBeforePasswordExpiration;
      }

      public void setWarnDaysBeforePasswordExpiration(Long warnDaysBeforePasswordExpiration) {
         this.warnDaysBeforePasswordExpiration = warnDaysBeforePasswordExpiration;
      }

      public StructType _getType() {
         return LocalAccountsDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("fullname", BindingsUtil.toDataValue(this.fullname, this._getType().getField("fullname")));
         structValue.setField("email", BindingsUtil.toDataValue(this.email, this._getType().getField("email")));
         structValue.setField("roles", BindingsUtil.toDataValue(this.roles, this._getType().getField("roles")));
         structValue.setField("enabled", BindingsUtil.toDataValue(this.enabled, this._getType().getField("enabled")));
         structValue.setField("has_password", BindingsUtil.toDataValue(this.hasPassword, this._getType().getField("has_password")));
         structValue.setField("last_password_change", BindingsUtil.toDataValue(this.lastPasswordChange, this._getType().getField("last_password_change")));
         structValue.setField("password_expires_at", BindingsUtil.toDataValue(this.passwordExpiresAt, this._getType().getField("password_expires_at")));
         structValue.setField("inactive_at", BindingsUtil.toDataValue(this.inactiveAt, this._getType().getField("inactive_at")));
         structValue.setField("min_days_between_password_change", BindingsUtil.toDataValue(this.minDaysBetweenPasswordChange, this._getType().getField("min_days_between_password_change")));
         structValue.setField("max_days_between_password_change", BindingsUtil.toDataValue(this.maxDaysBetweenPasswordChange, this._getType().getField("max_days_between_password_change")));
         structValue.setField("warn_days_before_password_expiration", BindingsUtil.toDataValue(this.warnDaysBeforePasswordExpiration, this._getType().getField("warn_days_before_password_expiration")));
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
         return LocalAccountsDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static LocalAccountsTypes.Info _newInstance(StructValue structValue) {
         return new LocalAccountsTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(LocalAccountsDefinitions.info.getName());
      }

      public static final class Builder {
         private String fullname;
         private String email;
         private List<String> roles;
         private boolean enabled;
         private boolean hasPassword;
         private Calendar lastPasswordChange;
         private Calendar passwordExpiresAt;
         private Calendar inactiveAt;
         private Long minDaysBetweenPasswordChange;
         private Long maxDaysBetweenPasswordChange;
         private Long warnDaysBeforePasswordExpiration;

         public Builder(List<String> roles, boolean enabled, boolean hasPassword) {
            this.roles = roles;
            this.enabled = enabled;
            this.hasPassword = hasPassword;
         }

         public LocalAccountsTypes.Info.Builder setFullname(String fullname) {
            this.fullname = fullname;
            return this;
         }

         public LocalAccountsTypes.Info.Builder setEmail(String email) {
            this.email = email;
            return this;
         }

         public LocalAccountsTypes.Info.Builder setLastPasswordChange(Calendar lastPasswordChange) {
            this.lastPasswordChange = lastPasswordChange;
            return this;
         }

         public LocalAccountsTypes.Info.Builder setPasswordExpiresAt(Calendar passwordExpiresAt) {
            this.passwordExpiresAt = passwordExpiresAt;
            return this;
         }

         public LocalAccountsTypes.Info.Builder setInactiveAt(Calendar inactiveAt) {
            this.inactiveAt = inactiveAt;
            return this;
         }

         public LocalAccountsTypes.Info.Builder setMinDaysBetweenPasswordChange(Long minDaysBetweenPasswordChange) {
            this.minDaysBetweenPasswordChange = minDaysBetweenPasswordChange;
            return this;
         }

         public LocalAccountsTypes.Info.Builder setMaxDaysBetweenPasswordChange(Long maxDaysBetweenPasswordChange) {
            this.maxDaysBetweenPasswordChange = maxDaysBetweenPasswordChange;
            return this;
         }

         public LocalAccountsTypes.Info.Builder setWarnDaysBeforePasswordExpiration(Long warnDaysBeforePasswordExpiration) {
            this.warnDaysBeforePasswordExpiration = warnDaysBeforePasswordExpiration;
            return this;
         }

         public LocalAccountsTypes.Info build() {
            LocalAccountsTypes.Info result = new LocalAccountsTypes.Info();
            result.setFullname(this.fullname);
            result.setEmail(this.email);
            result.setRoles(this.roles);
            result.setEnabled(this.enabled);
            result.setHasPassword(this.hasPassword);
            result.setLastPasswordChange(this.lastPasswordChange);
            result.setPasswordExpiresAt(this.passwordExpiresAt);
            result.setInactiveAt(this.inactiveAt);
            result.setMinDaysBetweenPasswordChange(this.minDaysBetweenPasswordChange);
            result.setMaxDaysBetweenPasswordChange(this.maxDaysBetweenPasswordChange);
            result.setWarnDaysBeforePasswordExpiration(this.warnDaysBeforePasswordExpiration);
            return result;
         }
      }
   }
}
