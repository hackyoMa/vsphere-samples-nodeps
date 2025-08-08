package com.vmware.vapi.internal.bindings;

import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.StubConfigurationBase;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.AsyncCallbackSyncAdapter;
import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vapi.bindings.client.RetryPolicy;
import com.vmware.vapi.bindings.type.AnyErrorType;
import com.vmware.vapi.bindings.type.ErrorType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.core.ApiProvider;
import com.vmware.vapi.core.AsyncHandle;
import com.vmware.vapi.core.ExecutionContext;
import com.vmware.vapi.core.InterfaceIdentifier;
import com.vmware.vapi.core.MethodIdentifier;
import com.vmware.vapi.core.MethodResult;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.ErrorValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.diagnostics.LogDiagnosticUtil;
import com.vmware.vapi.diagnostics.Slf4jMDCLogConfigurator;
import com.vmware.vapi.internal.bindings.convert.NameToTypeResolver;
import com.vmware.vapi.internal.bindings.convert.UniTypeConverter;
import com.vmware.vapi.internal.bindings.convert.impl.DefaultConverterFactory;
import com.vmware.vapi.internal.bindings.convert.impl.JavaClassStructConverter;
import com.vmware.vapi.internal.bindings.convert.impl.MapBasedNameToTypeResolver;
import com.vmware.vapi.std.Progress;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.apache.commons.lang.Validate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Stub {
   private static final Logger logger = LoggerFactory.getLogger(Stub.class);
   protected final InterfaceIdentifier ifaceId;
   protected final ApiProvider apiProvider;
   protected final TypeConverter converter;
   protected final ExecutionContext.SecurityContext securityContext;
   private final RetryPolicy retryPolicy;

   protected Stub(ApiProvider apiProvider, InterfaceIdentifier ifaceId, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, ifaceId, config);
   }

   protected Stub(ApiProvider apiProvider, TypeConverter typeConverter, InterfaceIdentifier ifaceId, StubConfigurationBase config) {
      Validate.notNull(apiProvider);
      Validate.notNull(config);
      Validate.notNull(ifaceId);
      this.ifaceId = ifaceId;
      this.apiProvider = apiProvider;
      this.converter = typeConverter != null ? typeConverter : createTypeConverter(config.getErrorTypes());
      this.securityContext = config.getSecurityContext();
      this.retryPolicy = config.getRetryPolicy();
   }

   protected <T> T invokeMethod(MethodIdentifier methodId, StructValueBuilder structBuilder, StructType inputType, Type outputType, Collection<Type> errorTypes, InvocationConfig invocationConfig) {
      AsyncCallbackSyncAdapter<T> future = new AsyncCallbackSyncAdapter();
      this.invokeMethodAsync(methodId, structBuilder, inputType, outputType, errorTypes, invocationConfig, future);

      try {
         return future.get();
      } catch (InterruptedException var9) {
         Thread.currentThread().interrupt();
         throw new RuntimeException(var9);
      }
   }

   protected <T> void invokeMethodAsync(MethodIdentifier methodId, StructValueBuilder structBuilder, StructType inputType, Type outputType, Collection<Type> errorTypes, InvocationConfig invocationConfig, AsyncCallback<T> asyncCallback) {
      StructValue inputValue;
      try {
         inputValue = structBuilder.getStructValue();
         this.validateInput(inputType, inputValue, methodId);
      } catch (RuntimeException var10) {
         asyncCallback.onError(BindingsExceptionTranslator.translate(var10));
         return;
      }

      ExecutionContext execCtx = this.getExecutionContext(invocationConfig);
      this.invoke(methodId, inputValue, outputType, errorTypes, execCtx, asyncCallback, 0);
   }

   private <T> void invoke(final MethodIdentifier methodId, final StructValue inputValue, final Type outputType, final Collection<Type> errorTypes, final ExecutionContext execCtx, final AsyncCallback<T> asyncCallback, final int invocationAttempt) {
      String serviceId = methodId.getInterfaceIdentifier().getName();
      String operationId = methodId.getName();
      Object cb;
      if (this.retryPolicy != null) {
         RetryingCallback.Retryable retryable = new RetryingCallback.Retryable() {
            public void retry(RetryPolicy.RetrySpec retrySpec) {
               Stub.this.invoke(methodId, inputValue, outputType, errorTypes, Stub.getExecutionContextForRetry(execCtx, retrySpec), asyncCallback, invocationAttempt + 1);
            }
         };
         cb = new RetryingCallback(asyncCallback, this.retryPolicy, new RetryPolicy.RetryContext(serviceId, operationId, execCtx, inputValue), invocationAttempt, retryable);
      } else {
         cb = asyncCallback;
      }

      Slf4jMDCLogConfigurator logConfig = new Slf4jMDCLogConfigurator();

      try {
         logConfig.configureContext(LogDiagnosticUtil.getDiagnosticContext(execCtx));
         this.invoke(serviceId, operationId, inputValue, outputType, errorTypes, execCtx, (AsyncCallback)cb);
      } finally {
         logConfig.cleanUpContext(LogDiagnosticUtil.getDiagnosticKeys());
      }

   }

   private <T> void invoke(String serviceId, String operationId, StructValue inputValue, final Type outputType, final Collection<Type> errorTypes, ExecutionContext execCtx, final AsyncCallback<T> asyncCallback) {
      this.apiProvider.invoke(serviceId, operationId, inputValue, execCtx, new AsyncHandle<MethodResult>() {
         public void updateProgress(DataValue progress) {
            asyncCallback.onProgress(Stub.this.convertProgress(progress));
         }

         public void setResult(MethodResult value) {
            if (!value.success()) {
               asyncCallback.onError(Stub.this.convertError(value.getError(), errorTypes));
            } else {
               asyncCallback.onResult(Stub.this.convert(value.getOutput(), outputType));
            }

         }

         public void setError(RuntimeException error) {
            asyncCallback.onError(BindingsExceptionTranslator.translate(error));
         }
      });
   }

   private void validateInput(StructType inputType, StructValue inputValue, MethodIdentifier methodId) {
      ValidatorUtil.validate(inputType, inputValue, methodId);
   }

   ErrorType resolveErrorType(ErrorValue errValue, Collection<Type> errorTypes) {
      if (errValue == null) {
         return null;
      } else {
         String errorValueName = errValue.getName();
         if (errorTypes != null) {
            Iterator i$ = errorTypes.iterator();

            while(i$.hasNext()) {
               Type t = (Type)i$.next();
               ErrorType errType = (ErrorType)((TypeReference)t).resolve();
               if (errorValueName.equals(errType.getName())) {
                  return errType;
               }
            }
         }

         return null;
      }
   }

   public String toString() {
      return this.getClass().getName() + "<" + this.ifaceId.getName() + ">";
   }

   private static ExecutionContext getExecutionContextForRetry(ExecutionContext oldContext, RetryPolicy.RetrySpec retrySpec) {
      if (retrySpec.getInvocationConfig() == null) {
         return oldContext;
      } else {
         InvocationConfig invocationConfig = retrySpec.getInvocationConfig();
         ExecutionContext newContext = invocationConfig.getExecutionContext();
         if (newContext == null) {
            return oldContext;
         } else {
            ExecutionContext.ApplicationData newData = newContext.retrieveApplicationData();
            ExecutionContext.ApplicationData oldData = oldContext.retrieveApplicationData();
            if (newData == null) {
               newData = oldData;
            } else if (getOpId(newData) == null && getOpId(oldData) != null) {
               newData = add(newData, "opId", getOpId(oldData));
            }

            ExecutionContext.SecurityContext newSecurity = newContext.retrieveSecurityContext();
            if (newSecurity == null) {
               newSecurity = oldContext.retrieveSecurityContext();
            }

            return new ExecutionContext(newData, newSecurity);
         }
      }
   }

   private ExecutionContext getExecutionContext(InvocationConfig invocationConfig) {
      return new ExecutionContext(getApplicationData(invocationConfig), this.getSecurityContext(invocationConfig));
   }

   private ExecutionContext.SecurityContext getSecurityContext(InvocationConfig invocationConfig) {
      return invocationConfig != null && invocationConfig.getExecutionContext() != null && invocationConfig.getExecutionContext().retrieveSecurityContext() != null ? invocationConfig.getExecutionContext().retrieveSecurityContext() : this.securityContext;
   }

   private static ExecutionContext.ApplicationData getApplicationData(InvocationConfig invocationConfig) {
      ExecutionContext.ApplicationData defaultData = buildDefaultAppData();
      return invocationConfig != null && invocationConfig.getExecutionContext() != null && invocationConfig.getExecutionContext().retrieveApplicationData() != null ? merge(defaultData, invocationConfig.getExecutionContext().retrieveApplicationData()) : defaultData;
   }

   private static ExecutionContext.ApplicationData merge(ExecutionContext.ApplicationData original, ExecutionContext.ApplicationData extra) {
      Map<String, String> fields = new HashMap(original.getAllProperties());
      fields.putAll(extra.getAllProperties());
      return new ExecutionContext.ApplicationData(fields);
   }

   private static ExecutionContext.ApplicationData add(ExecutionContext.ApplicationData original, String extraKey, String extraValue) {
      Map<String, String> fields = new HashMap(original.getAllProperties());
      fields.put(extraKey, extraValue);
      return new ExecutionContext.ApplicationData(fields);
   }

   private static ExecutionContext.ApplicationData buildDefaultAppData() {
      return new ExecutionContext.ApplicationData(Collections.singletonMap("opId", UUID.randomUUID().toString()));
   }

   private static String getOpId(ExecutionContext.ApplicationData data) {
      return data == null ? null : data.getProperty("opId");
   }

   private <T> T convert(DataValue value, Type type) {
      try {
         return this.converter.convertToJava(value, type);
      } catch (RuntimeException var4) {
         throw BindingsExceptionTranslator.translate(var4);
      }
   }

   private Progress convertProgress(DataValue progressValue) {
      return ProgressConverter.fromValue(progressValue);
   }

   private RuntimeException convertError(ErrorValue error, Collection<Type> errorTypes) {
      Type type = this.resolveErrorType(error, errorTypes);
      if (type == null) {
         type = new AnyErrorType();
      }

      return (RuntimeException)this.convert(error, (Type)type);
   }

   private static TypeConverter createTypeConverter(Set<ErrorType> typeSet) {
      Map<String, StructType> errorTypes = MapBasedNameToTypeResolver.augmentWithStandardErrors(typeSet);
      NameToTypeResolver errorsResolver = new MapBasedNameToTypeResolver(errorTypes);
      return new TypeConverterImpl(new Stub.StubConverterFactory(errorsResolver));
   }

   static final class StubConverterFactory extends DefaultConverterFactory {
      private final UniTypeConverter<StructValue, StructType> skipUnsetStructConverter = new JavaClassStructConverter(StructValue.class, Structure.class, true);

      StubConverterFactory(NameToTypeResolver nameToTypeResolver) {
         super(nameToTypeResolver);
      }

      public UniTypeConverter<StructValue, StructType> getStructConverter() {
         return this.skipUnsetStructConverter;
      }
   }
}
