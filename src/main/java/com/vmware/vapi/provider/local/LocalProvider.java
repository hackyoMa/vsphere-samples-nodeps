package com.vmware.vapi.provider.local;

import com.vmware.vapi.CoreException;
import com.vmware.vapi.ErrorValueFactory;
import com.vmware.vapi.Message;
import com.vmware.vapi.MessageFactory;
import com.vmware.vapi.bindings.server.InvocationContext;
import com.vmware.vapi.bindings.server.impl.InvocationContextImpl;
import com.vmware.vapi.core.ApiProvider;
import com.vmware.vapi.core.AsyncHandle;
import com.vmware.vapi.core.ExecutionContext;
import com.vmware.vapi.core.InterfaceDefinition;
import com.vmware.vapi.core.InterfaceIdentifier;
import com.vmware.vapi.core.MethodDefinition;
import com.vmware.vapi.core.MethodIdentifier;
import com.vmware.vapi.core.MethodResult;
import com.vmware.vapi.core.ProviderDefinition;
import com.vmware.vapi.data.ConstraintValidationException;
import com.vmware.vapi.data.DataDefinition;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.ErrorDefinition;
import com.vmware.vapi.data.ErrorValue;
import com.vmware.vapi.data.StringDefinition;
import com.vmware.vapi.diagnostics.LogDiagnosticUtil;
import com.vmware.vapi.diagnostics.LogDiagnosticsConfigurator;
import com.vmware.vapi.diagnostics.Slf4jMDCLogConfigurator;
import com.vmware.vapi.internal.diagnostics.DiagnosticsKey;
import com.vmware.vapi.internal.provider.introspection.OperationIntrospectionService;
import com.vmware.vapi.internal.provider.introspection.ProviderIntrospectionService;
import com.vmware.vapi.internal.provider.introspection.ServiceIntrospectionService;
import com.vmware.vapi.internal.util.TaskUtil;
import com.vmware.vapi.internal.util.async.StrictAsyncHandle;
import com.vmware.vapi.provider.ApiInterface;
import com.vmware.vapi.provider.introspection.SyncApiIntrospection;
import com.vmware.vapi.std.StandardDataFactory;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.apache.commons.codec.binary.Hex;
import org.apache.commons.lang.Validate;
import org.apache.commons.lang.time.StopWatch;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LocalProvider implements ApiProvider, SyncApiIntrospection {
   public static final String LOCAL_PROVIDER_DEFAULT_NAME = "LocalProvider";
   private static final Logger logger = LoggerFactory.getLogger(LocalProvider.class);
   private static final String INVOKE_METHOD_COUNTER = "invokeMethodCounter";
   private static final String INVOKE_METHOD_TIME = "invokeMethodTime";
   private final LogDiagnosticsConfigurator logDiag;
   static final Set<ErrorDefinition> LOCAL_PROVIDER_ERROR_DEFS = Collections.unmodifiableSet(new HashSet(Arrays.asList(StandardDataFactory.createStandardErrorDefinition("com.vmware.vapi.std.errors.internal_server_error"), StandardDataFactory.createStandardErrorDefinition("com.vmware.vapi.std.errors.invalid_argument"), StandardDataFactory.createStandardErrorDefinition("com.vmware.vapi.std.errors.operation_not_found"))));
   private final ConcurrentMap<InterfaceIdentifier, ApiInterface> interfaces;
   private final String name;

   public LocalProvider(String name) {
      this(name, Collections.emptyList());
   }

   public LocalProvider(String name, List<ApiInterface> ifaces) {
      this(name, ifaces, true);
   }

   public LocalProvider(String name, List<ApiInterface> ifaces, boolean deployIntrospectionServices) {
      this.logDiag = new Slf4jMDCLogConfigurator();
      this.interfaces = new ConcurrentHashMap();
      if (name != null && !name.trim().isEmpty()) {
         this.name = name.trim();
      } else {
         this.name = "LocalProvider";
      }

      new DiagnosticsKey("LocalProvider", new String[]{"invokeMethodCounter", "invokeMethodTime"});
      if (deployIntrospectionServices) {
         this.addInterface(new ProviderIntrospectionService(this));
         this.addInterface(new ServiceIntrospectionService(this));
         this.addInterface(new OperationIntrospectionService(this));
      }

      if (ifaces != null) {
         Iterator i$ = ifaces.iterator();

         while(i$.hasNext()) {
            ApiInterface i = (ApiInterface)i$.next();
            this.addInterface(i);
         }
      }

   }

   public void addInterface(ApiInterface iface) {
      Validate.notNull(iface);
      InterfaceIdentifier id = iface.getIdentifier();
      ApiInterface duplicate = (ApiInterface)this.interfaces.putIfAbsent(id, iface);
      if (duplicate != null) {
         throw new IllegalArgumentException("Duplicate interface for id: " + id.getName());
      } else {
         logger.info("Registered the interface identifier " + id.toString());
      }
   }

   public void addInterfaces(List<ApiInterface> ifaces) {
      Validate.notNull(ifaces);
      Iterator i$ = ifaces.iterator();

      while(i$.hasNext()) {
         ApiInterface i = (ApiInterface)i$.next();
         this.addInterface(i);
      }

   }

   public ProviderDefinition getDefinition(ExecutionContext ctx) {
      return new ProviderDefinition(this.name, this.computeCheckSum());
   }

   private String computeCheckSum() {
      try {
         MessageDigest md = MessageDigest.getInstance("MD5");
         Iterator i$ = this.interfaces.values().iterator();

         while(i$.hasNext()) {
            ApiInterface iface = (ApiInterface)i$.next();
            md.update(iface.getIdentifier().getName().getBytes("UTF-8"));
            Iterator j$ = iface.getDefinition().getMethodIdentifiers().iterator();

            while(j$.hasNext()) {
               MethodIdentifier methodId = (MethodIdentifier)j$.next();
               MethodDefinition methodDef = iface.getMethodDefinition(methodId);
               md.update(methodDef.toString().getBytes("UTF-8"));
            }
         }

         return Hex.encodeHexString(md.digest());
      } catch (UnsupportedEncodingException var7) {
         logger.error((String)"Unable to get UTF-8 bytes for data for checksum", (Throwable)var7);
         return "";
      } catch (NoSuchAlgorithmException var8) {
         logger.error((String)"Unable to load algorithm to compute provider checksum", (Throwable)var8);
         return "";
      }
   }

   public Set<InterfaceIdentifier> getInterfaceIdentifiers(ExecutionContext ctx) {
      LinkedHashSet<InterfaceIdentifier> ids = new LinkedHashSet();
      Iterator i$ = this.interfaces.values().iterator();

      while(i$.hasNext()) {
         ApiInterface i = (ApiInterface)i$.next();
         ids.add(i.getIdentifier());
      }

      return ids;
   }

   public InterfaceDefinition getInterface(ExecutionContext ctx, InterfaceIdentifier iface) {
      if (iface == null) {
         return null;
      } else {
         ApiInterface service = (ApiInterface)this.interfaces.get(iface);
         return service != null ? service.getDefinition() : null;
      }
   }

   public MethodDefinition getMethod(ExecutionContext ctx, MethodIdentifier methodId) {
      if (methodId == null) {
         return null;
      } else {
         ApiInterface iface = (ApiInterface)this.interfaces.get(methodId.getInterfaceIdentifier());
         if (iface == null) {
            return null;
         } else {
            MethodDefinition methodDef = iface.getMethodDefinition(methodId);
            if (methodDef == null) {
               return null;
            } else {
               Set<ErrorDefinition> augmentedErrors = new HashSet(methodDef.getErrorDefinitions());
               augmentedErrors.addAll(LOCAL_PROVIDER_ERROR_DEFS);
               return new MethodDefinition(methodDef.getIdentifier(), methodDef.getInputDefinition(), methodDef.getOutputDefinition(), augmentedErrors);
            }
         }
      }
   }

   public void invoke(String serviceId, String operationId, DataValue input, ExecutionContext ctx, AsyncHandle<MethodResult> asyncHandle) {
      try {
         this.logDiag.configureContext(LogDiagnosticUtil.getDiagnosticContext(ctx));
         this.invokeMethodInt(serviceId, operationId, input, ctx, asyncHandle);
      } catch (Exception var14) {
         MethodResult errorResult = invokeMethodError(serviceId, operationId, var14);

         try {
            asyncHandle.setResult(errorResult);
         } catch (IllegalStateException var13) {
            logger.error((String)String.format("Operation '{}' from Service '{}'  threw an exception after completing the invocation", operationId, serviceId), (Throwable)var14);
         }
      } finally {
         this.logDiag.cleanUpContext(LogDiagnosticUtil.getDiagnosticKeys());
      }

   }

   private static MethodResult invokeMethodError(String serviceId, String operationId, Exception e) {
      if (e instanceof ConstraintValidationException) {
         ConstraintValidationException cve = (ConstraintValidationException)e;
         logger.error((String)"Validation error", (Throwable)cve);
         return MethodResult.newErrorResult(StandardDataFactory.createErrorValueForMessages("com.vmware.vapi.std.errors.invalid_argument", cve.getExceptionMessages()));
      } else if (e instanceof CoreException) {
         CoreException ex = (CoreException)e;
         logger.error((String)"invokeMethod error:", (Throwable)ex);
         return MethodResult.newErrorResult(StandardDataFactory.createErrorValueForMessages("com.vmware.vapi.std.errors.internal_server_error", ex.getExceptionMessages()));
      } else {
         logger.warn((String)"invokeMethod error:", (Throwable)e);
         Message message = MessageFactory.getMessage("vapi.provider.local.invoke.exception", operationId, serviceId);
         return MethodResult.newErrorResult(StandardDataFactory.createErrorValueForMessages("com.vmware.vapi.std.errors.internal_server_error", Arrays.asList(message)));
      }
   }

   private void invokeMethodInt(String serviceId, String operationId, DataValue input, ExecutionContext ctx, AsyncHandle<MethodResult> asyncHandle) {
      StopWatch invokeMethodTimer = new StopWatch();
      invokeMethodTimer.start();
      if (ctx == null) {
         asyncHandle.setResult(buildMethodResultForError("com.vmware.vapi.std.errors.internal_server_error", "vapi.provider.local.invoke.missing.execution.context"));
         invokeMethodTimer.stop();
      } else if (serviceId == null) {
         asyncHandle.setResult(buildMethodResultForError("com.vmware.vapi.std.errors.internal_server_error", "vapi.provider.local.invoke.missing.serviceId"));
         invokeMethodTimer.stop();
      } else if (operationId == null) {
         asyncHandle.setResult(buildMethodResultForError("com.vmware.vapi.std.errors.internal_server_error", "vapi.provider.local.invoke.missing.operationId"));
         invokeMethodTimer.stop();
      } else if (input == null) {
         asyncHandle.setResult(buildMethodResultForError("com.vmware.vapi.std.errors.internal_server_error", "vapi.provider.local.invoke.missing.input.value", serviceId, operationId));
         invokeMethodTimer.stop();
      } else {
         ApiInterface iface = (ApiInterface)this.interfaces.get(new InterfaceIdentifier(serviceId));
         if (iface == null) {
            asyncHandle.setResult(buildMethodResultForError("com.vmware.vapi.std.errors.operation_not_found", "vapi.method.input.invalid.interface", serviceId));
            invokeMethodTimer.stop();
         } else {
            MethodIdentifier methodId = new MethodIdentifier(iface.getIdentifier(), operationId);
            MethodDefinition methodDef = iface.getMethodDefinition(methodId);
            if (methodDef == null) {
               asyncHandle.setResult(buildMethodResultForError("com.vmware.vapi.std.errors.operation_not_found", "vapi.method.input.invalid.method", operationId, serviceId));
               invokeMethodTimer.stop();
            } else {
               logger.debug((String)"call to invoke() for service '{}', operation '{}'", (Object)serviceId, (Object)operationId);
               InvocationContextImpl invocationContext;
               if (TaskUtil.isTaskInvocation(operationId)) {
                  invocationContext = new InvocationContextImpl(ctx, true);
               } else {
                  invocationContext = new InvocationContextImpl(ctx);
               }

               ErrorValue valError = this.validateMethodInput(methodDef, input, invocationContext);
               if (valError != null) {
                  if (logger.isErrorEnabled()) {
                     logger.error(String.format("Will not invoke method %s because the input is invalid", methodId));
                  }

                  asyncHandle.setResult(MethodResult.newErrorResult(valError));
                  invokeMethodTimer.stop();
               } else {
                  AsyncHandle<MethodResult> cb = new LocalProvider.AsyncHandleAdapter(methodDef, invocationContext, asyncHandle, invokeMethodTimer);
                  iface.invoke(ctx, methodId, input, new StrictAsyncHandle(cb));
               }
            }
         }
      }
   }

   private ErrorValue validateMethodInput(MethodDefinition method, DataValue input, InvocationContext ctx) {
      DataDefinition inputType = method.getInputDefinition();
      if (inputType == null) {
         throw new CoreException("vapi.provider.local.invokemethod.missing.input.def", new String[]{method.getIdentifier().toString()});
      } else {
         inputType.completeValue(input);
         List<Message> inputErrors = inputType.validate(input);
         if (!inputErrors.isEmpty()) {
            if (logger.isErrorEnabled()) {
               logger.error(String.format("Validation failed for input value of method %s: %s", method.getIdentifier(), inputErrors));
            }

            List<Message> allMsgs = new LinkedList();
            allMsgs.add(MessageFactory.getMessage("vapi.invoke.input.invalid", method.getIdentifier().toString()));
            allMsgs.addAll(inputErrors);
            return StandardDataFactory.createErrorValueForMessages((String)"com.vmware.vapi.std.errors.invalid_argument", allMsgs);
         } else {
            return null;
         }
      }
   }

   private ErrorValue validateMethodResult(MethodDefinition method, MethodResult result, InvocationContext ctx) {
      if (result == null) {
         throw new CoreException("vapi.provider.local.invokemethod.missing.result", new String[]{method.getIdentifier().toString()});
      } else {
         return result.success() ? this.validateMethodOutput(method, result.getOutput(), ctx) : this.validateMethodError(method, result);
      }
   }

   private ErrorValue validateMethodOutput(MethodDefinition method, DataValue output, InvocationContext ctx) {
      Object outputType;
      if (TaskUtil.isTaskInvocation(ctx) && MethodDefinition.TaskSupport.NONE != method.getTaskSupport()) {
         outputType = StringDefinition.getInstance();
      } else {
         outputType = method.getOutputDefinition();
      }

      return this.validateMethodOutput(method, output, (DataDefinition)outputType);
   }

   private ErrorValue validateMethodOutput(MethodDefinition method, DataValue output, DataDefinition outputType) {
      if (outputType == null) {
         throw new CoreException("vapi.provider.local.invokemethod.missing.output.def", new String[]{method.getIdentifier().toString()});
      } else {
         List<Message> outputErrors = outputType.validate(output);
         if (!outputErrors.isEmpty()) {
            if (logger.isErrorEnabled()) {
               logger.error(String.format("Method %s returned invalid output: %s", method.getIdentifier(), outputErrors));
            }

            List<Message> allMsgs = new LinkedList();
            allMsgs.add(MessageFactory.getMessage("vapi.provider.local.invokemethod.output.invalid", method.getIdentifier().toString()));
            allMsgs.addAll(outputErrors);
            return StandardDataFactory.createErrorValueForMessages((String)"com.vmware.vapi.std.errors.internal_server_error", allMsgs);
         } else {
            return null;
         }
      }
   }

   private ErrorValue validateMethodError(MethodDefinition method, MethodResult result) {
      ErrorValue error = result.getError();
      ErrorDefinition errorDef = method.getErrorDefinition(error.getName());
      if (errorDef == null) {
         if (logger.isErrorEnabled()) {
            logger.error(String.format("Undeclared error %s reported from method %s", error.getName(), method.getIdentifier()));
         }

         Message newMessage = MessageFactory.getMessage("vapi.provider.local.invokemethod.errors.undeclared", error.getName(), method.getIdentifier().toString());
         List<Message> msgs = StandardDataFactory.getMessagesFromErrorValue(error);
         List<Message> allMessages = new ArrayList(msgs.size() + 1);
         allMessages.add(newMessage);
         allMessages.addAll(msgs);
         return StandardDataFactory.createErrorValueForMessages((String)"com.vmware.vapi.std.errors.internal_server_error", allMessages);
      } else {
         List<Message> validationProblems = errorDef.validate(error);
         if (validationProblems.size() > 0) {
            if (logger.isErrorEnabled()) {
               logger.error(String.format("Invalid error %s reported from method %s: %s", error, method.getIdentifier(), validationProblems));
            }

            Message newMessage = MessageFactory.getMessage("vapi.provider.local.invokemethod.errors.invalid", error.getName(), method.getIdentifier().toString());
            List<Message> msgs = StandardDataFactory.getMessagesFromErrorValue(error);
            List<Message> allMessages = new ArrayList(msgs.size() + validationProblems.size() + 1);
            allMessages.add(newMessage);
            allMessages.addAll(validationProblems);
            allMessages.addAll(msgs);
            return StandardDataFactory.createErrorValueForMessages((String)"com.vmware.vapi.std.errors.internal_server_error", allMessages);
         } else {
            return null;
         }
      }
   }

   private static MethodResult buildMethodResultForError(String errorName, String msgId, String... msgArgs) {
      return MethodResult.newErrorResult(ErrorValueFactory.buildErrorValue(errorName, msgId, msgArgs));
   }

   private class AsyncHandleAdapter extends AsyncHandle<MethodResult> {
      protected final MethodDefinition methodDef;
      protected final InvocationContext ctx;
      protected final AsyncHandle asyncHandle;
      protected final StopWatch invokeMethodTimer;
      protected final MethodIdentifier methodId;
      protected final String serviceId;
      protected final String operationId;

      public AsyncHandleAdapter(MethodDefinition methodDef, InvocationContext ctx, AsyncHandle<MethodResult> asyncHandle, StopWatch invokeMethodTimer) {
         this.methodDef = methodDef;
         this.asyncHandle = asyncHandle;
         this.ctx = ctx;
         this.invokeMethodTimer = invokeMethodTimer;
         this.methodId = methodDef.getIdentifier();
         this.serviceId = this.methodId.getInterfaceIdentifier().getName();
         this.operationId = this.methodId.getName();
      }

      public void updateProgress(DataValue progress) {
         this.asyncHandle.updateProgress(progress);
      }

      public void setResult(MethodResult result) {
         ErrorValue valError;
         try {
            valError = LocalProvider.this.validateMethodResult(this.methodDef, result, this.ctx);
         } catch (RuntimeException var4) {
            this.asyncHandle.setResult(LocalProvider.invokeMethodError(this.serviceId, this.operationId, var4));
            this.invokeMethodTimer.stop();
            return;
         }

         if (valError != null) {
            this.asyncHandle.setResult(MethodResult.newErrorResult(valError));
         } else {
            this.asyncHandle.setResult(result);
         }

         this.invokeMethodTimer.stop();
      }

      public void setError(RuntimeException error) {
         this.asyncHandle.setResult(LocalProvider.invokeMethodError(this.serviceId, this.operationId, error));
      }
   }
}
