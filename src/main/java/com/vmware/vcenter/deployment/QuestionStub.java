package com.vmware.vcenter.deployment;

import com.vmware.vapi.bindings.StubConfigurationBase;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.core.ApiProvider;
import com.vmware.vapi.core.InterfaceIdentifier;
import com.vmware.vapi.core.MethodIdentifier;
import com.vmware.vapi.internal.bindings.StructValueBuilder;
import com.vmware.vapi.internal.bindings.Stub;
import com.vmware.vapi.internal.bindings.TypeConverter;
import java.util.Arrays;

public class QuestionStub extends Stub implements com.vmware.vcenter.deployment.Question {
   public QuestionStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vcenter.deployment.question"), config);
   }

   public QuestionStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public QuestionTypes.Info get() {
      return this.get((InvocationConfig)null);
   }

   public QuestionTypes.Info get(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(QuestionDefinitions.__getInput, this.converter);
      QuestionTypes.Info result = null;
      result = (QuestionTypes.Info)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, QuestionDefinitions.__getInput, QuestionDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.internalServerError;
         }
      }), invocationConfig);
      return result;
   }

   public void get(AsyncCallback<QuestionTypes.Info> asyncCallback) {
      this.get(asyncCallback, (InvocationConfig)null);
   }

   public void get(AsyncCallback<QuestionTypes.Info> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(QuestionDefinitions.__getInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, QuestionDefinitions.__getInput, QuestionDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.internalServerError;
         }
      }), invocationConfig, asyncCallback);
   }

   public void answer(QuestionTypes.AnswerSpec spec) {
      this.answer(spec, (InvocationConfig)null);
   }

   public void answer(QuestionTypes.AnswerSpec spec, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(QuestionDefinitions.__answerInput, this.converter);
      strBuilder.addStructField("spec", spec);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "answer"), strBuilder, QuestionDefinitions.__answerInput, QuestionDefinitions.__answerOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.internalServerError;
         }
      }), invocationConfig);
   }

   public void answer(QuestionTypes.AnswerSpec spec, AsyncCallback<Void> asyncCallback) {
      this.answer(spec, asyncCallback, (InvocationConfig)null);
   }

   public void answer(QuestionTypes.AnswerSpec spec, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(QuestionDefinitions.__answerInput, this.converter);
      strBuilder.addStructField("spec", spec);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "answer"), strBuilder, QuestionDefinitions.__answerInput, QuestionDefinitions.__answerOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.internalServerError;
         }
      }), invocationConfig, asyncCallback);
   }
}
