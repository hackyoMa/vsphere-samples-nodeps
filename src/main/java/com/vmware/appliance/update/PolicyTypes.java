package com.vmware.appliance.update;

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

public interface PolicyTypes {
   public static final class Config implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String customURL;
      private String username;
      private char[] password;
      private List<PolicyTypes.Time> checkSchedule;
      private boolean autoStage;
      protected final StructValue __dynamicStructureFields;

      public Config() {
         this(createEmptyStructValue());
      }

      protected Config(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getCustomURL() {
         return this.customURL;
      }

      public void setCustomURL(String customURL) {
         this.customURL = customURL;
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

      public List<PolicyTypes.Time> getCheckSchedule() {
         return this.checkSchedule;
      }

      public void setCheckSchedule(List<PolicyTypes.Time> checkSchedule) {
         this.checkSchedule = checkSchedule;
      }

      public boolean getAutoStage() {
         return this.autoStage;
      }

      public void setAutoStage(boolean autoStage) {
         this.autoStage = autoStage;
      }

      public StructType _getType() {
         return PolicyDefinitions.config;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("custom_URL", BindingsUtil.toDataValue(this.customURL, this._getType().getField("custom_URL")));
         structValue.setField("username", BindingsUtil.toDataValue(this.username, this._getType().getField("username")));
         structValue.setField("password", BindingsUtil.toDataValue(this.password, this._getType().getField("password")));
         structValue.setField("check_schedule", BindingsUtil.toDataValue(this.checkSchedule, this._getType().getField("check_schedule")));
         structValue.setField("auto_stage", BindingsUtil.toDataValue(this.autoStage, this._getType().getField("auto_stage")));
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
         return PolicyDefinitions.config;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static PolicyTypes.Config _newInstance(StructValue structValue) {
         return new PolicyTypes.Config(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(PolicyDefinitions.config.getName());
      }

      public static final class Builder {
         private String customURL;
         private String username;
         private char[] password;
         private List<PolicyTypes.Time> checkSchedule;
         private boolean autoStage;

         public Builder(List<PolicyTypes.Time> checkSchedule, boolean autoStage) {
            this.checkSchedule = checkSchedule;
            this.autoStage = autoStage;
         }

         public PolicyTypes.Config.Builder setCustomURL(String customURL) {
            this.customURL = customURL;
            return this;
         }

         public PolicyTypes.Config.Builder setUsername(String username) {
            this.username = username;
            return this;
         }

         public PolicyTypes.Config.Builder setPassword(char[] password) {
            this.password = password;
            return this;
         }

         public PolicyTypes.Config build() {
            PolicyTypes.Config result = new PolicyTypes.Config();
            result.setCustomURL(this.customURL);
            result.setUsername(this.username);
            result.setPassword(this.password);
            result.setCheckSchedule(this.checkSchedule);
            result.setAutoStage(this.autoStage);
            return result;
         }
      }
   }

   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String customURL;
      private String defaultURL;
      private String username;
      private List<PolicyTypes.Time> checkSchedule;
      private boolean autoStage;
      private boolean autoUpdate;
      private boolean manualControl;
      protected final StructValue __dynamicStructureFields;

      public Info() {
         this(createEmptyStructValue());
      }

      protected Info(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getCustomURL() {
         return this.customURL;
      }

      public void setCustomURL(String customURL) {
         this.customURL = customURL;
      }

      public String getDefaultURL() {
         return this.defaultURL;
      }

      public void setDefaultURL(String defaultURL) {
         this.defaultURL = defaultURL;
      }

      public String getUsername() {
         return this.username;
      }

      public void setUsername(String username) {
         this.username = username;
      }

      public List<PolicyTypes.Time> getCheckSchedule() {
         return this.checkSchedule;
      }

      public void setCheckSchedule(List<PolicyTypes.Time> checkSchedule) {
         this.checkSchedule = checkSchedule;
      }

      public boolean getAutoStage() {
         return this.autoStage;
      }

      public void setAutoStage(boolean autoStage) {
         this.autoStage = autoStage;
      }

      public boolean getAutoUpdate() {
         return this.autoUpdate;
      }

      public void setAutoUpdate(boolean autoUpdate) {
         this.autoUpdate = autoUpdate;
      }

      public boolean getManualControl() {
         return this.manualControl;
      }

      public void setManualControl(boolean manualControl) {
         this.manualControl = manualControl;
      }

      public StructType _getType() {
         return PolicyDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("custom_URL", BindingsUtil.toDataValue(this.customURL, this._getType().getField("custom_URL")));
         structValue.setField("default_URL", BindingsUtil.toDataValue(this.defaultURL, this._getType().getField("default_URL")));
         structValue.setField("username", BindingsUtil.toDataValue(this.username, this._getType().getField("username")));
         structValue.setField("check_schedule", BindingsUtil.toDataValue(this.checkSchedule, this._getType().getField("check_schedule")));
         structValue.setField("auto_stage", BindingsUtil.toDataValue(this.autoStage, this._getType().getField("auto_stage")));
         structValue.setField("auto_update", BindingsUtil.toDataValue(this.autoUpdate, this._getType().getField("auto_update")));
         structValue.setField("manual_control", BindingsUtil.toDataValue(this.manualControl, this._getType().getField("manual_control")));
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
         return PolicyDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static PolicyTypes.Info _newInstance(StructValue structValue) {
         return new PolicyTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(PolicyDefinitions.info.getName());
      }

      public static final class Builder {
         private String customURL;
         private String defaultURL;
         private String username;
         private List<PolicyTypes.Time> checkSchedule;
         private boolean autoStage;
         private boolean autoUpdate;
         private boolean manualControl;

         public Builder(String defaultURL, List<PolicyTypes.Time> checkSchedule, boolean autoStage, boolean autoUpdate, boolean manualControl) {
            this.defaultURL = defaultURL;
            this.checkSchedule = checkSchedule;
            this.autoStage = autoStage;
            this.autoUpdate = autoUpdate;
            this.manualControl = manualControl;
         }

         public PolicyTypes.Info.Builder setCustomURL(String customURL) {
            this.customURL = customURL;
            return this;
         }

         public PolicyTypes.Info.Builder setUsername(String username) {
            this.username = username;
            return this;
         }

         public PolicyTypes.Info build() {
            PolicyTypes.Info result = new PolicyTypes.Info();
            result.setCustomURL(this.customURL);
            result.setDefaultURL(this.defaultURL);
            result.setUsername(this.username);
            result.setCheckSchedule(this.checkSchedule);
            result.setAutoStage(this.autoStage);
            result.setAutoUpdate(this.autoUpdate);
            result.setManualControl(this.manualControl);
            return result;
         }
      }
   }

   public static final class Time implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private PolicyTypes.DayOfWeek day;
      private long hour;
      private long minute;
      protected final StructValue __dynamicStructureFields;

      public Time() {
         this(createEmptyStructValue());
      }

      protected Time(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public PolicyTypes.DayOfWeek getDay() {
         return this.day;
      }

      public void setDay(PolicyTypes.DayOfWeek day) {
         this.day = day;
      }

      public long getHour() {
         return this.hour;
      }

      public void setHour(long hour) {
         this.hour = hour;
      }

      public long getMinute() {
         return this.minute;
      }

      public void setMinute(long minute) {
         this.minute = minute;
      }

      public StructType _getType() {
         return PolicyDefinitions.time;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("day", BindingsUtil.toDataValue(this.day, this._getType().getField("day")));
         structValue.setField("hour", BindingsUtil.toDataValue(this.hour, this._getType().getField("hour")));
         structValue.setField("minute", BindingsUtil.toDataValue(this.minute, this._getType().getField("minute")));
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
         return PolicyDefinitions.time;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static PolicyTypes.Time _newInstance(StructValue structValue) {
         return new PolicyTypes.Time(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(PolicyDefinitions.time.getName());
      }

      public static final class Builder {
         private PolicyTypes.DayOfWeek day;
         private long hour;
         private long minute;

         public Builder(PolicyTypes.DayOfWeek day, long hour, long minute) {
            this.day = day;
            this.hour = hour;
            this.minute = minute;
         }

         public PolicyTypes.Time build() {
            PolicyTypes.Time result = new PolicyTypes.Time();
            result.setDay(this.day);
            result.setHour(this.hour);
            result.setMinute(this.minute);
            return result;
         }
      }
   }

   public static final class DayOfWeek extends ApiEnumeration<PolicyTypes.DayOfWeek> {
      public static final PolicyTypes.DayOfWeek MONDAY = new PolicyTypes.DayOfWeek("MONDAY");
      public static final PolicyTypes.DayOfWeek TUESDAY = new PolicyTypes.DayOfWeek("TUESDAY");
      public static final PolicyTypes.DayOfWeek WEDNESDAY = new PolicyTypes.DayOfWeek("WEDNESDAY");
      public static final PolicyTypes.DayOfWeek THURSDAY = new PolicyTypes.DayOfWeek("THURSDAY");
      public static final PolicyTypes.DayOfWeek FRIDAY = new PolicyTypes.DayOfWeek("FRIDAY");
      public static final PolicyTypes.DayOfWeek SATURDAY = new PolicyTypes.DayOfWeek("SATURDAY");
      public static final PolicyTypes.DayOfWeek SUNDAY = new PolicyTypes.DayOfWeek("SUNDAY");
      private static final long serialVersionUID = 1L;
      private static final PolicyTypes.DayOfWeek[] $VALUES;
      private static final Map<String, PolicyTypes.DayOfWeek> $NAME_TO_VALUE_MAP;

      private DayOfWeek() {
         super(PolicyTypes.DayOfWeek.Values._UNKNOWN.name());
      }

      private DayOfWeek(String name) {
         super(name);
      }

      public static PolicyTypes.DayOfWeek[] values() {
         return (PolicyTypes.DayOfWeek[])$VALUES.clone();
      }

      public static PolicyTypes.DayOfWeek valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            PolicyTypes.DayOfWeek predefined = (PolicyTypes.DayOfWeek)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new PolicyTypes.DayOfWeek(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == PolicyTypes.DayOfWeek.Values._UNKNOWN;
      }

      public PolicyTypes.DayOfWeek.Values getEnumValue() {
         try {
            return PolicyTypes.DayOfWeek.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return PolicyTypes.DayOfWeek.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new PolicyTypes.DayOfWeek[]{MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY};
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
