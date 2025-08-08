package com.vmware.appliance.recovery.backup;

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
import java.util.List;

public class PartsStub extends Stub implements Parts {
   public PartsStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.appliance.recovery.backup.parts"), config);
   }

   public PartsStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public List<PartsTypes.Part> list() {
      return this.list((InvocationConfig)null);
   }

   public List<PartsTypes.Part> list(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PartsDefinitions.__listInput, this.converter);
      List<PartsTypes.Part> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, PartsDefinitions.__listInput, PartsDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void list(AsyncCallback<List<PartsTypes.Part>> asyncCallback) {
      this.list(asyncCallback, (InvocationConfig)null);
   }

   public void list(AsyncCallback<List<PartsTypes.Part>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PartsDefinitions.__listInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, PartsDefinitions.__listInput, PartsDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public long get(String id) {
      return this.get(id, (InvocationConfig)null);
   }

   public long get(String id, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PartsDefinitions.__getInput, this.converter);
      strBuilder.addStructField("id", id);
      Long result = null;
      result = (Long)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, PartsDefinitions.__getInput, PartsDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void get(String id, AsyncCallback<Long> asyncCallback) {
      this.get(id, asyncCallback, (InvocationConfig)null);
   }

   public void get(String id, AsyncCallback<Long> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PartsDefinitions.__getInput, this.converter);
      strBuilder.addStructField("id", id);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, PartsDefinitions.__getInput, PartsDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }
}
