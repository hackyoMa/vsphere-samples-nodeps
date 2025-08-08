package com.vmware.vcenter.deployment;

import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.ListType;
import com.vmware.vapi.bindings.type.StringType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.bindings.type.VoidType;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.OperationDef;
import com.vmware.vapi.internal.data.ConstraintValidator;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class QuestionDefinitions {
   public static final StructType question = questionInit();
   public static final StructType info = infoInit();
   public static final StructType answerSpec = answerSpecInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return QuestionDefinitions.info;
      }
   };
   public static final OperationDef __getDef = __getDefInit();
   public static final StructType __answerInput = __answerInputInit();
   public static final Type __answerOutput = new VoidType();
   public static final OperationDef __answerDef = __answerDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType questionInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("id", new StringType());
      details = new StructType.FieldNameDetails("id", "id", "getId", "setId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("question", new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      });
      details = new StructType.FieldNameDetails("question", "question", "getQuestion", "setQuestion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("type", new EnumType("com.vmware.vcenter.deployment.question.question_type", QuestionTypes.QuestionType.class));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("default_answer", new StringType());
      details = new StructType.FieldNameDetails("default_answer", "defaultAnswer", "getDefaultAnswer", "setDefaultAnswer");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("possible_answers", new ListType(new StringType()));
      details = new StructType.FieldNameDetails("possible_answers", "possibleAnswers", "getPossibleAnswers", "setPossibleAnswers");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.deployment.question.question", fields, QuestionTypes.Question.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType infoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("questions", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return QuestionDefinitions.question;
         }
      }));
      details = new StructType.FieldNameDetails("questions", "questions", "getQuestions", "setQuestions");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.deployment.question.info", fields, QuestionTypes.Info.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType answerSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("question_id", new StringType());
      details = new StructType.FieldNameDetails("question_id", "questionId", "getQuestionId", "setQuestionId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("answer_val", new StringType());
      details = new StructType.FieldNameDetails("answer_val", "answerVal", "getAnswerVal", "setAnswerVal");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.deployment.question.answer_spec", fields, QuestionTypes.AnswerSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/vcenter/deployment/question", "GET", (String)null, (String)null);
      return operationDef;
   }

   private static StructType __answerInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("spec", new TypeReference<StructType>() {
         public StructType resolve() {
            return QuestionDefinitions.answerSpec;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __answerDefInit() {
      OperationDef operationDef = new OperationDef("answer", "/vcenter/deployment/question?action=answer", "POST", (String)null, (String)null);
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__getDef, __answerDef);
   }
}
