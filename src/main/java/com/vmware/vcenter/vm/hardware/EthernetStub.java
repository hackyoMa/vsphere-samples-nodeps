package com.vmware.vcenter.vm.hardware;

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

public class EthernetStub extends Stub implements Ethernet {
   public EthernetStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vcenter.vm.hardware.ethernet"), config);
   }

   public EthernetStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public List<EthernetTypes.Summary> list(String vm) {
      return this.list(vm, (InvocationConfig)null);
   }

   public List<EthernetTypes.Summary> list(String vm, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(EthernetDefinitions.__listInput, this.converter);
      strBuilder.addStructField("vm", vm);
      List<EthernetTypes.Summary> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, EthernetDefinitions.__listInput, EthernetDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.resourceInaccessible;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.serviceUnavailable;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig);
      return result;
   }

   public void list(String vm, AsyncCallback<List<EthernetTypes.Summary>> asyncCallback) {
      this.list(vm, asyncCallback, (InvocationConfig)null);
   }

   public void list(String vm, AsyncCallback<List<EthernetTypes.Summary>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(EthernetDefinitions.__listInput, this.converter);
      strBuilder.addStructField("vm", vm);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, EthernetDefinitions.__listInput, EthernetDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.resourceInaccessible;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.serviceUnavailable;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig, asyncCallback);
   }

   public EthernetTypes.Info get(String vm, String nic) {
      return this.get(vm, nic, (InvocationConfig)null);
   }

   public EthernetTypes.Info get(String vm, String nic, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(EthernetDefinitions.__getInput, this.converter);
      strBuilder.addStructField("vm", vm);
      strBuilder.addStructField("nic", nic);
      EthernetTypes.Info result = null;
      result = (EthernetTypes.Info)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, EthernetDefinitions.__getInput, EthernetDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.resourceInaccessible;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.serviceUnavailable;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig);
      return result;
   }

   public void get(String vm, String nic, AsyncCallback<EthernetTypes.Info> asyncCallback) {
      this.get(vm, nic, asyncCallback, (InvocationConfig)null);
   }

   public void get(String vm, String nic, AsyncCallback<EthernetTypes.Info> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(EthernetDefinitions.__getInput, this.converter);
      strBuilder.addStructField("vm", vm);
      strBuilder.addStructField("nic", nic);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, EthernetDefinitions.__getInput, EthernetDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.resourceInaccessible;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.serviceUnavailable;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig, asyncCallback);
   }

   public String create(String vm, EthernetTypes.CreateSpec spec) {
      return this.create(vm, spec, (InvocationConfig)null);
   }

   public String create(String vm, EthernetTypes.CreateSpec spec, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(EthernetDefinitions.__createInput, this.converter);
      strBuilder.addStructField("vm", vm);
      strBuilder.addStructField("spec", spec);
      String result = null;
      result = (String)this.invokeMethod(new MethodIdentifier(this.ifaceId, "create"), strBuilder, EthernetDefinitions.__createInput, EthernetDefinitions.__createOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unableToAllocateResource;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.resourceBusy;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.resourceInaccessible;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.serviceUnavailable;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unsupported;
         }
      }), invocationConfig);
      return result;
   }

   public void create(String vm, EthernetTypes.CreateSpec spec, AsyncCallback<String> asyncCallback) {
      this.create(vm, spec, asyncCallback, (InvocationConfig)null);
   }

   public void create(String vm, EthernetTypes.CreateSpec spec, AsyncCallback<String> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(EthernetDefinitions.__createInput, this.converter);
      strBuilder.addStructField("vm", vm);
      strBuilder.addStructField("spec", spec);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "create"), strBuilder, EthernetDefinitions.__createInput, EthernetDefinitions.__createOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unableToAllocateResource;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.resourceBusy;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.resourceInaccessible;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.serviceUnavailable;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unsupported;
         }
      }), invocationConfig, asyncCallback);
   }

   public void update(String vm, String nic, EthernetTypes.UpdateSpec spec) {
      this.update(vm, nic, spec, (InvocationConfig)null);
   }

   public void update(String vm, String nic, EthernetTypes.UpdateSpec spec, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(EthernetDefinitions.__updateInput, this.converter);
      strBuilder.addStructField("vm", vm);
      strBuilder.addStructField("nic", nic);
      strBuilder.addStructField("spec", spec);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "update"), strBuilder, EthernetDefinitions.__updateInput, EthernetDefinitions.__updateOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.resourceBusy;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.resourceInaccessible;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.serviceUnavailable;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig);
   }

   public void update(String vm, String nic, EthernetTypes.UpdateSpec spec, AsyncCallback<Void> asyncCallback) {
      this.update(vm, nic, spec, asyncCallback, (InvocationConfig)null);
   }

   public void update(String vm, String nic, EthernetTypes.UpdateSpec spec, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(EthernetDefinitions.__updateInput, this.converter);
      strBuilder.addStructField("vm", vm);
      strBuilder.addStructField("nic", nic);
      strBuilder.addStructField("spec", spec);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "update"), strBuilder, EthernetDefinitions.__updateInput, EthernetDefinitions.__updateOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.resourceBusy;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.resourceInaccessible;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.serviceUnavailable;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig, asyncCallback);
   }

   public void delete(String vm, String nic) {
      this.delete(vm, nic, (InvocationConfig)null);
   }

   public void delete(String vm, String nic, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(EthernetDefinitions.__deleteInput, this.converter);
      strBuilder.addStructField("vm", vm);
      strBuilder.addStructField("nic", nic);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "delete"), strBuilder, EthernetDefinitions.__deleteInput, EthernetDefinitions.__deleteOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.resourceBusy;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.resourceInaccessible;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.serviceUnavailable;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig);
   }

   public void delete(String vm, String nic, AsyncCallback<Void> asyncCallback) {
      this.delete(vm, nic, asyncCallback, (InvocationConfig)null);
   }

   public void delete(String vm, String nic, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(EthernetDefinitions.__deleteInput, this.converter);
      strBuilder.addStructField("vm", vm);
      strBuilder.addStructField("nic", nic);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "delete"), strBuilder, EthernetDefinitions.__deleteInput, EthernetDefinitions.__deleteOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.resourceBusy;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.resourceInaccessible;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.serviceUnavailable;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig, asyncCallback);
   }

   public void connect(String vm, String nic) {
      this.connect(vm, nic, (InvocationConfig)null);
   }

   public void connect(String vm, String nic, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(EthernetDefinitions.__connectInput, this.converter);
      strBuilder.addStructField("vm", vm);
      strBuilder.addStructField("nic", nic);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "connect"), strBuilder, EthernetDefinitions.__connectInput, EthernetDefinitions.__connectOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.alreadyInDesiredState;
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
            return com.vmware.vapi.std.errors.StructDefinitions.resourceInaccessible;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.serviceUnavailable;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig);
   }

   public void connect(String vm, String nic, AsyncCallback<Void> asyncCallback) {
      this.connect(vm, nic, asyncCallback, (InvocationConfig)null);
   }

   public void connect(String vm, String nic, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(EthernetDefinitions.__connectInput, this.converter);
      strBuilder.addStructField("vm", vm);
      strBuilder.addStructField("nic", nic);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "connect"), strBuilder, EthernetDefinitions.__connectInput, EthernetDefinitions.__connectOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.alreadyInDesiredState;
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
            return com.vmware.vapi.std.errors.StructDefinitions.resourceInaccessible;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.serviceUnavailable;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig, asyncCallback);
   }

   public void disconnect(String vm, String nic) {
      this.disconnect(vm, nic, (InvocationConfig)null);
   }

   public void disconnect(String vm, String nic, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(EthernetDefinitions.__disconnectInput, this.converter);
      strBuilder.addStructField("vm", vm);
      strBuilder.addStructField("nic", nic);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "disconnect"), strBuilder, EthernetDefinitions.__disconnectInput, EthernetDefinitions.__disconnectOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.alreadyInDesiredState;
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
            return com.vmware.vapi.std.errors.StructDefinitions.resourceInaccessible;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.serviceUnavailable;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig);
   }

   public void disconnect(String vm, String nic, AsyncCallback<Void> asyncCallback) {
      this.disconnect(vm, nic, asyncCallback, (InvocationConfig)null);
   }

   public void disconnect(String vm, String nic, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(EthernetDefinitions.__disconnectInput, this.converter);
      strBuilder.addStructField("vm", vm);
      strBuilder.addStructField("nic", nic);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "disconnect"), strBuilder, EthernetDefinitions.__disconnectInput, EthernetDefinitions.__disconnectOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.alreadyInDesiredState;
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
            return com.vmware.vapi.std.errors.StructDefinitions.resourceInaccessible;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.serviceUnavailable;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig, asyncCallback);
   }
}
