package com.vmware.vapi.internal.bindings;

import com.vmware.vapi.CoreException;
import com.vmware.vapi.Message;
import com.vmware.vapi.MessageFactory;
import com.vmware.vapi.bindings.ApiError;
import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.server.InvocationContext;
import com.vmware.vapi.bindings.type.ErrorType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.core.AsyncHandle;
import com.vmware.vapi.core.InterfaceIdentifier;
import com.vmware.vapi.core.MethodDefinition;
import com.vmware.vapi.core.MethodIdentifier;
import com.vmware.vapi.core.MethodResult;
import com.vmware.vapi.data.ConstraintValidationException;
import com.vmware.vapi.data.DataDefinition;
import com.vmware.vapi.data.DataType;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.ErrorDefinition;
import com.vmware.vapi.data.ErrorValue;
import com.vmware.vapi.data.ListDefinition;
import com.vmware.vapi.data.ListValue;
import com.vmware.vapi.data.OptionalDefinition;
import com.vmware.vapi.data.OptionalValue;
import com.vmware.vapi.data.StructDefinition;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.type.TypeUtil;
import com.vmware.vapi.internal.data.DeepDefinitionVisitor;
import com.vmware.vapi.provider.ApiMethod;
import com.vmware.vapi.provider.local.LocalProvider;
import com.vmware.vapi.std.StandardDataFactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class ApiMethodSkeleton implements ApiMethod {
   private static final Logger logger = LoggerFactory.getLogger(LocalProvider.class);
   static final Set<ErrorDefinition> API_METHOD_SKELETON_ERRORS = Collections.unmodifiableSet(new HashSet(Arrays.asList(StandardDataFactory.createStandardErrorDefinition("com.vmware.vapi.std.errors.invalid_argument"), StandardDataFactory.createStandardErrorDefinition("com.vmware.vapi.std.errors.internal_server_error"), StandardDataFactory.createStandardErrorDefinition("com.vmware.vapi.std.errors.unexpected_input"))));
   static final Set<ErrorDefinition> UNCHECKED_ERRORS = Collections.unmodifiableSet(new HashSet(Arrays.asList(StandardDataFactory.createStandardErrorDefinition("com.vmware.vapi.std.errors.operation_not_found"), StandardDataFactory.createStandardErrorDefinition("com.vmware.vapi.std.errors.unexpected_input"))));
   private final MethodIdentifier id;
   private final MethodDefinition definition;
   private final TypeConverter converter;
   private final Map<Class<?>, ErrorType> errorClass2Type;
   private final StructType inputType;
   private final Type outputType;

   public ApiMethodSkeleton(InterfaceIdentifier ifaceId, String name, StructType inputType, Type outputType, TypeConverter converter, Collection<Type> errorTypes) {
      this(ifaceId, name, inputType, outputType, converter, errorTypes, MethodDefinition.TaskSupport.NONE);
   }

   public ApiMethodSkeleton(InterfaceIdentifier ifaceId, String name, StructType inputType, Type outputType, TypeConverter converter, Collection<Type> errorTypes, MethodDefinition.TaskSupport taskSupport) {
      Validate.notNull(ifaceId);
      Validate.notNull(name);
      Validate.notNull(inputType);
      Validate.notNull(outputType);
      Validate.notNull(converter);
      this.id = new MethodIdentifier(ifaceId, name);
      this.errorClass2Type = new HashMap();
      Set<ErrorDefinition> augmentedErrors = new HashSet(API_METHOD_SKELETON_ERRORS);
      augmentedErrors.addAll(UNCHECKED_ERRORS);
      if (errorTypes != null) {
         Iterator i$ = errorTypes.iterator();

         while(i$.hasNext()) {
            Type type = (Type)i$.next();
            augmentedErrors.add((ErrorDefinition)TypeUtil.toDataDefinition(type));
            ErrorType errType = (ErrorType)((TypeReference)type).resolve();
            this.errorClass2Type.put(errType.getBindingClass(), errType);
         }
      }

      this.inputType = inputType;
      this.outputType = outputType;
      this.definition = new MethodDefinition(this.id, TypeUtil.toDataDefinition(inputType), TypeUtil.toDataDefinition(outputType), augmentedErrors, taskSupport);
      this.converter = converter;
   }

   public MethodIdentifier getIdentifier() {
      return this.id;
   }

   public MethodDefinition getDefinition() {
      return this.definition;
   }

   public DataDefinition getInputDefinition() {
      return this.definition.getInputDefinition();
   }

   public DataDefinition getOutputDefinition() {
      return this.definition.getOutputDefinition();
   }

   public void invoke(InvocationContext invocationContext, DataValue input, AsyncHandle<MethodResult> asyncHandle) {
      try {
         ErrorValue valError = this.validateInput(input);
         if (valError != null) {
            logger.debug((String)"Input validation failed. Completing invocation with error\n {}", (Object)valError);
            asyncHandle.setResult(MethodResult.newErrorResult(valError));
            return;
         }

         ApiMethodSkeleton.ValidatingAsyncHandle validatingHandle = new ApiMethodSkeleton.ValidatingAsyncHandle(asyncHandle, this.outputType, this.id);
         this.doInvoke(invocationContext, (StructValue)input, validatingHandle);
      } catch (RuntimeException var8) {
         logger.debug((String)"Method {} threw an exception", (Object)this.id, (Object)var8);
         MethodResult errorResult = MethodResult.newErrorResult(this.toErrorValue(var8));

         try {
            asyncHandle.setResult(errorResult);
         } catch (IllegalStateException var7) {
            logger.error((String)"Method {} threw an exception after completing the invocation", (Object)this.id, (Object)var8);
         }
      }

   }

   private ErrorValue validateInput(DataValue input) {
      ErrorValue validationError = this.validateInputTypes(input);
      if (validationError != null) {
         return validationError;
      } else {
         StructValue inStruct = (StructValue)input;
         validationError = this.validateInput(inStruct);
         if (validationError != null) {
            return validationError;
         } else {
            StructDefinition inDef = (StructDefinition)((StructDefinition)this.definition.getInputDefinition());
            validationError = this.checkForUnknownFields(inStruct, inDef);
            return validationError != null ? validationError : null;
         }
      }
   }

   protected ErrorValue toErrorValue(RuntimeException ex) {
      return this.toErrorValue(this.converter, ex, true);
   }

   public ErrorValue toErrorValue(TypeConverter converter, RuntimeException ex) {
      return this.toErrorValue(converter, ex, false);
   }

   public ErrorValue toErrorValue(TypeConverter converter, RuntimeException ex, boolean onInput) {
      if (ex instanceof ConstraintValidationException) {
         ConstraintValidationException cve = (ConstraintValidationException)ex;
         logger.error((String)"Validation error", (Throwable)cve);
         return StandardDataFactory.createErrorValueForMessages(onInput ? "com.vmware.vapi.std.errors.invalid_argument" : "com.vmware.vapi.std.errors.internal_server_error", cve.getExceptionMessages());
      } else if (ex instanceof CoreException) {
         CoreException coreExc = (CoreException)ex;
         logger.error((String)"Invocation error", (Throwable)coreExc);
         return buildInternalServerErrorValue(coreExc.getExceptionMessages());
      } else {
         return this.convertToErrorValue(converter, ex);
      }
   }

   private ErrorValue validateInputTypes(DataValue input) {
      return (input == null || input instanceof StructValue) && this.definition.getInputDefinition() instanceof StructDefinition ? null : StandardDataFactory.createErrorValueForMessages("com.vmware.vapi.std.errors.invalid_request", Arrays.asList(MessageFactory.getMessage("vapi.bindings.method.invalid.input.type")));
   }

   private ErrorValue validateInput(StructValue input) {
      try {
         ValidatorUtil.validate(this.inputType, input, this.id);
         return null;
      } catch (CoreException var3) {
         logger.debug((String)"Validation failed in method {}", (Object)this.id, (Object)var3);
         return StandardDataFactory.createErrorValueForMessages("com.vmware.vapi.std.errors.invalid_argument", var3.getExceptionMessages());
      }
   }

   private ErrorValue checkForUnknownFields(StructValue inStruct, StructDefinition inDef) {
      assert inStruct != null;

      ApiMethodSkeleton.CheckForUnknownFieldsVisitor checkVisitor = new ApiMethodSkeleton.CheckForUnknownFieldsVisitor(inStruct);
      inDef.accept(checkVisitor);
      return checkVisitor.getErrorValue();
   }

   private ErrorValue convertToErrorValue(TypeConverter converter, RuntimeException ex) {
      ErrorType type = (ErrorType)this.errorClass2Type.get(ex.getClass());
      if (type != null) {
         logger.debug((String)"Method implementation threw a VMODL2 error", (Throwable)ex);
         return (ErrorValue)converter.convertToVapi(ex, type);
      } else {
         if (ex instanceof ApiError) {
             ApiError msgArg = (ApiError)ex;
            StructValue structValue = msgArg._getDataValue();
            String structName = structValue.getName();
            if ("com.vmware.vapi.std.errors.operation_not_found".equals(structName) || "com.vmware.vapi.std.errors.unexpected_input".equals(structName)) {
               logger.debug((String)"Method implementation threw a VMODL2 error", (Throwable)ex);
               return (ErrorValue)structValue;
            }
         }

         logger.warn((String)"Implementation method reported unexpected exception: {}", (Object)ex.getClass().getCanonicalName(), (Object)ex);
         String msgArg;
         if (ex instanceof ApiError) {
            msgArg = ex.getClass().getName();
         } else {
            msgArg = String.valueOf(ex.getMessage());
         }

         List<Message> msgs = new ArrayList();
         msgs.add(MessageFactory.getMessage("vapi.bindings.method.impl.unexpected", msgArg));
         if (ex instanceof StaticStructure) {
            msgs.addAll(StandardDataFactory.getMessagesFromErrorValue(((StaticStructure)ex)._getDataValue()));
         }

         return buildInternalServerErrorValue(msgs);
      }
   }

   private static ErrorValue buildInternalServerErrorValue(List<Message> messages) {
      return StandardDataFactory.createErrorValueForMessages("com.vmware.vapi.std.errors.internal_server_error", messages);
   }

   public abstract void doInvoke(InvocationContext var1, StructValue var2, AsyncHandle<MethodResult> var3);

   private static final class CheckForUnknownFieldsVisitor extends DeepDefinitionVisitor {
      private final DataValue dataValue;
      private ErrorValue error;

      CheckForUnknownFieldsVisitor(DataValue dataValue) {
         this.dataValue = dataValue;
      }

      public void visit(StructDefinition def) {
         assert this.dataValue != null && (this.dataValue.getType() == DataType.STRUCTURE || this.dataValue.getType() == DataType.ERROR);

         StructValue value = (StructValue)this.dataValue;
         Set<String> unexpected = this.findUnknownSetOptionalFields(def, value);
         if (!unexpected.isEmpty()) {
            this.error = StandardDataFactory.createErrorValueForMessages("com.vmware.vapi.std.errors.unexpected_input", Arrays.asList(MessageFactory.getMessage("vapi.data.structure.field.unexpected", unexpected.toString(), value.getName())));
         } else {
            Iterator i$ = def.getFieldNames().iterator();

            do {
               if (!i$.hasNext()) {
                  return;
               }

               String fieldName = (String)i$.next();
               DataDefinition fieldDef = def.getField(fieldName);
               ApiMethodSkeleton.CheckForUnknownFieldsVisitor checkVisitor = new ApiMethodSkeleton.CheckForUnknownFieldsVisitor(value.getField(fieldName));
               fieldDef.accept(checkVisitor);
               this.error = checkVisitor.getErrorValue();
            } while(this.error == null);

         }
      }

      public void visit(OptionalDefinition def) {
         assert this.dataValue != null && this.dataValue.getType() == DataType.OPTIONAL;

         OptionalValue value = (OptionalValue)this.dataValue;
         if (value.isSet()) {
            ApiMethodSkeleton.CheckForUnknownFieldsVisitor checkVisitor = new ApiMethodSkeleton.CheckForUnknownFieldsVisitor(value.getValue());
            def.getElementType().accept(checkVisitor);
            this.error = checkVisitor.getErrorValue();
         }

      }

      public void visit(ListDefinition fieldDef) {
         assert this.dataValue != null && this.dataValue.getType() == DataType.LIST;

         ListValue value = (ListValue)this.dataValue;
         Iterator i$ = value.iterator();

         do {
            if (!i$.hasNext()) {
               return;
            }

            DataValue elemValue = (DataValue)i$.next();
            ApiMethodSkeleton.CheckForUnknownFieldsVisitor checkVisitor = new ApiMethodSkeleton.CheckForUnknownFieldsVisitor(elemValue);
            fieldDef.getElementType().accept(checkVisitor);
            this.error = checkVisitor.getErrorValue();
         } while(this.error == null);

      }

      private ErrorValue getErrorValue() {
         return this.error;
      }

      private Set<String> findUnknownSetOptionalFields(StructDefinition def, StructValue value) {
         Set<String> unexpected = new HashSet();
         Iterator i$ = value.getFieldNames().iterator();

         while(true) {
            String fieldName;
            DataValue fieldValue;
            do {
               do {
                  if (!i$.hasNext()) {
                     return unexpected;
                  }

                  fieldName = (String)i$.next();
               } while(def.hasField(fieldName));

               fieldValue = value.getField(fieldName);
            } while(fieldValue instanceof OptionalValue && !((OptionalValue)fieldValue).isSet());

            unexpected.add(fieldName);
         }
      }
   }

   private static final class ValidatingAsyncHandle extends AsyncHandle<MethodResult> {
      private final AsyncHandle<MethodResult> decoratedHandle;
      private final Type resultType;
      private final MethodIdentifier methodId;

      public ValidatingAsyncHandle(AsyncHandle<MethodResult> decoratedHandle, Type outputType, MethodIdentifier methodId) {
         Validate.notNull(decoratedHandle);
         Validate.notNull(outputType);
         Validate.notNull(methodId);
         this.decoratedHandle = decoratedHandle;
         this.resultType = outputType;
         this.methodId = methodId;
      }

      public void updateProgress(DataValue progress) {
         this.decoratedHandle.updateProgress(progress);
      }

      public void setResult(MethodResult result) {
         ErrorValue error = null;

         try {
            if (result.success()) {
               DataValue output = result.getOutput();
               ValidatorUtil.validate(this.resultType, output, this.methodId);
            }
         } catch (ConstraintValidationException var4) {
            ApiMethodSkeleton.logger.debug((String)"Method {} returned value which does not comply with the declared result type", (Object)this.methodId, (Object)var4);
            error = StandardDataFactory.createErrorValueForMessages("com.vmware.vapi.std.errors.internal_server_error", var4.getExceptionMessages());
         }

         if (error == null) {
            this.decoratedHandle.setResult(result);
         } else {
            this.decoratedHandle.setResult(MethodResult.newErrorResult(error));
         }

      }

      public void setError(RuntimeException error) {
         this.decoratedHandle.setError(error);
      }
   }
}
