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

public class ServersStub extends Stub implements Servers {
   public ServersStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.appliance.networking.dns.servers"), config);
   }

   public ServersStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public ServersTypes.TestStatusInfo test(List<String> servers) {
      return this.test(servers, (InvocationConfig)null);
   }

   public ServersTypes.TestStatusInfo test(List<String> servers, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ServersDefinitions.__testInput, this.converter);
      strBuilder.addStructField("servers", servers);
      ServersTypes.TestStatusInfo result = null;
      result = (ServersTypes.TestStatusInfo)this.invokeMethod(new MethodIdentifier(this.ifaceId, "test"), strBuilder, ServersDefinitions.__testInput, ServersDefinitions.__testOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void test(List<String> servers, AsyncCallback<ServersTypes.TestStatusInfo> asyncCallback) {
      this.test(servers, asyncCallback, (InvocationConfig)null);
   }

   public void test(List<String> servers, AsyncCallback<ServersTypes.TestStatusInfo> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ServersDefinitions.__testInput, this.converter);
      strBuilder.addStructField("servers", servers);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "test"), strBuilder, ServersDefinitions.__testInput, ServersDefinitions.__testOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public void add(String server) {
      this.add(server, (InvocationConfig)null);
   }

   public void add(String server, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ServersDefinitions.__addInput, this.converter);
      strBuilder.addStructField("server", server);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "add"), strBuilder, ServersDefinitions.__addInput, ServersDefinitions.__addOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
   }

   public void add(String server, AsyncCallback<Void> asyncCallback) {
      this.add(server, asyncCallback, (InvocationConfig)null);
   }

   public void add(String server, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ServersDefinitions.__addInput, this.converter);
      strBuilder.addStructField("server", server);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "add"), strBuilder, ServersDefinitions.__addInput, ServersDefinitions.__addOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public void set(ServersTypes.DNSServerConfig config) {
      this.set(config, (InvocationConfig)null);
   }

   public void set(ServersTypes.DNSServerConfig config, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ServersDefinitions.__setInput, this.converter);
      strBuilder.addStructField("config", config);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "set"), strBuilder, ServersDefinitions.__setInput, ServersDefinitions.__setOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
   }

   public void set(ServersTypes.DNSServerConfig config, AsyncCallback<Void> asyncCallback) {
      this.set(config, asyncCallback, (InvocationConfig)null);
   }

   public void set(ServersTypes.DNSServerConfig config, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ServersDefinitions.__setInput, this.converter);
      strBuilder.addStructField("config", config);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "set"), strBuilder, ServersDefinitions.__setInput, ServersDefinitions.__setOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public ServersTypes.DNSServerConfig get() {
      return this.get((InvocationConfig)null);
   }

   public ServersTypes.DNSServerConfig get(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ServersDefinitions.__getInput, this.converter);
      ServersTypes.DNSServerConfig result = null;
      result = (ServersTypes.DNSServerConfig)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, ServersDefinitions.__getInput, ServersDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void get(AsyncCallback<ServersTypes.DNSServerConfig> asyncCallback) {
      this.get(asyncCallback, (InvocationConfig)null);
   }

   public void get(AsyncCallback<ServersTypes.DNSServerConfig> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ServersDefinitions.__getInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, ServersDefinitions.__getInput, ServersDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }
}
