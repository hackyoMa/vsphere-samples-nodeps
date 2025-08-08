package com.vmware.vapi.internal.provider.introspection;

import com.vmware.vapi.client.exception.MessageProtocolException;
import com.vmware.vapi.core.ApiProvider;
import com.vmware.vapi.core.AsyncHandle;
import com.vmware.vapi.core.AsyncHandleSyncAdapter;
import com.vmware.vapi.core.ErrorValueException;
import com.vmware.vapi.core.ExecutionContext;
import com.vmware.vapi.core.InterfaceDefinition;
import com.vmware.vapi.core.InterfaceIdentifier;
import com.vmware.vapi.core.MethodDefinition;
import com.vmware.vapi.core.MethodIdentifier;
import com.vmware.vapi.core.MethodResult;
import com.vmware.vapi.core.ProviderDefinition;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.provider.introspection.ApiIntrospectionStub;
import java.util.Set;
import org.apache.commons.lang.Validate;

public final class ApiIntrospectionStubImpl implements ApiIntrospectionStub {
   private final ApiProvider provider;

   public ApiIntrospectionStubImpl(ApiProvider provider) {
      this.provider = provider;
   }

   private static ExecutionContext newCtx() {
      return new ExecutionContext();
   }

   public ProviderDefinition getDefinition() {
      return this.getDefinition(newCtx());
   }

   public Set<InterfaceIdentifier> getInterfaceIdentifiers() {
      return this.getInterfaceIdentifiers(newCtx());
   }

   public InterfaceDefinition getInterface(InterfaceIdentifier ifaceId) {
      return this.getInterface(newCtx(), ifaceId);
   }

   public MethodDefinition getMethod(MethodIdentifier methodId) {
      return this.getMethod(newCtx(), methodId);
   }

   public ProviderDefinition getDefinition(ExecutionContext ctx) {
      AsyncHandleSyncAdapter<ProviderDefinition> handle = new AsyncHandleSyncAdapter();
      this.getDefinition(ctx, handle);
      return (ProviderDefinition)handle.get();
   }

   public Set<InterfaceIdentifier> getInterfaceIdentifiers(ExecutionContext ctx) {
      AsyncHandleSyncAdapter<Set<InterfaceIdentifier>> handle = new AsyncHandleSyncAdapter();
      this.getInterfaceIdentifiers(ctx, handle);
      return (Set)handle.get();
   }

   public InterfaceDefinition getInterface(ExecutionContext ctx, InterfaceIdentifier ifaceId) {
      AsyncHandleSyncAdapter<InterfaceDefinition> handle = new AsyncHandleSyncAdapter();
      this.getInterface(ctx, ifaceId, handle);
      return (InterfaceDefinition)handle.get();
   }

   public MethodDefinition getMethod(ExecutionContext ctx, MethodIdentifier methodId) {
      AsyncHandleSyncAdapter<MethodDefinition> handle = new AsyncHandleSyncAdapter();
      this.getMethod(ctx, methodId, handle);
      return (MethodDefinition)handle.get();
   }

   public void getDefinition(ExecutionContext ctx, AsyncHandle<ProviderDefinition> asyncHandle) {
      Validate.notNull(ctx);
      Validate.notNull(asyncHandle);
      MethodIdentifier method = IntrospectionDataFactory.PROVIDER_GET_METHOD_ID;
      StructValue input = IntrospectionDataFactory.createMethodInput();
      AsyncHandle<MethodResult> cb = new ApiIntrospectionStubImpl.AsyncHandleImpl<ProviderDefinition>(asyncHandle) {
         protected ProviderDefinition convert(DataValue result) {
            return IntrospectionDataFactory.fromProviderInfo(result);
         }
      };
      this.provider.invoke(method.getInterfaceIdentifier().getName(), method.getName(), input, ctx, cb);
   }

