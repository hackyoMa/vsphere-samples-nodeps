package com.vmware.appliance.recovery.backup;

import com.vmware.vapi.bindings.ApiEnumeration;
import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.net.URI;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;

public interface SchedulesTypes {
   public static final class UpdateSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private List<String> parts;
      private char[] backupPassword;
      private URI location;
      private String locationUser;
      private char[] locationPassword;
      private Boolean enable;
      private SchedulesTypes.RecurrenceInfo recurrenceInfo;
      private SchedulesTypes.RetentionInfo retentionInfo;
      protected final StructValue __dynamicStructureFields;

      public UpdateSpec() {
         this(createEmptyStructValue());
      }

      protected UpdateSpec(StructValue __dynamicStructureFields) {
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

      public URI getLocation() {
         return this.location;
      }

      public void setLocation(URI location) {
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

      public Boolean getEnable() {
         return this.enable;
      }

      public void setEnable(Boolean enable) {
         this.enable = enable;
      }

      public SchedulesTypes.RecurrenceInfo getRecurrenceInfo() {
         return this.recurrenceInfo;
      }

      public void setRecurrenceInfo(SchedulesTypes.RecurrenceInfo recurrenceInfo) {
         this.recurrenceInfo = recurrenceInfo;
      }

      public SchedulesTypes.RetentionInfo getRetentionInfo() {
         return this.retentionInfo;
      }

      public void setRetentionInfo(SchedulesTypes.RetentionInfo retentionInfo) {
         this.retentionInfo = retentionInfo;
      }

      public StructType _getType() {
         return SchedulesDefinitions.updateSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("parts", BindingsUtil.toDataValue(this.parts, this._getType().getField("parts")));
         structValue.setField("backup_password", BindingsUtil.toDataValue(this.backupPassword, this._getType().getField("backup_password")));
         structValue.setField("location", BindingsUtil.toDataValue(this.location, this._getType().getField("location")));
         structValue.setField("location_user", BindingsUtil.toDataValue(this.locationUser, this._getType().getField("location_user")));
         structValue.setField("location_password", BindingsUtil.toDataValue(this.locationPassword, this._getType().getField("location_password")));
         structValue.setField("enable", BindingsUtil.toDataValue(this.enable, this._getType().getField("enable")));
         structValue.setField("recurrence_info", BindingsUtil.toDataValue(this.recurrenceInfo, this._getType().getField("recurrence_info")));
         structValue.setField("retention_info", BindingsUtil.toDataValue(this.retentionInfo, this._getType().getField("retention_info")));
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
         return SchedulesDefinitions.updateSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static SchedulesTypes.UpdateSpec _newInstance(StructValue structValue) {
         return new SchedulesTypes.UpdateSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(SchedulesDefinitions.updateSpec.getName());
      }

      public static final class Builder {
         private List<String> parts;
         private char[] backupPassword;
         private URI location;
         private String locationUser;
         private char[] locationPassword;
         private Boolean enable;
         private SchedulesTypes.RecurrenceInfo recurrenceInfo;
         private SchedulesTypes.RetentionInfo retentionInfo;

         public SchedulesTypes.UpdateSpec.Builder setParts(List<String> parts) {
            this.parts = parts;
            return this;
         }

         public SchedulesTypes.UpdateSpec.Builder setBackupPassword(char[] backupPassword) {
            this.backupPassword = backupPassword;
            return this;
         }

         public SchedulesTypes.UpdateSpec.Builder setLocation(URI location) {
            this.location = location;
            return this;
         }

         public SchedulesTypes.UpdateSpec.Builder setLocationUser(String locationUser) {
            this.locationUser = locationUser;
            return this;
         }

         public SchedulesTypes.UpdateSpec.Builder setLocationPassword(char[] locationPassword) {
            this.locationPassword = locationPassword;
            return this;
         }

         public SchedulesTypes.UpdateSpec.Builder setEnable(Boolean enable) {
            this.enable = enable;
            return this;
         }

         public SchedulesTypes.UpdateSpec.Builder setRecurrenceInfo(SchedulesTypes.RecurrenceInfo recurrenceInfo) {
            this.recurrenceInfo = recurrenceInfo;
            return this;
         }

         public SchedulesTypes.UpdateSpec.Builder setRetentionInfo(SchedulesTypes.RetentionInfo retentionInfo) {
            this.retentionInfo = retentionInfo;
            return this;
         }

         public SchedulesTypes.UpdateSpec build() {
            SchedulesTypes.UpdateSpec result = new SchedulesTypes.UpdateSpec();
            result.setParts(this.parts);
            result.setBackupPassword(this.backupPassword);
            result.setLocation(this.location);
            result.setLocationUser(this.locationUser);
            result.setLocationPassword(this.locationPassword);
            result.setEnable(this.enable);
            result.setRecurrenceInfo(this.recurrenceInfo);
            result.setRetentionInfo(this.retentionInfo);
            return result;
         }
      }
   }

   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private List<String> parts;
      private URI location;
      private String locationUser;
      private boolean enable;
      private SchedulesTypes.RecurrenceInfo recurrenceInfo;
      private SchedulesTypes.RetentionInfo retentionInfo;
      protected final StructValue __dynamicStructureFields;

      public Info() {
         this(createEmptyStructValue());
      }

      protected Info(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public List<String> getParts() {
         return this.parts;
      }

      public void setParts(List<String> parts) {
         this.parts = parts;
      }

      public URI getLocation() {
         return this.location;
      }

      public void setLocation(URI location) {
         this.location = location;
      }

      public String getLocationUser() {
         return this.locationUser;
      }

      public void setLocationUser(String locationUser) {
         this.locationUser = locationUser;
      }

      public boolean getEnable() {
         return this.enable;
      }

      public void setEnable(boolean enable) {
         this.enable = enable;
      }

      public SchedulesTypes.RecurrenceInfo getRecurrenceInfo() {
         return this.recurrenceInfo;
      }

      public void setRecurrenceInfo(SchedulesTypes.RecurrenceInfo recurrenceInfo) {
         this.recurrenceInfo = recurrenceInfo;
      }

      public SchedulesTypes.RetentionInfo getRetentionInfo() {
         return this.retentionInfo;
      }

      public void setRetentionInfo(SchedulesTypes.RetentionInfo retentionInfo) {
         this.retentionInfo = retentionInfo;
      }

      public StructType _getType() {
         return SchedulesDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("parts", BindingsUtil.toDataValue(this.parts, this._getType().getField("parts")));
         structValue.setField("location", BindingsUtil.toDataValue(this.location, this._getType().getField("location")));
         structValue.setField("location_user", BindingsUtil.toDataValue(this.locationUser, this._getType().getField("location_user")));
         structValue.setField("enable", BindingsUtil.toDataValue(this.enable, this._getType().getField("enable")));
         structValue.setField("recurrence_info", BindingsUtil.toDataValue(this.recurrenceInfo, this._getType().getField("recurrence_info")));
         structValue.setField("retention_info", BindingsUtil.toDataValue(this.retentionInfo, this._getType().getField("retention_info")));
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
         return SchedulesDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static SchedulesTypes.Info _newInstance(StructValue structValue) {
         return new SchedulesTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(SchedulesDefinitions.info.getName());
      }

      public static final class Builder {
         private List<String> parts;
         private URI location;
         private String locationUser;
         private boolean enable;
         private SchedulesTypes.RecurrenceInfo recurrenceInfo;
         private SchedulesTypes.RetentionInfo retentionInfo;

         public Builder(List<String> parts, URI location, boolean enable) {
            this.parts = parts;
            this.location = location;
            this.enable = enable;
         }

         public SchedulesTypes.Info.Builder setLocationUser(String locationUser) {
            this.locationUser = locationUser;
            return this;
         }

         public SchedulesTypes.Info.Builder setRecurrenceInfo(SchedulesTypes.RecurrenceInfo recurrenceInfo) {
            this.recurrenceInfo = recurrenceInfo;
            return this;
         }

         public SchedulesTypes.Info.Builder setRetentionInfo(SchedulesTypes.RetentionInfo retentionInfo) {
            this.retentionInfo = retentionInfo;
            return this;
         }

         public SchedulesTypes.Info build() {
            SchedulesTypes.Info result = new SchedulesTypes.Info();
            result.setParts(this.parts);
            result.setLocation(this.location);
            result.setLocationUser(this.locationUser);
            result.setEnable(this.enable);
            result.setRecurrenceInfo(this.recurrenceInfo);
            result.setRetentionInfo(this.retentionInfo);
            return result;
         }
      }
   }

   public static final class CreateSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private List<String> parts;
      private char[] backupPassword;
      private URI location;
      private String locationUser;
      private char[] locationPassword;
      private Boolean enable;
      private SchedulesTypes.RecurrenceInfo recurrenceInfo;
      private SchedulesTypes.RetentionInfo retentionInfo;
      protected final StructValue __dynamicStructureFields;

      public CreateSpec() {
         this(createEmptyStructValue());
      }

      protected CreateSpec(StructValue __dynamicStructureFields) {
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

      public URI getLocation() {
         return this.location;
      }

      public void setLocation(URI location) {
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

      public Boolean getEnable() {
         return this.enable;
      }

      public void setEnable(Boolean enable) {
         this.enable = enable;
      }

      public SchedulesTypes.RecurrenceInfo getRecurrenceInfo() {
         return this.recurrenceInfo;
      }

      public void setRecurrenceInfo(SchedulesTypes.RecurrenceInfo recurrenceInfo) {
         this.recurrenceInfo = recurrenceInfo;
      }

      public SchedulesTypes.RetentionInfo getRetentionInfo() {
         return this.retentionInfo;
      }

      public void setRetentionInfo(SchedulesTypes.RetentionInfo retentionInfo) {
         this.retentionInfo = retentionInfo;
      }

      public StructType _getType() {
         return SchedulesDefinitions.createSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("parts", BindingsUtil.toDataValue(this.parts, this._getType().getField("parts")));
         structValue.setField("backup_password", BindingsUtil.toDataValue(this.backupPassword, this._getType().getField("backup_password")));
         structValue.setField("location", BindingsUtil.toDataValue(this.location, this._getType().getField("location")));
         structValue.setField("location_user", BindingsUtil.toDataValue(this.locationUser, this._getType().getField("location_user")));
         structValue.setField("location_password", BindingsUtil.toDataValue(this.locationPassword, this._getType().getField("location_password")));
         structValue.setField("enable", BindingsUtil.toDataValue(this.enable, this._getType().getField("enable")));
         structValue.setField("recurrence_info", BindingsUtil.toDataValue(this.recurrenceInfo, this._getType().getField("recurrence_info")));
         structValue.setField("retention_info", BindingsUtil.toDataValue(this.retentionInfo, this._getType().getField("retention_info")));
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
         return SchedulesDefinitions.createSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static SchedulesTypes.CreateSpec _newInstance(StructValue structValue) {
         return new SchedulesTypes.CreateSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(SchedulesDefinitions.createSpec.getName());
      }

      public static final class Builder {
         private List<String> parts;
         private char[] backupPassword;
         private URI location;
         private String locationUser;
         private char[] locationPassword;
         private Boolean enable;
         private SchedulesTypes.RecurrenceInfo recurrenceInfo;
         private SchedulesTypes.RetentionInfo retentionInfo;

         public Builder(URI location) {
            this.location = location;
         }

         public SchedulesTypes.CreateSpec.Builder setParts(List<String> parts) {
            this.parts = parts;
            return this;
         }

         public SchedulesTypes.CreateSpec.Builder setBackupPassword(char[] backupPassword) {
            this.backupPassword = backupPassword;
            return this;
         }

         public SchedulesTypes.CreateSpec.Builder setLocationUser(String locationUser) {
            this.locationUser = locationUser;
            return this;
         }

         public SchedulesTypes.CreateSpec.Builder setLocationPassword(char[] locationPassword) {
            this.locationPassword = locationPassword;
            return this;
         }

         public SchedulesTypes.CreateSpec.Builder setEnable(Boolean enable) {
            this.enable = enable;
            return this;
         }

         public SchedulesTypes.CreateSpec.Builder setRecurrenceInfo(SchedulesTypes.RecurrenceInfo recurrenceInfo) {
            this.recurrenceInfo = recurrenceInfo;
            return this;
         }

         public SchedulesTypes.CreateSpec.Builder setRetentionInfo(SchedulesTypes.RetentionInfo retentionInfo) {
            this.retentionInfo = retentionInfo;
            return this;
         }

         public SchedulesTypes.CreateSpec build() {
            SchedulesTypes.CreateSpec result = new SchedulesTypes.CreateSpec();
            result.setParts(this.parts);
            result.setBackupPassword(this.backupPassword);
            result.setLocation(this.location);
            result.setLocationUser(this.locationUser);
            result.setLocationPassword(this.locationPassword);
            result.setEnable(this.enable);
            result.setRecurrenceInfo(this.recurrenceInfo);
            result.setRetentionInfo(this.retentionInfo);
            return result;
         }
      }
   }

   public static final class RecurrenceInfo implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private long minute;
      private long hour;
      private List<SchedulesTypes.DayOfWeek> days;
      protected final StructValue __dynamicStructureFields;

      public RecurrenceInfo() {
         this(createEmptyStructValue());
      }

      protected RecurrenceInfo(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public long getMinute() {
         return this.minute;
      }

      public void setMinute(long minute) {
         this.minute = minute;
      }

      public long getHour() {
         return this.hour;
      }

      public void setHour(long hour) {
         this.hour = hour;
      }

      public List<SchedulesTypes.DayOfWeek> getDays() {
         return this.days;
      }

      public void setDays(List<SchedulesTypes.DayOfWeek> days) {
         this.days = days;
      }

      public StructType _getType() {
         return SchedulesDefinitions.recurrenceInfo;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("minute", BindingsUtil.toDataValue(this.minute, this._getType().getField("minute")));
         structValue.setField("hour", BindingsUtil.toDataValue(this.hour, this._getType().getField("hour")));
         structValue.setField("days", BindingsUtil.toDataValue(this.days, this._getType().getField("days")));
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
         return SchedulesDefinitions.recurrenceInfo;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static SchedulesTypes.RecurrenceInfo _newInstance(StructValue structValue) {
         return new SchedulesTypes.RecurrenceInfo(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(SchedulesDefinitions.recurrenceInfo.getName());
      }

      public static final class Builder {
         private long minute;
         private long hour;
         private List<SchedulesTypes.DayOfWeek> days;

         public Builder(long minute, long hour) {
            this.minute = minute;
            this.hour = hour;
         }

         public SchedulesTypes.RecurrenceInfo.Builder setDays(List<SchedulesTypes.DayOfWeek> days) {
            this.days = days;
            return this;
         }

         public SchedulesTypes.RecurrenceInfo build() {
            SchedulesTypes.RecurrenceInfo result = new SchedulesTypes.RecurrenceInfo();
            result.setMinute(this.minute);
            result.setHour(this.hour);
            result.setDays(this.days);
            return result;
         }
      }
   }

   public static final class RetentionInfo implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private long maxCount;
      protected final StructValue __dynamicStructureFields;

      public RetentionInfo() {
         this(createEmptyStructValue());
      }

      protected RetentionInfo(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public long getMaxCount() {
         return this.maxCount;
      }

      public void setMaxCount(long maxCount) {
         this.maxCount = maxCount;
      }

      public StructType _getType() {
         return SchedulesDefinitions.retentionInfo;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("max_count", BindingsUtil.toDataValue(this.maxCount, this._getType().getField("max_count")));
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
         return SchedulesDefinitions.retentionInfo;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static SchedulesTypes.RetentionInfo _newInstance(StructValue structValue) {
         return new SchedulesTypes.RetentionInfo(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(SchedulesDefinitions.retentionInfo.getName());
      }

      public static final class Builder {
         private long maxCount;

         public Builder(long maxCount) {
            this.maxCount = maxCount;
         }

         public SchedulesTypes.RetentionInfo build() {
            SchedulesTypes.RetentionInfo result = new SchedulesTypes.RetentionInfo();
            result.setMaxCount(this.maxCount);
            return result;
         }
      }
   }

   public static final class DayOfWeek extends ApiEnumeration<SchedulesTypes.DayOfWeek> {
      public static final SchedulesTypes.DayOfWeek MONDAY = new SchedulesTypes.DayOfWeek("MONDAY");
      public static final SchedulesTypes.DayOfWeek TUESDAY = new SchedulesTypes.DayOfWeek("TUESDAY");
      public static final SchedulesTypes.DayOfWeek WEDNESDAY = new SchedulesTypes.DayOfWeek("WEDNESDAY");
      public static final SchedulesTypes.DayOfWeek THURSDAY = new SchedulesTypes.DayOfWeek("THURSDAY");
      public static final SchedulesTypes.DayOfWeek FRIDAY = new SchedulesTypes.DayOfWeek("FRIDAY");
      public static final SchedulesTypes.DayOfWeek SATURDAY = new SchedulesTypes.DayOfWeek("SATURDAY");
      public static final SchedulesTypes.DayOfWeek SUNDAY = new SchedulesTypes.DayOfWeek("SUNDAY");
      private static final long serialVersionUID = 1L;
      private static final SchedulesTypes.DayOfWeek[] $VALUES;
      private static final Map<String, SchedulesTypes.DayOfWeek> $NAME_TO_VALUE_MAP;

      private DayOfWeek() {
         super(SchedulesTypes.DayOfWeek.Values._UNKNOWN.name());
      }

      private DayOfWeek(String name) {
         super(name);
      }

      public static SchedulesTypes.DayOfWeek[] values() {
         return (SchedulesTypes.DayOfWeek[])$VALUES.clone();
      }

      public static SchedulesTypes.DayOfWeek valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            SchedulesTypes.DayOfWeek predefined = (SchedulesTypes.DayOfWeek)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new SchedulesTypes.DayOfWeek(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == SchedulesTypes.DayOfWeek.Values._UNKNOWN;
      }

      public SchedulesTypes.DayOfWeek.Values getEnumValue() {
         try {
            return SchedulesTypes.DayOfWeek.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return SchedulesTypes.DayOfWeek.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new SchedulesTypes.DayOfWeek[]{MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         MONDAY,
         TUESDAY,
         WEDNESDAY,
         THURSDAY,
         FRIDAY,
         SATURDAY,
         SUNDAY,
         _UNKNOWN;
      }
   }
}
