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
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;

public interface BackupTypes {
   public static final class BackupRequest implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private List<String> parts;
      private char[] backupPassword;
      private BackupTypes.LocationType locationType;
      private String location;
      private String locationUser;
      private char[] locationPassword;
      private String comment;
      protected final StructValue __dynamicStructureFields;

      public BackupRequest() {
         this(createEmptyStructValue());
      }

      protected BackupRequest(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public List<String> getParts() {
         return this.parts;
      }

      public void setParts(List<String> parts) {
         this.parts = parts;
      }

      public char[] getBackupPassword() {
         return this.backupPassword;
      }

      public void setBackupPassword(char[] backupPassword) {
         this.backupPassword = backupPassword;
      }

      public BackupTypes.LocationType getLocationType() {
         return this.locationType;
      }

      public void setLocationType(BackupTypes.LocationType locationType) {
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

      public String getComment() {
         return this.comment;
      }

      public void setComment(String comment) {
         this.comment = comment;
      }

      public StructType _getType() {
         return BackupDefinitions.backupRequest;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("parts", BindingsUtil.toDataValue(this.parts, this._getType().getField("parts")));
         structValue.setField("backup_password", BindingsUtil.toDataValue(this.backupPassword, this._getType().getField("backup_password")));
         structValue.setField("location_type", BindingsUtil.toDataValue(this.locationType, this._getType().getField("location_type")));
         structValue.setField("location", BindingsUtil.toDataValue(this.location, this._getType().getField("location")));
         structValue.setField("location_user", BindingsUtil.toDataValue(this.locationUser, this._getType().getField("location_user")));
         structValue.setField("location_password", BindingsUtil.toDataValue(this.locationPassword, this._getType().getField("location_password")));
         structValue.setField("comment", BindingsUtil.toDataValue(this.comment, this._getType().getField("comment")));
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
         return BackupDefinitions.backupRequest;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static BackupTypes.BackupRequest _newInstance(StructValue structValue) {
         return new BackupTypes.BackupRequest(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(BackupDefinitions.backupRequest.getName());
      }

      public static final class Builder {
         private List<String> parts;
         private char[] backupPassword;
         private BackupTypes.LocationType locationType;
         private String location;
         private String locationUser;
         private char[] locationPassword;
         private String comment;

         public Builder(List<String> parts, BackupTypes.LocationType locationType, String location) {
            this.parts = parts;
            this.locationType = locationType;
            this.location = location;
         }

         public BackupTypes.BackupRequest.Builder setBackupPassword(char[] backupPassword) {
            this.backupPassword = backupPassword;
            return this;
         }

         public BackupTypes.BackupRequest.Builder setLocationUser(String locationUser) {
            this.locationUser = locationUser;
            return this;
         }

         public BackupTypes.BackupRequest.Builder setLocationPassword(char[] locationPassword) {
            this.locationPassword = locationPassword;
            return this;
         }

         public BackupTypes.BackupRequest.Builder setComment(String comment) {
            this.comment = comment;
            return this;
         }

         public BackupTypes.BackupRequest build() {
            BackupTypes.BackupRequest result = new BackupTypes.BackupRequest();
            result.setParts(this.parts);
            result.setBackupPassword(this.backupPassword);
            result.setLocationType(this.locationType);
            result.setLocation(this.location);
            result.setLocationUser(this.locationUser);
            result.setLocationPassword(this.locationPassword);
            result.setComment(this.comment);
            return result;
         }
      }
   }

   public static final class ReturnResult implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private BackupTypes.ReturnStatus status;
      private List<BackupTypes.LocalizableMessage> messages;
      protected final StructValue __dynamicStructureFields;

      public ReturnResult() {
         this(createEmptyStructValue());
      }

      protected ReturnResult(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public BackupTypes.ReturnStatus getStatus() {
         return this.status;
      }

      public void setStatus(BackupTypes.ReturnStatus status) {
         this.status = status;
      }

      public List<BackupTypes.LocalizableMessage> getMessages() {
         return this.messages;
      }

      public void setMessages(List<BackupTypes.LocalizableMessage> messages) {
         this.messages = messages;
      }

      public StructType _getType() {
         return BackupDefinitions.returnResult;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("status", BindingsUtil.toDataValue(this.status, this._getType().getField("status")));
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
         return BackupDefinitions.returnResult;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static BackupTypes.ReturnResult _newInstance(StructValue structValue) {
         return new BackupTypes.ReturnResult(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(BackupDefinitions.returnResult.getName());
      }

      public static final class Builder {
         private BackupTypes.ReturnStatus status;
         private List<BackupTypes.LocalizableMessage> messages;

         public Builder(BackupTypes.ReturnStatus status, List<BackupTypes.LocalizableMessage> messages) {
            this.status = status;
            this.messages = messages;
         }

         public BackupTypes.ReturnResult build() {
            BackupTypes.ReturnResult result = new BackupTypes.ReturnResult();
            result.setStatus(this.status);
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
         return BackupDefinitions.localizableMessage;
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
         return BackupDefinitions.localizableMessage;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static BackupTypes.LocalizableMessage _newInstance(StructValue structValue) {
         return new BackupTypes.LocalizableMessage(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(BackupDefinitions.localizableMessage.getName());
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

         public BackupTypes.LocalizableMessage build() {
            BackupTypes.LocalizableMessage result = new BackupTypes.LocalizableMessage();
            result.setId(this.id);
            result.setDefaultMessage(this.defaultMessage);
            result.setArgs(this.args);
            return result;
         }
      }
   }

   public static final class LocationType extends ApiEnumeration<BackupTypes.LocationType> {
      public static final BackupTypes.LocationType FTP = new BackupTypes.LocationType("FTP");
      public static final BackupTypes.LocationType HTTP = new BackupTypes.LocationType("HTTP");
      public static final BackupTypes.LocationType FTPS = new BackupTypes.LocationType("FTPS");
      public static final BackupTypes.LocationType HTTPS = new BackupTypes.LocationType("HTTPS");
      public static final BackupTypes.LocationType SCP = new BackupTypes.LocationType("SCP");
      private static final long serialVersionUID = 1L;
      private static final BackupTypes.LocationType[] $VALUES;
      private static final Map<String, BackupTypes.LocationType> $NAME_TO_VALUE_MAP;

      private LocationType() {
         super(BackupTypes.LocationType.Values._UNKNOWN.name());
      }

      private LocationType(String name) {
         super(name);
      }

      public static BackupTypes.LocationType[] values() {
         return (BackupTypes.LocationType[])$VALUES.clone();
      }

      public static BackupTypes.LocationType valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            BackupTypes.LocationType predefined = (BackupTypes.LocationType)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new BackupTypes.LocationType(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == BackupTypes.LocationType.Values._UNKNOWN;
      }

      public BackupTypes.LocationType.Values getEnumValue() {
         try {
            return BackupTypes.LocationType.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return BackupTypes.LocationType.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new BackupTypes.LocationType[]{FTP, HTTP, FTPS, HTTPS, SCP};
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

   public static final class ReturnStatus extends ApiEnumeration<BackupTypes.ReturnStatus> {
      public static final BackupTypes.ReturnStatus FAIL = new BackupTypes.ReturnStatus("FAIL");
      public static final BackupTypes.ReturnStatus WARNING = new BackupTypes.ReturnStatus("WARNING");
      public static final BackupTypes.ReturnStatus OK = new BackupTypes.ReturnStatus("OK");
      private static final long serialVersionUID = 1L;
      private static final BackupTypes.ReturnStatus[] $VALUES;
      private static final Map<String, BackupTypes.ReturnStatus> $NAME_TO_VALUE_MAP;

      private ReturnStatus() {
         super(BackupTypes.ReturnStatus.Values._UNKNOWN.name());
      }

      private ReturnStatus(String name) {
         super(name);
      }

      public static BackupTypes.ReturnStatus[] values() {
         return (BackupTypes.ReturnStatus[])$VALUES.clone();
      }

      public static BackupTypes.ReturnStatus valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            BackupTypes.ReturnStatus predefined = (BackupTypes.ReturnStatus)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new BackupTypes.ReturnStatus(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == BackupTypes.ReturnStatus.Values._UNKNOWN;
      }

      public BackupTypes.ReturnStatus.Values getEnumValue() {
         try {
            return BackupTypes.ReturnStatus.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return BackupTypes.ReturnStatus.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new BackupTypes.ReturnStatus[]{FAIL, WARNING, OK};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         FAIL,
         WARNING,
         OK,
         _UNKNOWN;
      }
   }
}