   public void getInterfaceIdentifiers(ExecutionContext ctx, AsyncHandle<Set<InterfaceIdentifier>> asyncHandle) {
      Validate.notNull(ctx);
      Validate.notNull(asyncHandle);
      MethodIdentifier method = IntrospectionDataFactory.SERVICE_LIST_METHOD_ID;
      StructValue input = IntrospectionDataFactory.createMethodInput();
      AsyncHandle<MethodResult> cb = new ApiIntrospectionStubImpl.AsyncHandleImpl<Set<InterfaceIdentifier>>(asyncHandle) {
         protected Set<InterfaceIdentifier> convert(DataValue result) {
            return IntrospectionDataFactory.fromServiceIdList(result);
         }
      };
      this.provider.invoke(method.getInterfaceIdentifier().getName(), method.getName(), input, ctx, cb);
   }

   public void getInterface(ExecutionContext ctx, final InterfaceIdentifier ifaceId, AsyncHandle<InterfaceDefinition> asyncHandle) {
      Validate.notNull(ctx);
      Validate.notNull(ifaceId);
      Validate.notNull(asyncHandle);
      MethodIdentifier method = IntrospectionDataFactory.SERVICE_GET_METHOD_ID;
      StructValue input = IntrospectionDataFactory.createMethodInput();
      input.setField("id", ifaceId.getName());
      AsyncHandle<MethodResult> cb = new ApiIntrospectionStubImpl.AsyncHandleImpl<InterfaceDefinition>(asyncHandle) {
         protected InterfaceDefinition convert(DataValue result) {
            return IntrospectionDataFactory.fromServiceInfo(result, ifaceId);
         }

         public void setResult(MethodResult result) {
            if (!result.success() && "com.vmware.vapi.std.errors.not_found".equals(result.getError().getName())) {
               this.handle.setResult(null);
            } else {
               super.setResult(result);
            }

         }
      };
      this.provider.invoke(method.getInterfaceIdentifier().getName(), method.getName(), input, ctx, cb);
   }

   public void getMethod(ExecutionContext ctx, final MethodIdentifier methodId, AsyncHandle<MethodDefinition> asyncHandle) {
      Validate.notNull(ctx);
      Validate.notNull(methodId);
      Validate.notNull(asyncHandle);
      MethodIdentifier method = IntrospectionDataFactory.OPERATION_GET_METHOD_ID;
      StructValue input = IntrospectionDataFactory.createMethodInput();
      input.setField("service_id", methodId.getInterfaceIdentifier().getName());
      input.setField("operation_id", methodId.getName());
      AsyncHandle<MethodResult> cb = new ApiIntrospectionStubImpl.AsyncHandleImpl<MethodDefinition>(asyncHandle) {
         protected MethodDefinition convert(DataValue result) {
            return IntrospectionDataFactory.fromOperationInfo(result, methodId);
         }

         public void setResult(MethodResult result) {
            if (!result.success() && "com.vmware.vapi.std.errors.not_found".equals(result.getError().getName())) {
               this.handle.setResult(null);
            } else {
               super.setResult(result);
            }

         }
      };
      this.provider.invoke(method.getInterfaceIdentifier().getName(), method.getName(), input, ctx, cb);
   }

   private abstract static class AsyncHandleImpl<T> extends AsyncHandle<MethodResult> {
      protected final AsyncHandle<T> handle;

      public AsyncHandleImpl(AsyncHandle<T> handle) {
         this.handle = handle;
      }

      protected abstract T convert(DataValue var1);

      public void updateProgress(DataValue progress) {
         this.handle.updateProgress(progress);
      }

      public void setResult(MethodResult result) {
         if (result.success()) {
            try {
               this.handle.setResult(this.convert(result.getOutput()));
            } catch (RuntimeException var3) {
               this.handle.setError(new MessageProtocolException(var3));
            }
         } else {
            this.handle.setError(new ErrorValueException(result.getError()));
         }

      }

      public void setError(RuntimeException error) {
         this.handle.setError(error);
      }
   }
}
