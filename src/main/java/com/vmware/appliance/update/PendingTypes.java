package com.vmware.appliance.update;

import com.vmware.appliance.Notifications;
import com.vmware.vapi.bindings.ApiEnumeration;
import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import com.vmware.vapi.std.LocalizableMessage;
import java.io.Serializable;
import java.util.Calendar;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;

public interface PendingTypes {
   public static final class PrecheckResult implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private Calendar checkTime;
      private Long estimatedTimeToInstall;
      private Long estimatedTimeToRollback;
      private boolean rebootRequired;
      private Notifications issues;
      private List<PendingTypes.Question> questions;
      protected final StructValue __dynamicStructureFields;

      public PrecheckResult() {
         this(createEmptyStructValue());
      }

      protected PrecheckResult(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public Calendar getCheckTime() {
         return this.checkTime;
      }

      public void setCheckTime(Calendar checkTime) {
         this.checkTime = checkTime;
      }

      public Long getEstimatedTimeToInstall() {
         return this.estimatedTimeToInstall;
      }

      public void setEstimatedTimeToInstall(Long estimatedTimeToInstall) {
         this.estimatedTimeToInstall = estimatedTimeToInstall;
      }

      public Long getEstimatedTimeToRollback() {
         return this.estimatedTimeToRollback;
      }

      public void setEstimatedTimeToRollback(Long estimatedTimeToRollback) {
         this.estimatedTimeToRollback = estimatedTimeToRollback;
      }

      public boolean getRebootRequired() {
         return this.rebootRequired;
      }

      public void setRebootRequired(boolean rebootRequired) {
         this.rebootRequired = rebootRequired;
      }

      public Notifications getIssues() {
         return this.issues;
      }

      public void setIssues(Notifications issues) {
         this.issues = issues;
      }

      public List<PendingTypes.Question> getQuestions() {
         return this.questions;
      }

      public void setQuestions(List<PendingTypes.Question> questions) {
         this.questions = questions;
      }

      public StructType _getType() {
         return PendingDefinitions.precheckResult;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("check_time", BindingsUtil.toDataValue(this.checkTime, this._getType().getField("check_time")));
         structValue.setField("estimated_time_to_install", BindingsUtil.toDataValue(this.estimatedTimeToInstall, this._getType().getField("estimated_time_to_install")));
         structValue.setField("estimated_time_to_rollback", BindingsUtil.toDataValue(this.estimatedTimeToRollback, this._getType().getField("estimated_time_to_rollback")));
         structValue.setField("reboot_required", BindingsUtil.toDataValue(this.rebootRequired, this._getType().getField("reboot_required")));
         structValue.setField("issues", BindingsUtil.toDataValue(this.issues, this._getType().getField("issues")));
         structValue.setField("questions", BindingsUtil.toDataValue(this.questions, this._getType().getField("questions")));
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
         return PendingDefinitions.precheckResult;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static PendingTypes.PrecheckResult _newInstance(StructValue structValue) {
         return new PendingTypes.PrecheckResult(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(PendingDefinitions.precheckResult.getName());
      }

      public static final class Builder {
         private Calendar checkTime;
         private Long estimatedTimeToInstall;
         private Long estimatedTimeToRollback;
         private boolean rebootRequired;
         private Notifications issues;
         private List<PendingTypes.Question> questions;

         public Builder(Calendar checkTime, boolean rebootRequired, List<PendingTypes.Question> questions) {
            this.checkTime = checkTime;
            this.rebootRequired = rebootRequired;
            this.questions = questions;
         }

         public PendingTypes.PrecheckResult.Builder setEstimatedTimeToInstall(Long estimatedTimeToInstall) {
            this.estimatedTimeToInstall = estimatedTimeToInstall;
            return this;
         }

         public PendingTypes.PrecheckResult.Builder setEstimatedTimeToRollback(Long estimatedTimeToRollback) {
            this.estimatedTimeToRollback = estimatedTimeToRollback;
            return this;
         }

         public PendingTypes.PrecheckResult.Builder setIssues(Notifications issues) {
            this.issues = issues;
            return this;
         }

         public PendingTypes.PrecheckResult build() {
            PendingTypes.PrecheckResult result = new PendingTypes.PrecheckResult();
            result.setCheckTime(this.checkTime);
            result.setEstimatedTimeToInstall(this.estimatedTimeToInstall);
            result.setEstimatedTimeToRollback(this.estimatedTimeToRollback);
            result.setRebootRequired(this.rebootRequired);
            result.setIssues(this.issues);
            result.setQuestions(this.questions);
            return result;
         }
      }
   }

   public static final class Question implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String dataItem;
      private LocalizableMessage text;
      private LocalizableMessage description;
      private PendingTypes.Question.InputType type;
      private List<String> allowedValues;
      private String regexp;
      private String defaultAnswer;
      protected final StructValue __dynamicStructureFields;

      public Question() {
         this(createEmptyStructValue());
      }

      protected Question(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getDataItem() {
         return this.dataItem;
      }

      public void setDataItem(String dataItem) {
         this.dataItem = dataItem;
      }

      public LocalizableMessage getText() {
         return this.text;
      }

      public void setText(LocalizableMessage text) {
         this.text = text;
      }

      public LocalizableMessage getDescription() {
         return this.description;
      }

      public void setDescription(LocalizableMessage description) {
         this.description = description;
      }

      public PendingTypes.Question.InputType getType() {
         return this.type;
      }

      public void setType(PendingTypes.Question.InputType type) {
         this.type = type;
      }

      public List<String> getAllowedValues() {
         return this.allowedValues;
      }

      public void setAllowedValues(List<String> allowedValues) {
         this.allowedValues = allowedValues;
      }

      public String getRegexp() {
         return this.regexp;
      }

      public void setRegexp(String regexp) {
         this.regexp = regexp;
      }

      public String getDefaultAnswer() {
         return this.defaultAnswer;
      }

      public void setDefaultAnswer(String defaultAnswer) {
         this.defaultAnswer = defaultAnswer;
      }

      public StructType _getType() {
         return PendingDefinitions.question;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("data_item", BindingsUtil.toDataValue(this.dataItem, this._getType().getField("data_item")));
         structValue.setField("text", BindingsUtil.toDataValue(this.text, this._getType().getField("text")));
         structValue.setField("description", BindingsUtil.toDataValue(this.description, this._getType().getField("description")));
         structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
         structValue.setField("allowed_values", BindingsUtil.toDataValue(this.allowedValues, this._getType().getField("allowed_values")));
         structValue.setField("regexp", BindingsUtil.toDataValue(this.regexp, this._getType().getField("regexp")));
         structValue.setField("default_answer", BindingsUtil.toDataValue(this.defaultAnswer, this._getType().getField("default_answer")));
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
         return PendingDefinitions.question;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static PendingTypes.Question _newInstance(StructValue structValue) {
         return new PendingTypes.Question(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(PendingDefinitions.question.getName());
      }

      public static final class Builder {
         private String dataItem;
         private LocalizableMessage text;
         private LocalizableMessage description;
         private PendingTypes.Question.InputType type;
         private List<String> allowedValues;
         private String regexp;
         private String defaultAnswer;

         public Builder(String dataItem, LocalizableMessage text, LocalizableMessage description, PendingTypes.Question.InputType type) {
            this.dataItem = dataItem;
            this.text = text;
            this.description = description;
            this.type = type;
         }

         public PendingTypes.Question.Builder setAllowedValues(List<String> allowedValues) {
            this.allowedValues = allowedValues;
            return this;
         }

         public PendingTypes.Question.Builder setRegexp(String regexp) {
            this.regexp = regexp;
            return this;
         }

         public PendingTypes.Question.Builder setDefaultAnswer(String defaultAnswer) {
            this.defaultAnswer = defaultAnswer;
            return this;
         }

         public PendingTypes.Question build() {
            PendingTypes.Question result = new PendingTypes.Question();
            result.setDataItem(this.dataItem);
            result.setText(this.text);
            result.setDescription(this.description);
            result.setType(this.type);
            result.setAllowedValues(this.allowedValues);
            result.setRegexp(this.regexp);
            result.setDefaultAnswer(this.defaultAnswer);
            return result;
         }
      }

      public static final class InputType extends ApiEnumeration<PendingTypes.Question.InputType> {
         public static final PendingTypes.Question.InputType PLAIN_TEXT = new PendingTypes.Question.InputType("PLAIN_TEXT");
         public static final PendingTypes.Question.InputType BOOLEAN = new PendingTypes.Question.InputType("BOOLEAN");
         public static final PendingTypes.Question.InputType PASSWORD = new PendingTypes.Question.InputType("PASSWORD");
         private static final long serialVersionUID = 1L;
         private static final PendingTypes.Question.InputType[] $VALUES;
         private static final Map<String, PendingTypes.Question.InputType> $NAME_TO_VALUE_MAP;

         private InputType() {
            super(PendingTypes.Question.InputType.Values._UNKNOWN.name());
         }

         private InputType(String name) {
            super(name);
         }

         public static PendingTypes.Question.InputType[] values() {
            return (PendingTypes.Question.InputType[])$VALUES.clone();
         }

         public static PendingTypes.Question.InputType valueOf(String name) {
            if (name == null) {
               throw new NullPointerException();
            } else {
               PendingTypes.Question.InputType predefined = (PendingTypes.Question.InputType)$NAME_TO_VALUE_MAP.get(name);
               return predefined != null ? predefined : new PendingTypes.Question.InputType(name);
            }
         }

         public boolean isUnknown() {
            return this.getEnumValue() == PendingTypes.Question.InputType.Values._UNKNOWN;
         }

         public PendingTypes.Question.InputType.Values getEnumValue() {
            try {
               return PendingTypes.Question.InputType.Values.valueOf(this.name());
            } catch (IllegalArgumentException var2) {
               return PendingTypes.Question.InputType.Values._UNKNOWN;
            }
         }

         private Object readResolve() {
            return valueOf(this.name());
         }

         static {
            $VALUES = new PendingTypes.Question.InputType[]{PLAIN_TEXT, BOOLEAN, PASSWORD};
            $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
         }

         public static enum Values {
            PLAIN_TEXT,
            BOOLEAN,
            PASSWORD,
            _UNKNOWN;
         }
      }
   }

   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private List<LocalizableMessage> contents;
      private List<ServiceInfo> servicesWillBeStopped;
      private List<LocalizableMessage> eulas;
      private boolean staged;
      private LocalizableMessage description;
      private CommonInfo.Priority priority;
      private CommonInfo.Severity severity;
      private CommonInfo.Category updateType;
      private Calendar releaseDate;
      private boolean rebootRequired;
      private long size;
      protected final StructValue __dynamicStructureFields;

      public Info() {
         this(createEmptyStructValue());
      }

      protected Info(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public List<LocalizableMessage> getContents() {
         return this.contents;
      }

      public void setContents(List<LocalizableMessage> contents) {
         this.contents = contents;
      }

      public List<ServiceInfo> getServicesWillBeStopped() {
         return this.servicesWillBeStopped;
      }

      public void setServicesWillBeStopped(List<ServiceInfo> servicesWillBeStopped) {
         this.servicesWillBeStopped = servicesWillBeStopped;
      }

      public List<LocalizableMessage> getEulas() {
         return this.eulas;
      }

      public void setEulas(List<LocalizableMessage> eulas) {
         this.eulas = eulas;
      }

      public boolean getStaged() {
         return this.staged;
      }

      public void setStaged(boolean staged) {
         this.staged = staged;
      }

      public LocalizableMessage getDescription() {
         return this.description;
      }

      public void setDescription(LocalizableMessage description) {
         this.description = description;
      }

      public CommonInfo.Priority getPriority() {
         return this.priority;
      }

      public void setPriority(CommonInfo.Priority priority) {
         this.priority = priority;
      }

      public CommonInfo.Severity getSeverity() {
         return this.severity;
      }

      public void setSeverity(CommonInfo.Severity severity) {
         this.severity = severity;
      }

      public CommonInfo.Category getUpdateType() {
         return this.updateType;
      }

      public void setUpdateType(CommonInfo.Category updateType) {
         this.updateType = updateType;
      }

      public Calendar getReleaseDate() {
         return this.releaseDate;
      }

      public void setReleaseDate(Calendar releaseDate) {
         this.releaseDate = releaseDate;
      }

      public boolean getRebootRequired() {
         return this.rebootRequired;
      }

      public void setRebootRequired(boolean rebootRequired) {
         this.rebootRequired = rebootRequired;
      }

      public long getSize() {
         return this.size;
      }

      public void setSize(long size) {
         this.size = size;
      }

      public StructType _getType() {
         return PendingDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("contents", BindingsUtil.toDataValue(this.contents, this._getType().getField("contents")));
         structValue.setField("services_will_be_stopped", BindingsUtil.toDataValue(this.servicesWillBeStopped, this._getType().getField("services_will_be_stopped")));
         structValue.setField("eulas", BindingsUtil.toDataValue(this.eulas, this._getType().getField("eulas")));
         structValue.setField("staged", BindingsUtil.toDataValue(this.staged, this._getType().getField("staged")));
         structValue.setField("description", BindingsUtil.toDataValue(this.description, this._getType().getField("description")));
         structValue.setField("priority", BindingsUtil.toDataValue(this.priority, this._getType().getField("priority")));
         structValue.setField("severity", BindingsUtil.toDataValue(this.severity, this._getType().getField("severity")));
         structValue.setField("update_type", BindingsUtil.toDataValue(this.updateType, this._getType().getField("update_type")));
         structValue.setField("release_date", BindingsUtil.toDataValue(this.releaseDate, this._getType().getField("release_date")));
         structValue.setField("reboot_required", BindingsUtil.toDataValue(this.rebootRequired, this._getType().getField("reboot_required")));
         structValue.setField("size", BindingsUtil.toDataValue(this.size, this._getType().getField("size")));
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
         return PendingDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static PendingTypes.Info _newInstance(StructValue structValue) {
         return new PendingTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(PendingDefinitions.info.getName());
      }

      public static final class Builder {
         private List<LocalizableMessage> contents;
         private List<ServiceInfo> servicesWillBeStopped;
         private List<LocalizableMessage> eulas;
         private boolean staged;
         private LocalizableMessage description;
         private CommonInfo.Priority priority;
         private CommonInfo.Severity severity;
         private CommonInfo.Category updateType;
         private Calendar releaseDate;
         private boolean rebootRequired;
         private long size;

         public Builder(List<LocalizableMessage> contents, List<ServiceInfo> servicesWillBeStopped, List<LocalizableMessage> eulas, boolean staged, LocalizableMessage description, CommonInfo.Priority priority, CommonInfo.Severity severity, CommonInfo.Category updateType, Calendar releaseDate, boolean rebootRequired, long size) {
            this.contents = contents;
            this.servicesWillBeStopped = servicesWillBeStopped;
            this.eulas = eulas;
            this.staged = staged;
            this.description = description;
            this.priority = priority;
            this.severity = severity;
            this.updateType = updateType;
            this.releaseDate = releaseDate;
            this.rebootRequired = rebootRequired;
            this.size = size;
         }

         public PendingTypes.Info build() {
            PendingTypes.Info result = new PendingTypes.Info();
            result.setContents(this.contents);
            result.setServicesWillBeStopped(this.servicesWillBeStopped);
            result.setEulas(this.eulas);
            result.setStaged(this.staged);
            result.setDescription(this.description);
            result.setPriority(this.priority);
            result.setSeverity(this.severity);
            result.setUpdateType(this.updateType);
            result.setReleaseDate(this.releaseDate);
            result.setRebootRequired(this.rebootRequired);
            result.setSize(this.size);
            return result;
         }
      }
   }

   public static final class SourceType extends ApiEnumeration<PendingTypes.SourceType> {
      public static final PendingTypes.SourceType LAST_CHECK = new PendingTypes.SourceType("LAST_CHECK");
      public static final PendingTypes.SourceType LOCAL = new PendingTypes.SourceType("LOCAL");
      public static final PendingTypes.SourceType LOCAL_AND_ONLINE = new PendingTypes.SourceType("LOCAL_AND_ONLINE");
      private static final long serialVersionUID = 1L;
      private static final PendingTypes.SourceType[] $VALUES;
      private static final Map<String, PendingTypes.SourceType> $NAME_TO_VALUE_MAP;

      private SourceType() {
         super(PendingTypes.SourceType.Values._UNKNOWN.name());
      }

      private SourceType(String name) {
         super(name);
      }

      public static PendingTypes.SourceType[] values() {
         return (PendingTypes.SourceType[])$VALUES.clone();
      }

      public static PendingTypes.SourceType valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            PendingTypes.SourceType predefined = (PendingTypes.SourceType)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new PendingTypes.SourceType(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == PendingTypes.SourceType.Values._UNKNOWN;
      }

      public PendingTypes.SourceType.Values getEnumValue() {
         try {
            return PendingTypes.SourceType.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return PendingTypes.SourceType.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new PendingTypes.SourceType[]{LAST_CHECK, LOCAL, LOCAL_AND_ONLINE};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         LAST_CHECK,
         LOCAL,
         LOCAL_AND_ONLINE,
         _UNKNOWN;
      }
   }
}
