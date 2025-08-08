package com.vmware.vapi.metadata.authentication;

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
import java.util.Collection;
import java.util.List;

public class ComponentStub extends Stub implements Component {
   public ComponentStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vapi.metadata.authentication.component"), config);
   }

   public ComponentStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public List<String> list() {
      return this.list((InvocationConfig)null);
   }

   public List<String> list(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ComponentDefinitions.__listInput, this.converter);
      List<String> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, ComponentDefinitions.__listInput, ComponentDefinitions.__listOutput, (Collection)null, invocationConfig);
      return result;
   }

   public void list(AsyncCallback<List<String>> asyncCallback) {
      this.list(asyncCallback, (InvocationConfig)null);
   }

   public void list(AsyncCallback<List<String>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ComponentDefinitions.__listInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, ComponentDefinitions.__listInput, ComponentDefinitions.__listOutput, (Collection)null, invocationConfig, asyncCallback);
   }

   public ComponentData get(String componentId) {
      return this.get(componentId, (InvocationConfig)null);
   }

   public ComponentData get(String componentId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ComponentDefinitions.__getInput, this.converter);
      strBuilder.addStructField("component_id", componentId);
      ComponentData result = null;
      result = (ComponentData)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, ComponentDefinitions.__getInput, ComponentDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig);
      return result;
   }

   public void get(String componentId, AsyncCallback<ComponentData> asyncCallback) {
      this.get(componentId, asyncCallback, (InvocationConfig)null);
   }

   public void get(String componentId, AsyncCallback<ComponentData> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ComponentDefinitions.__getInput, this.converter);
      strBuilder.addStructField("component_id", componentId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, ComponentDefinitions.__getInput, ComponentDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig, asyncCallback);
   }

   public String fingerprint(String componentId) {
      return this.fingerprint(componentId, (InvocationConfig)null);
   }

   public String fingerprint(String componentId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ComponentDefinitions.__fingerprintInput, this.converter);
      strBuilder.addStructField("component_id", componentId);
      String result = null;
      result = (String)this.invokeMethod(new MethodIdentifier(this.ifaceId, "fingerprint"), strBuilder, ComponentDefinitions.__fingerprintInput, ComponentDefinitions.__fingerprintOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig);
      return result;
   }

   public void fingerprint(String componentId, AsyncCallback<String> asyncCallback) {
      this.fingerprint(componentId, asyncCallback, (InvocationConfig)null);
   }

   public void fingerprint(String componentId, AsyncCallback<String> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ComponentDefinitions.__fingerprintInput, this.converter);
      strBuilder.addStructField("component_id", componentId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "fingerprint"), strBuilder, ComponentDefinitions.__fingerprintInput, ComponentDefinitions.__fingerprintOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig, asyncCallback);
   }
}
