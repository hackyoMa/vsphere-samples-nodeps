package com.vmware.appliance.recovery;

import com.vmware.vapi.bindings.ApiEnumeration;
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
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;

public interface RestoreTypes {
   public static final class Metadata implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private Calendar timestamp;
      private List<String> parts;
      private String version;
      private String boxname;
      private Boolean ssoLoginRequired;
      private String comment;
      private boolean applicable;
      private List<RestoreTypes.LocalizableMessage> messages;
      protected final StructValue __dynamicStructureFields;

      public Metadata() {
         this(createEmptyStructValue());
      }

      protected Metadata(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public Calendar getTimestamp() {
         return this.timestamp;
      }

      public void setTimestamp(Calendar timestamp) {
         this.timestamp = timestamp;
      }

      public List<String> getParts() {
         return this.parts;
      }

      public void setParts(List<String> parts) {
         this.parts = parts;
      }

      public String getVersion() {
         return this.version;
      }

      public void setVersion(String version) {
         this.version = version;
      }

      public String getBoxname() {
         return this.boxname;
      }

      public void setBoxname(String boxname) {
         this.boxname = boxname;
      }

      public Boolean getSsoLoginRequired() {
         return this.ssoLoginRequired;
      }

      public void setSsoLoginRequired(Boolean ssoLoginRequired) {
         this.ssoLoginRequired = ssoLoginRequired;
      }

      public String getComment() {
         return this.comment;
      }

      public void setComment(String comment) {
         this.comment = comment;
      }

      public boolean getApplicable() {
         return this.applicable;
      }

      public void setApplicable(boolean applicable) {
         this.applicable = applicable;
      }

      public List<RestoreTypes.LocalizableMessage> getMessages() {
         return this.messages;
      }

      public void setMessages(List<RestoreTypes.LocalizableMessage> messages) {
         this.messages = messages;
      }

      public StructType _getType() {
         return RestoreDefinitions.metadata;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("timestamp", BindingsUtil.toDataValue(this.timestamp, this._getType().getField("timestamp")));
         structValue.setField("parts", BindingsUtil.toDataValue(this.parts, this._getType().getField("parts")));
         structValue.setField("version", BindingsUtil.toDataValue(this.version, this._getType().getField("version")));
         structValue.setField("boxname", BindingsUtil.toDataValue(this.boxname, this._getType().getField("boxname")));
         structValue.setField("sso_login_required", BindingsUtil.toDataValue(this.ssoLoginRequired, this._getType().getField("sso_login_required")));
         structValue.setField("comment", BindingsUtil.toDataValue(this.comment, this._getType().getField("comment")));
         structValue.setField("applicable", BindingsUtil.toDataValue(this.applicable, this._getType().getField("applicable")));
         structValue.setField("messages", BindingsUtil.toDataValue(this.messages, this._getType().getField("messages")));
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
         return RestoreDefinitions.metadata;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static RestoreTypes.Metadata _newInstance(StructValue structValue) {
         return new RestoreTypes.Metadata(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(RestoreDefinitions.metadata.getName());
      }

      public static final class Builder {
         private Calendar timestamp;
         private List<String> parts;
         private String version;
         private String boxname;
         private Boolean ssoLoginRequired;
         private String comment;
         private boolean applicable;
         private List<RestoreTypes.LocalizableMessage> messages;

         public Builder(Calendar timestamp, List<String> parts, String version, String boxname, String comment, boolean applicable, List<RestoreTypes.LocalizableMessage> messages) {
            this.timestamp = timestamp;
            this.parts = parts;
            this.version = version;
            this.boxname = boxname;
            this.comment = comment;
            this.applicable = applicable;
            this.messages = messages;
         }

         public RestoreTypes.Metadata.Builder setSsoLoginRequired(Boolean ssoLoginRequired) {
            this.ssoLoginRequired = ssoLoginRequired;
            return this;
         }

         public RestoreTypes.Metadata build() {
            RestoreTypes.Metadata result = new RestoreTypes.Metadata();
            result.setTimestamp(this.timestamp);
            result.setParts(this.parts);
            result.setVersion(this.version);
            result.setBoxname(this.boxname);
            result.setSsoLoginRequired(this.ssoLoginRequired);
            result.setComment(this.comment);
            result.setApplicable(this.applicable);
            result.setMessages(this.messages);
            return result;
         }
      }
   }

   public static final class LocalizableMessage implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String id;
      private String defaultMessage;
      private List<String> args;
      protected final StructValue __dynamicStructureFields;

      public LocalizableMessage() {
         this(createEmptyStructValue());
      }

      protected LocalizableMessage(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getId() {
         return this.id;
      }

      public void setId(String id) {
         this.id = id;
      }

      public String getDefaultMessage() {
         return this.defaultMessage;
      }

      public void setDefaultMessage(String defaultMessage) {
         this.defaultMessage = defaultMessage;
      }

      public List<String> getArgs() {
         return this.args;
      }

      public void setArgs(List<String> args) {
         this.args = args;
      }

      public StructType _getType() {
         return RestoreDefinitions.localizableMessage;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("id", BindingsUtil.toDataValue(this.id, this._getType().getField("id")));
         structValue.setField("default_message", BindingsUtil.toDataValue(this.defaultMessage, this._getType().getField("default_message")));
         structValue.setField("args", BindingsUtil.toDataValue(this.args, this._getType().getField("args")));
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
         return RestoreDefinitions.localizableMessage;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static RestoreTypes.LocalizableMessage _newInstance(StructValue structValue) {
         return new RestoreTypes.LocalizableMessage(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(RestoreDefinitions.localizableMessage.getName());
      }

      public static final class Builder {
         private String id;
         private String defaultMessage;
         private List<String> args;

         public Builder(String id, String defaultMessage, List<String> args) {
            this.id = id;
            this.defaultMessage = defaultMessage;
            this.args = args;
         }

         public RestoreTypes.LocalizableMessage build() {
            RestoreTypes.LocalizableMessage result = new RestoreTypes.LocalizableMessage();
            result.setId(this.id);
            result.setDefaultMessage(this.defaultMessage);
            result.setArgs(this.args);
            return result;
         }
      }
   }

   public static final class RestoreRequest implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private char[] backupPassword;
      private RestoreTypes.LocationType locationType;
      private String location;
      private String locationUser;
      private char[] locationPassword;
      private String ssoAdminUserName;
      private char[] ssoAdminUserPassword;
      protected final StructValue __dynamicStructureFields;

      public RestoreRequest() {
         this(createEmptyStructValue());
      }

      protected RestoreRequest(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public char[] getBackupPassword() {
         return this.backupPassword;
      }

      public void setBackupPassword(char[] backupPassword) {
         this.backupPassword = backupPassword;
      }

      public RestoreTypes.LocationType getLocationType() {
         return this.locationType;
      }

      public void setLocationType(RestoreTypes.LocationType locationType) {
         this.locationType = locationType;
      }

      public String getLocation() {
         return this.location;
      }

      public void setLocation(String location) {
         this.location = location;
      }

      public String getLocationUser() {
         return this.locationUser;
      }

      public void setLocationUser(String locationUser) {
         this.locationUser = locationUser;
      }

      public char[] getLocationPassword() {
         return this.locationPassword;
      }

      public void setLocationPassword(char[] locationPassword) {
         this.locationPassword = locationPassword;
      }

      public String getSsoAdminUserName() {
         return this.ssoAdminUserName;
      }

      public void setSsoAdminUserName(String ssoAdminUserName) {
         this.ssoAdminUserName = ssoAdminUserName;
      }

      public char[] getSsoAdminUserPassword() {
         return this.ssoAdminUserPassword;
      }

      public void setSsoAdminUserPassword(char[] ssoAdminUserPassword) {
         this.ssoAdminUserPassword = ssoAdminUserPassword;
      }

      public StructType _getType() {
         return RestoreDefinitions.restoreRequest;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("backup_password", BindingsUtil.toDataValue(this.backupPassword, this._getType().getField("backup_password")));
         structValue.setField("location_type", BindingsUtil.toDataValue(this.locationType, this._getType().getField("location_type")));
         structValue.setField("location", BindingsUtil.toDataValue(this.location, this._getType().getField("location")));
         structValue.setField("location_user", BindingsUtil.toDataValue(this.locationUser, this._getType().getField("location_user")));
         structValue.setField("location_password", BindingsUtil.toDataValue(this.locationPassword, this._getType().getField("location_password")));
         structValue.setField("sso_admin_user_name", BindingsUtil.toDataValue(this.ssoAdminUserName, this._getType().getField("sso_admin_user_name")));
         structValue.setField("sso_admin_user_password", BindingsUtil.toDataValue(this.ssoAdminUserPassword, this._getType().getField("sso_admin_user_password")));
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
         return RestoreDefinitions.restoreRequest;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static RestoreTypes.RestoreRequest _newInstance(StructValue structValue) {
         return new RestoreTypes.RestoreRequest(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(RestoreDefinitions.restoreRequest.getName());
      }

      public static final class Builder {
         private char[] backupPassword;
         private RestoreTypes.LocationType locationType;
         private String location;
         private String locationUser;
         private char[] locationPassword;
         private String ssoAdminUserName;
         private char[] ssoAdminUserPassword;

         public Builder(RestoreTypes.LocationType locationType, String location) {
            this.locationType = locationType;
            this.location = location;
         }

         public RestoreTypes.RestoreRequest.Builder setBackupPassword(char[] backupPassword) {
            this.backupPassword = backupPassword;
            return this;
         }

         public RestoreTypes.RestoreRequest.Builder setLocationUser(String locationUser) {
            this.locationUser = locationUser;
            return this;
         }

         public RestoreTypes.RestoreRequest.Builder setLocationPassword(char[] locationPassword) {
            this.locationPassword = locationPassword;
            return this;
         }

         public RestoreTypes.RestoreRequest.Builder setSsoAdminUserName(String ssoAdminUserName) {
            this.ssoAdminUserName = ssoAdminUserName;
            return this;
         }

         public RestoreTypes.RestoreRequest.Builder setSsoAdminUserPassword(char[] ssoAdminUserPassword) {
            this.ssoAdminUserPassword = ssoAdminUserPassword;
            return this;
         }

         public RestoreTypes.RestoreRequest build() {
            RestoreTypes.RestoreRequest result = new RestoreTypes.RestoreRequest();
            result.setBackupPassword(this.backupPassword);
            result.setLocationType(this.locationType);
            result.setLocation(this.location);
            result.setLocationUser(this.locationUser);
            result.setLocationPassword(this.locationPassword);
            result.setSsoAdminUserName(this.ssoAdminUserName);
            result.setSsoAdminUserPassword(this.ssoAdminUserPassword);
            return result;
         }
      }
   }

   public static final class LocationType extends ApiEnumeration<RestoreTypes.LocationType> {
      public static final RestoreTypes.LocationType FTP = new RestoreTypes.LocationType("FTP");
      public static final RestoreTypes.LocationType HTTP = new RestoreTypes.LocationType("HTTP");
      public static final RestoreTypes.LocationType FTPS = new RestoreTypes.LocationType("FTPS");
      public static final RestoreTypes.LocationType HTTPS = new RestoreTypes.LocationType("HTTPS");
      public static final RestoreTypes.LocationType SCP = new RestoreTypes.LocationType("SCP");
      private static final long serialVersionUID = 1L;
      private static final RestoreTypes.LocationType[] $VALUES;
      private static final Map<String, RestoreTypes.LocationType> $NAME_TO_VALUE_MAP;

      private LocationType() {
         super(RestoreTypes.LocationType.Values._UNKNOWN.name());
      }

      private LocationType(String name) {
         super(name);
      }

      public static RestoreTypes.LocationType[] values() {
         return (RestoreTypes.LocationType[])$VALUES.clone();
      }

      public static RestoreTypes.LocationType valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            RestoreTypes.LocationType predefined = (RestoreTypes.LocationType)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new RestoreTypes.LocationType(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == RestoreTypes.LocationType.Values._UNKNOWN;
      }

      public RestoreTypes.LocationType.Values getEnumValue() {
         try {
            return RestoreTypes.LocationType.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return RestoreTypes.LocationType.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new RestoreTypes.LocationType[]{FTP, HTTP, FTPS, HTTPS, SCP};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         FTP,
         HTTP,
         FTPS,
         HTTPS,
         SCP,
         _UNKNOWN;
      }
   }
}
