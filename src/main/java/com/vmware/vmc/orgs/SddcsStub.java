package com.vmware.vmc.orgs;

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
import com.vmware.vmc.model.AwsSddcConfig;
import com.vmware.vmc.model.Sddc;
import com.vmware.vmc.model.Task;
import java.util.Arrays;
import java.util.List;

public class SddcsStub extends Stub implements Sddcs {
   public SddcsStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vmc.orgs.sddcs"), config);
   }

   public SddcsStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public Task create(String org, AwsSddcConfig sddcConfig) {
      return this.create(org, sddcConfig, (InvocationConfig)null);
   }

   public Task create(String org, AwsSddcConfig sddcConfig, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SddcsDefinitions.__createInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc_config", sddcConfig);
      Task result = null;
      result = (Task)this.invokeMethod(new MethodIdentifier(this.ifaceId, "create"), strBuilder, SddcsDefinitions.__createInput, SddcsDefinitions.__createOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }), invocationConfig);
      return result;
   }

   public void create(String org, AwsSddcConfig sddcConfig, AsyncCallback<Task> asyncCallback) {
      this.create(org, sddcConfig, asyncCallback, (InvocationConfig)null);
   }

   public void create(String org, AwsSddcConfig sddcConfig, AsyncCallback<Task> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SddcsDefinitions.__createInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc_config", sddcConfig);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "create"), strBuilder, SddcsDefinitions.__createInput, SddcsDefinitions.__createOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }), invocationConfig, asyncCallback);
   }

   public Task delete(String org, String sddc) {
      return this.delete(org, sddc, (InvocationConfig)null);
   }

   public Task delete(String org, String sddc, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SddcsDefinitions.__deleteInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      Task result = null;
      result = (Task)this.invokeMethod(new MethodIdentifier(this.ifaceId, "delete"), strBuilder, SddcsDefinitions.__deleteInput, SddcsDefinitions.__deleteOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidRequest;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }), invocationConfig);
      return result;
   }

   public void delete(String org, String sddc, AsyncCallback<Task> asyncCallback) {
      this.delete(org, sddc, asyncCallback, (InvocationConfig)null);
   }

   public void delete(String org, String sddc, AsyncCallback<Task> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SddcsDefinitions.__deleteInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "delete"), strBuilder, SddcsDefinitions.__deleteInput, SddcsDefinitions.__deleteOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidRequest;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }), invocationConfig, asyncCallback);
   }

   public Sddc get(String org, String sddc) {
      return this.get(org, sddc, (InvocationConfig)null);
   }

   public Sddc get(String org, String sddc, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SddcsDefinitions.__getInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      Sddc result = null;
      result = (Sddc)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, SddcsDefinitions.__getInput, SddcsDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }), invocationConfig);
      return result;
   }

   public void get(String org, String sddc, AsyncCallback<Sddc> asyncCallback) {
      this.get(org, sddc, asyncCallback, (InvocationConfig)null);
   }

   public void get(String org, String sddc, AsyncCallback<Sddc> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SddcsDefinitions.__getInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, SddcsDefinitions.__getInput, SddcsDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }), invocationConfig, asyncCallback);
   }

   public List<Sddc> list(String org) {
      return this.list(org, (InvocationConfig)null);
   }

   public List<Sddc> list(String org, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SddcsDefinitions.__listInput, this.converter);
      strBuilder.addStructField("org", org);
      List<Sddc> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, SddcsDefinitions.__listInput, SddcsDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }), invocationConfig);
      return result;
   }

   public void list(String org, AsyncCallback<List<Sddc>> asyncCallback) {
      this.list(org, asyncCallback, (InvocationConfig)null);
   }

   public void list(String org, AsyncCallback<List<Sddc>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SddcsDefinitions.__listInput, this.converter);
      strBuilder.addStructField("org", org);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, SddcsDefinitions.__listInput, SddcsDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }), invocationConfig, asyncCallback);
   }
}
