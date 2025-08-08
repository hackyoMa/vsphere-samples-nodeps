package com.vmware.appliance.networking.dns;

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

public class DomainsStub extends Stub implements Domains {
   public DomainsStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.appliance.networking.dns.domains"), config);
   }

   public DomainsStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public void add(String domain) {
      this.add(domain, (InvocationConfig)null);
   }

   public void add(String domain, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(DomainsDefinitions.__addInput, this.converter);
      strBuilder.addStructField("domain", domain);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "add"), strBuilder, DomainsDefinitions.__addInput, DomainsDefinitions.__addOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
   }

   public void add(String domain, AsyncCallback<Void> asyncCallback) {
      this.add(domain, asyncCallback, (InvocationConfig)null);
   }

   public void add(String domain, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(DomainsDefinitions.__addInput, this.converter);
      strBuilder.addStructField("domain", domain);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "add"), strBuilder, DomainsDefinitions.__addInput, DomainsDefinitions.__addOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public void set(List<String> domains) {
      this.set(domains, (InvocationConfig)null);
   }

   public void set(List<String> domains, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(DomainsDefinitions.__setInput, this.converter);
      strBuilder.addStructField("domains", domains);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "set"), strBuilder, DomainsDefinitions.__setInput, DomainsDefinitions.__setOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
   }

   public void set(List<String> domains, AsyncCallback<Void> asyncCallback) {
      this.set(domains, asyncCallback, (InvocationConfig)null);
   }

   public void set(List<String> domains, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(DomainsDefinitions.__setInput, this.converter);
      strBuilder.addStructField("domains", domains);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "set"), strBuilder, DomainsDefinitions.__setInput, DomainsDefinitions.__setOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public List<String> list() {
      return this.list((InvocationConfig)null);
   }

   public List<String> list(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(DomainsDefinitions.__listInput, this.converter);
      List<String> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, DomainsDefinitions.__listInput, DomainsDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void list(AsyncCallback<List<String>> asyncCallback) {
      this.list(asyncCallback, (InvocationConfig)null);
   }

   public void list(AsyncCallback<List<String>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(DomainsDefinitions.__listInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, DomainsDefinitions.__listInput, DomainsDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }
}
