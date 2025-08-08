package com.vmware.vcenter.services;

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
import java.util.Map;

public class ServiceStub extends Stub implements Service {
   public ServiceStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vcenter.services.service"), config);
   }

   public ServiceStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public void start(String service) {
      this.start(service, (InvocationConfig)null);
   }

   public void start(String service, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ServiceDefinitions.__startInput, this.converter);
      strBuilder.addStructField("service", service);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "start"), strBuilder, ServiceDefinitions.__startInput, ServiceDefinitions.__startOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.timedOut;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
   }

   public void start(String service, AsyncCallback<Void> asyncCallback) {
      this.start(service, asyncCallback, (InvocationConfig)null);
   }

   public void start(String service, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ServiceDefinitions.__startInput, this.converter);
      strBuilder.addStructField("service", service);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "start"), strBuilder, ServiceDefinitions.__startInput, ServiceDefinitions.__startOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.timedOut;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public void stop(String service) {
      this.stop(service, (InvocationConfig)null);
   }

   public void stop(String service, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ServiceDefinitions.__stopInput, this.converter);
      strBuilder.addStructField("service", service);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "stop"), strBuilder, ServiceDefinitions.__stopInput, ServiceDefinitions.__stopOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig);
   }

   public void stop(String service, AsyncCallback<Void> asyncCallback) {
      this.stop(service, asyncCallback, (InvocationConfig)null);
   }

   public void stop(String service, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ServiceDefinitions.__stopInput, this.converter);
      strBuilder.addStructField("service", service);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "stop"), strBuilder, ServiceDefinitions.__stopInput, ServiceDefinitions.__stopOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig, asyncCallback);
   }

   public void restart(String service) {
      this.restart(service, (InvocationConfig)null);
   }

   public void restart(String service, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ServiceDefinitions.__restartInput, this.converter);
      strBuilder.addStructField("service", service);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "restart"), strBuilder, ServiceDefinitions.__restartInput, ServiceDefinitions.__restartOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.timedOut;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
   }

   public void restart(String service, AsyncCallback<Void> asyncCallback) {
      this.restart(service, asyncCallback, (InvocationConfig)null);
   }

   public void restart(String service, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ServiceDefinitions.__restartInput, this.converter);
      strBuilder.addStructField("service", service);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "restart"), strBuilder, ServiceDefinitions.__restartInput, ServiceDefinitions.__restartOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.timedOut;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public ServiceTypes.Info get(String service) {
      return this.get(service, (InvocationConfig)null);
   }

   public ServiceTypes.Info get(String service, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ServiceDefinitions.__getInput, this.converter);
      strBuilder.addStructField("service", service);
      ServiceTypes.Info result = null;
      result = (ServiceTypes.Info)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, ServiceDefinitions.__getInput, ServiceDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public void get(String service, AsyncCallback<ServiceTypes.Info> asyncCallback) {
      this.get(service, asyncCallback, (InvocationConfig)null);
   }

   public void get(String service, AsyncCallback<ServiceTypes.Info> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ServiceDefinitions.__getInput, this.converter);
      strBuilder.addStructField("service", service);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, ServiceDefinitions.__getInput, ServiceDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public void update(String service, ServiceTypes.UpdateSpec spec) {
      this.update(service, spec, (InvocationConfig)null);
   }

   public void update(String service, ServiceTypes.UpdateSpec spec, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ServiceDefinitions.__updateInput, this.converter);
      strBuilder.addStructField("service", service);
      strBuilder.addStructField("spec", spec);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "update"), strBuilder, ServiceDefinitions.__updateInput, ServiceDefinitions.__updateOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig);
   }

   public void update(String service, ServiceTypes.UpdateSpec spec, AsyncCallback<Void> asyncCallback) {
      this.update(service, spec, asyncCallback, (InvocationConfig)null);
   }

   public void update(String service, ServiceTypes.UpdateSpec spec, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ServiceDefinitions.__updateInput, this.converter);
      strBuilder.addStructField("service", service);
      strBuilder.addStructField("spec", spec);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "update"), strBuilder, ServiceDefinitions.__updateInput, ServiceDefinitions.__updateOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig, asyncCallback);
   }

   public Map<String, ServiceTypes.Info> listDetails() {
      return this.listDetails((InvocationConfig)null);
   }

   public Map<String, ServiceTypes.Info> listDetails(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ServiceDefinitions.__listDetailsInput, this.converter);
      Map<String, ServiceTypes.Info> result = null;
      result = (Map)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list_details"), strBuilder, ServiceDefinitions.__listDetailsInput, ServiceDefinitions.__listDetailsOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void listDetails(AsyncCallback<Map<String, ServiceTypes.Info>> asyncCallback) {
      this.listDetails(asyncCallback, (InvocationConfig)null);
   }

   public void listDetails(AsyncCallback<Map<String, ServiceTypes.Info>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ServiceDefinitions.__listDetailsInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list_details"), strBuilder, ServiceDefinitions.__listDetailsInput, ServiceDefinitions.__listDetailsOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }
}
