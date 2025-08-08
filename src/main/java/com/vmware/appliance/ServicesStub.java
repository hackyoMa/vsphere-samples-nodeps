package com.vmware.appliance;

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

public class ServicesStub extends Stub implements Services {
   public ServicesStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.appliance.services"), config);
   }

   public ServicesStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public void start(String service) {
      this.start(service, (InvocationConfig)null);
   }

   public void start(String service, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ServicesDefinitions.__startInput, this.converter);
      strBuilder.addStructField("service", service);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "start"), strBuilder, ServicesDefinitions.__startInput, ServicesDefinitions.__startOutput, Arrays.asList(new TypeReference<StructType>() {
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
      StructValueBuilder strBuilder = new StructValueBuilder(ServicesDefinitions.__startInput, this.converter);
      strBuilder.addStructField("service", service);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "start"), strBuilder, ServicesDefinitions.__startInput, ServicesDefinitions.__startOutput, Arrays.asList(new TypeReference<StructType>() {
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
      StructValueBuilder strBuilder = new StructValueBuilder(ServicesDefinitions.__stopInput, this.converter);
      strBuilder.addStructField("service", service);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "stop"), strBuilder, ServicesDefinitions.__stopInput, ServicesDefinitions.__stopOutput, Arrays.asList(new TypeReference<StructType>() {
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
      StructValueBuilder strBuilder = new StructValueBuilder(ServicesDefinitions.__stopInput, this.converter);
      strBuilder.addStructField("service", service);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "stop"), strBuilder, ServicesDefinitions.__stopInput, ServicesDefinitions.__stopOutput, Arrays.asList(new TypeReference<StructType>() {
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
      StructValueBuilder strBuilder = new StructValueBuilder(ServicesDefinitions.__restartInput, this.converter);
      strBuilder.addStructField("service", service);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "restart"), strBuilder, ServicesDefinitions.__restartInput, ServicesDefinitions.__restartOutput, Arrays.asList(new TypeReference<StructType>() {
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
      StructValueBuilder strBuilder = new StructValueBuilder(ServicesDefinitions.__restartInput, this.converter);
      strBuilder.addStructField("service", service);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "restart"), strBuilder, ServicesDefinitions.__restartInput, ServicesDefinitions.__restartOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public ServicesTypes.Info get(String service) {
      return this.get(service, (InvocationConfig)null);
   }

   public ServicesTypes.Info get(String service, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ServicesDefinitions.__getInput, this.converter);
      strBuilder.addStructField("service", service);
      ServicesTypes.Info result = null;
      result = (ServicesTypes.Info)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, ServicesDefinitions.__getInput, ServicesDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public void get(String service, AsyncCallback<ServicesTypes.Info> asyncCallback) {
      this.get(service, asyncCallback, (InvocationConfig)null);
   }

   public void get(String service, AsyncCallback<ServicesTypes.Info> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ServicesDefinitions.__getInput, this.converter);
      strBuilder.addStructField("service", service);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, ServicesDefinitions.__getInput, ServicesDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public Map<String, ServicesTypes.Info> list() {
      return this.list((InvocationConfig)null);
   }

   public Map<String, ServicesTypes.Info> list(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ServicesDefinitions.__listInput, this.converter);
      Map<String, ServicesTypes.Info> result = null;
      result = (Map)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, ServicesDefinitions.__listInput, ServicesDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void list(AsyncCallback<Map<String, ServicesTypes.Info>> asyncCallback) {
      this.list(asyncCallback, (InvocationConfig)null);
   }

   public void list(AsyncCallback<Map<String, ServicesTypes.Info>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ServicesDefinitions.__listInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, ServicesDefinitions.__listInput, ServicesDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }
}
