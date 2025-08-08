package com.vmware.vcenter.hvc.management;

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
import java.util.Set;

public class AdministratorsStub extends Stub implements Administrators {
   public AdministratorsStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vcenter.hvc.management.administrators"), config);
   }

   public AdministratorsStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public void add(String groupName) {
      this.add(groupName, (InvocationConfig)null);
   }

   public void add(String groupName, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(AdministratorsDefinitions.__addInput, this.converter);
      strBuilder.addStructField("group_name", groupName);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "add"), strBuilder, AdministratorsDefinitions.__addInput, AdministratorsDefinitions.__addOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
   }

   public void add(String groupName, AsyncCallback<Void> asyncCallback) {
      this.add(groupName, asyncCallback, (InvocationConfig)null);
   }

   public void add(String groupName, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(AdministratorsDefinitions.__addInput, this.converter);
      strBuilder.addStructField("group_name", groupName);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "add"), strBuilder, AdministratorsDefinitions.__addInput, AdministratorsDefinitions.__addOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public void remove(String groupName) {
      this.remove(groupName, (InvocationConfig)null);
   }

   public void remove(String groupName, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(AdministratorsDefinitions.__removeInput, this.converter);
      strBuilder.addStructField("group_name", groupName);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "remove"), strBuilder, AdministratorsDefinitions.__removeInput, AdministratorsDefinitions.__removeOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
   }

   public void remove(String groupName, AsyncCallback<Void> asyncCallback) {
      this.remove(groupName, asyncCallback, (InvocationConfig)null);
   }

   public void remove(String groupName, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(AdministratorsDefinitions.__removeInput, this.converter);
      strBuilder.addStructField("group_name", groupName);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "remove"), strBuilder, AdministratorsDefinitions.__removeInput, AdministratorsDefinitions.__removeOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public Set<String> get() {
      return this.get((InvocationConfig)null);
   }

   public Set<String> get(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(AdministratorsDefinitions.__getInput, this.converter);
      Set<String> result = null;
      result = (Set)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, AdministratorsDefinitions.__getInput, AdministratorsDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void get(AsyncCallback<Set<String>> asyncCallback) {
      this.get(asyncCallback, (InvocationConfig)null);
   }

   public void get(AsyncCallback<Set<String>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(AdministratorsDefinitions.__getInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, AdministratorsDefinitions.__getInput, AdministratorsDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }
}
