package com.vmware.appliance.networking.interfaces;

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

public class Ipv4Stub extends Stub implements Ipv4 {
   public Ipv4Stub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.appliance.networking.interfaces.ipv4"), config);
   }

   public Ipv4Stub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public void set(String interfaceName, Ipv4Types.Config config) {
      this.set(interfaceName, config, (InvocationConfig)null);
   }

   public void set(String interfaceName, Ipv4Types.Config config, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(Ipv4Definitions.__setInput, this.converter);
      strBuilder.addStructField("interface_name", interfaceName);
      strBuilder.addStructField("config", config);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "set"), strBuilder, Ipv4Definitions.__setInput, Ipv4Definitions.__setOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.resourceBusy;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
   }

   public void set(String interfaceName, Ipv4Types.Config config, AsyncCallback<Void> asyncCallback) {
      this.set(interfaceName, config, asyncCallback, (InvocationConfig)null);
   }

   public void set(String interfaceName, Ipv4Types.Config config, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(Ipv4Definitions.__setInput, this.converter);
      strBuilder.addStructField("interface_name", interfaceName);
      strBuilder.addStructField("config", config);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "set"), strBuilder, Ipv4Definitions.__setInput, Ipv4Definitions.__setOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.resourceBusy;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public Ipv4Types.Info get(String interfaceName) {
      return this.get(interfaceName, (InvocationConfig)null);
   }

   public Ipv4Types.Info get(String interfaceName, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(Ipv4Definitions.__getInput, this.converter);
      strBuilder.addStructField("interface_name", interfaceName);
      Ipv4Types.Info result = null;
      result = (Ipv4Types.Info)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, Ipv4Definitions.__getInput, Ipv4Definitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void get(String interfaceName, AsyncCallback<Ipv4Types.Info> asyncCallback) {
      this.get(interfaceName, asyncCallback, (InvocationConfig)null);
   }

   public void get(String interfaceName, AsyncCallback<Ipv4Types.Info> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(Ipv4Definitions.__getInput, this.converter);
      strBuilder.addStructField("interface_name", interfaceName);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, Ipv4Definitions.__getInput, Ipv4Definitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }
}
