package com.vmware.vcenter.deployment;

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
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;

public interface QuestionTypes {
   public static final class AnswerSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String questionId;
      private String answerVal;
      protected final StructValue __dynamicStructureFields;

      public AnswerSpec() {
         this(createEmptyStructValue());
      }

      protected AnswerSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getQuestionId() {
         return this.questionId;
      }

      public void setQuestionId(String questionId) {
         this.questionId = questionId;
      }

      public String getAnswerVal() {
         return this.answerVal;
      }

      public void setAnswerVal(String answerVal) {
         this.answerVal = answerVal;
      }

      public StructType _getType() {
         return QuestionDefinitions.answerSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("question_id", BindingsUtil.toDataValue(this.questionId, this._getType().getField("question_id")));
         structValue.setField("answer_val", BindingsUtil.toDataValue(this.answerVal, this._getType().getField("answer_val")));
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
         return QuestionDefinitions.answerSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static QuestionTypes.AnswerSpec _newInstance(StructValue structValue) {
         return new QuestionTypes.AnswerSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(QuestionDefinitions.answerSpec.getName());
      }

      public static final class Builder {
         private String questionId;
         private String answerVal;

         public Builder(String questionId, String answerVal) {
            this.questionId = questionId;
            this.answerVal = answerVal;
         }

         public QuestionTypes.AnswerSpec build() {
            QuestionTypes.AnswerSpec result = new QuestionTypes.AnswerSpec();
            result.setQuestionId(this.questionId);
            result.setAnswerVal(this.answerVal);
            return result;
         }
      }
   }

   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private List<QuestionTypes.Question> questions;
      protected final StructValue __dynamicStructureFields;

      public Info() {
         this(createEmptyStructValue());
      }

      protected Info(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public List<QuestionTypes.Question> getQuestions() {
         return this.questions;
      }

      public void setQuestions(List<QuestionTypes.Question> questions) {
         this.questions = questions;
      }

      public StructType _getType() {
         return QuestionDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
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
         return QuestionDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static QuestionTypes.Info _newInstance(StructValue structValue) {
         return new QuestionTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(QuestionDefinitions.info.getName());
      }

      public static final class Builder {
         private List<QuestionTypes.Question> questions;

         public Builder(List<QuestionTypes.Question> questions) {
            this.questions = questions;
         }

         public QuestionTypes.Info build() {
            QuestionTypes.Info result = new QuestionTypes.Info();
            result.setQuestions(this.questions);
            return result;
         }
      }
   }

   public static final class Question implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String id;
      private LocalizableMessage question;
      private QuestionTypes.QuestionType type;
      private String defaultAnswer;
      private List<String> possibleAnswers;
      protected final StructValue __dynamicStructureFields;

      public Question() {
         this(createEmptyStructValue());
      }

      protected Question(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getId() {
         return this.id;
      }

      public void setId(String id) {
         this.id = id;
      }

      public LocalizableMessage getQuestion() {
         return this.question;
      }

      public void setQuestion(LocalizableMessage question) {
         this.question = question;
      }

      public QuestionTypes.QuestionType getType() {
         return this.type;
      }

      public void setType(QuestionTypes.QuestionType type) {
         this.type = type;
      }

      public String getDefaultAnswer() {
         return this.defaultAnswer;
      }

      public void setDefaultAnswer(String defaultAnswer) {
         this.defaultAnswer = defaultAnswer;
      }

      public List<String> getPossibleAnswers() {
         return this.possibleAnswers;
      }

      public void setPossibleAnswers(List<String> possibleAnswers) {
         this.possibleAnswers = possibleAnswers;
      }

      public StructType _getType() {
         return QuestionDefinitions.question;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("id", BindingsUtil.toDataValue(this.id, this._getType().getField("id")));
         structValue.setField("question", BindingsUtil.toDataValue(this.question, this._getType().getField("question")));
         structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
         structValue.setField("default_answer", BindingsUtil.toDataValue(this.defaultAnswer, this._getType().getField("default_answer")));
         structValue.setField("possible_answers", BindingsUtil.toDataValue(this.possibleAnswers, this._getType().getField("possible_answers")));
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
         return QuestionDefinitions.question;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static QuestionTypes.Question _newInstance(StructValue structValue) {
         return new QuestionTypes.Question(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(QuestionDefinitions.question.getName());
      }

      public static final class Builder {
         private String id;
         private LocalizableMessage question;
         private QuestionTypes.QuestionType type;
         private String defaultAnswer;
         private List<String> possibleAnswers;

         public Builder(String id, LocalizableMessage question, QuestionTypes.QuestionType type, String defaultAnswer, List<String> possibleAnswers) {
            this.id = id;
            this.question = question;
            this.type = type;
            this.defaultAnswer = defaultAnswer;
            this.possibleAnswers = possibleAnswers;
         }

         public QuestionTypes.Question build() {
            QuestionTypes.Question result = new QuestionTypes.Question();
            result.setId(this.id);
            result.setQuestion(this.question);
            result.setType(this.type);
            result.setDefaultAnswer(this.defaultAnswer);
            result.setPossibleAnswers(this.possibleAnswers);
            return result;
         }
      }
   }

   public static final class QuestionType extends ApiEnumeration<QuestionTypes.QuestionType> {
      public static final QuestionTypes.QuestionType YES_NO = new QuestionTypes.QuestionType("YES_NO");
      public static final QuestionTypes.QuestionType OK_CANCEL = new QuestionTypes.QuestionType("OK_CANCEL");
      public static final QuestionTypes.QuestionType ABORT_RETRY_IGNORE = new QuestionTypes.QuestionType("ABORT_RETRY_IGNORE");
      private static final long serialVersionUID = 1L;
      private static final QuestionTypes.QuestionType[] $VALUES;
      private static final Map<String, QuestionTypes.QuestionType> $NAME_TO_VALUE_MAP;

      private QuestionType() {
         super(QuestionTypes.QuestionType.Values._UNKNOWN.name());
      }

      private QuestionType(String name) {
         super(name);
      }

      public static QuestionTypes.QuestionType[] values() {
         return (QuestionTypes.QuestionType[])$VALUES.clone();
      }

      public static QuestionTypes.QuestionType valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            QuestionTypes.QuestionType predefined = (QuestionTypes.QuestionType)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new QuestionTypes.QuestionType(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == QuestionTypes.QuestionType.Values._UNKNOWN;
      }

      public QuestionTypes.QuestionType.Values getEnumValue() {
         try {
            return QuestionTypes.QuestionType.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return QuestionTypes.QuestionType.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new QuestionTypes.QuestionType[]{YES_NO, OK_CANCEL, ABORT_RETRY_IGNORE};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         YES_NO,
         OK_CANCEL,
         ABORT_RETRY_IGNORE,
         _UNKNOWN;
      }
   }
}
