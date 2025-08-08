package com.vmware.cis;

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

public class SessionStub extends Stub implements Session {
   public SessionStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.cis.session"), config);
   }

   public SessionStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public char[] create() {
      return this.create((InvocationConfig)null);
   }

   public char[] create(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SessionDefinitions.__createInput, this.converter);
      char[] result = (char[])this.invokeMethod(new MethodIdentifier(this.ifaceId, "create"), strBuilder, SessionDefinitions.__createInput, SessionDefinitions.__createOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.serviceUnavailable;
         }
      }), invocationConfig);
      return result;
   }

   public void create(AsyncCallback<char[]> asyncCallback) {
      this.create(asyncCallback, (InvocationConfig)null);
   }

   public void create(AsyncCallback<char[]> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SessionDefinitions.__createInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "create"), strBuilder, SessionDefinitions.__createInput, SessionDefinitions.__createOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.serviceUnavailable;
         }
      }), invocationConfig, asyncCallback);
   }

   public void delete() {
      this.delete((InvocationConfig)null);
   }

   public void delete(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SessionDefinitions.__deleteInput, this.converter);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "delete"), strBuilder, SessionDefinitions.__deleteInput, SessionDefinitions.__deleteOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.serviceUnavailable;
         }
      }), invocationConfig);
   }

   public void delete(AsyncCallback<Void> asyncCallback) {
      this.delete(asyncCallback, (InvocationConfig)null);
   }

   public void delete(AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SessionDefinitions.__deleteInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "delete"), strBuilder, SessionDefinitions.__deleteInput, SessionDefinitions.__deleteOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.serviceUnavailable;
         }
      }), invocationConfig, asyncCallback);
   }

   public SessionTypes.Info get() {
      return this.get((InvocationConfig)null);
   }

   public SessionTypes.Info get(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SessionDefinitions.__getInput, this.converter);
      SessionTypes.Info result = null;
      result = (SessionTypes.Info)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, SessionDefinitions.__getInput, SessionDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.serviceUnavailable;
         }
      }), invocationConfig);
      return result;
   }

   public void get(AsyncCallback<SessionTypes.Info> asyncCallback) {
      this.get(asyncCallback, (InvocationConfig)null);
   }

   public void get(AsyncCallback<SessionTypes.Info> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SessionDefinitions.__getInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, SessionDefinitions.__getInput, SessionDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.serviceUnavailable;
         }
      }), invocationConfig, asyncCallback);
   }
}
