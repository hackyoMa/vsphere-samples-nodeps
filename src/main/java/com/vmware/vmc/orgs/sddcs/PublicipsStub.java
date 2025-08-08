package com.vmware.vmc.orgs.sddcs;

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
import com.vmware.vmc.model.SddcAllocatePublicIpSpec;
import com.vmware.vmc.model.SddcPublicIp;
import com.vmware.vmc.model.Task;
import java.util.Arrays;
import java.util.List;

public class PublicipsStub extends Stub implements Publicips {
   public PublicipsStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vmc.orgs.sddcs.publicips"), config);
   }

   public PublicipsStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public Task create(String org, String sddc, SddcAllocatePublicIpSpec spec) {
      return this.create(org, sddc, spec, (InvocationConfig)null);
   }

   public Task create(String org, String sddc, SddcAllocatePublicIpSpec spec, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PublicipsDefinitions.__createInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      strBuilder.addStructField("spec", spec);
      Task result = null;
      result = (Task)this.invokeMethod(new MethodIdentifier(this.ifaceId, "create"), strBuilder, PublicipsDefinitions.__createInput, PublicipsDefinitions.__createOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public void create(String org, String sddc, SddcAllocatePublicIpSpec spec, AsyncCallback<Task> asyncCallback) {
      this.create(org, sddc, spec, asyncCallback, (InvocationConfig)null);
   }

   public void create(String org, String sddc, SddcAllocatePublicIpSpec spec, AsyncCallback<Task> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PublicipsDefinitions.__createInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      strBuilder.addStructField("spec", spec);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "create"), strBuilder, PublicipsDefinitions.__createInput, PublicipsDefinitions.__createOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public Task delete(String org, String sddc, String id) {
      return this.delete(org, sddc, id, (InvocationConfig)null);
   }

   public Task delete(String org, String sddc, String id, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PublicipsDefinitions.__deleteInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      strBuilder.addStructField("id", id);
      Task result = null;
      result = (Task)this.invokeMethod(new MethodIdentifier(this.ifaceId, "delete"), strBuilder, PublicipsDefinitions.__deleteInput, PublicipsDefinitions.__deleteOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public void delete(String org, String sddc, String id, AsyncCallback<Task> asyncCallback) {
      this.delete(org, sddc, id, asyncCallback, (InvocationConfig)null);
   }

   public void delete(String org, String sddc, String id, AsyncCallback<Task> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PublicipsDefinitions.__deleteInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      strBuilder.addStructField("id", id);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "delete"), strBuilder, PublicipsDefinitions.__deleteInput, PublicipsDefinitions.__deleteOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public SddcPublicIp get(String org, String sddc, String id) {
      return this.get(org, sddc, id, (InvocationConfig)null);
   }

   public SddcPublicIp get(String org, String sddc, String id, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PublicipsDefinitions.__getInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      strBuilder.addStructField("id", id);
      SddcPublicIp result = null;
      result = (SddcPublicIp)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, PublicipsDefinitions.__getInput, PublicipsDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public void get(String org, String sddc, String id, AsyncCallback<SddcPublicIp> asyncCallback) {
      this.get(org, sddc, id, asyncCallback, (InvocationConfig)null);
   }

   public void get(String org, String sddc, String id, AsyncCallback<SddcPublicIp> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PublicipsDefinitions.__getInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      strBuilder.addStructField("id", id);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, PublicipsDefinitions.__getInput, PublicipsDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public List<SddcPublicIp> list(String org, String sddc) {
      return this.list(org, sddc, (InvocationConfig)null);
   }

   public List<SddcPublicIp> list(String org, String sddc, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PublicipsDefinitions.__listInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      List<SddcPublicIp> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, PublicipsDefinitions.__listInput, PublicipsDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public void list(String org, String sddc, AsyncCallback<List<SddcPublicIp>> asyncCallback) {
      this.list(org, sddc, asyncCallback, (InvocationConfig)null);
   }

   public void list(String org, String sddc, AsyncCallback<List<SddcPublicIp>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PublicipsDefinitions.__listInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, PublicipsDefinitions.__listInput, PublicipsDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public Task update(String org, String sddc, String id, String action, SddcPublicIp sddcPublicIpObject) {
      return this.update(org, sddc, id, action, sddcPublicIpObject, (InvocationConfig)null);
   }

   public Task update(String org, String sddc, String id, String action, SddcPublicIp sddcPublicIpObject, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PublicipsDefinitions.__updateInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      strBuilder.addStructField("id", id);
      strBuilder.addStructField("action", action);
      strBuilder.addStructField("sddc_public_ip_object", sddcPublicIpObject);
      Task result = null;
      result = (Task)this.invokeMethod(new MethodIdentifier(this.ifaceId, "update"), strBuilder, PublicipsDefinitions.__updateInput, PublicipsDefinitions.__updateOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public void update(String org, String sddc, String id, String action, SddcPublicIp sddcPublicIpObject, AsyncCallback<Task> asyncCallback) {
      this.update(org, sddc, id, action, sddcPublicIpObject, asyncCallback, (InvocationConfig)null);
   }

   public void update(String org, String sddc, String id, String action, SddcPublicIp sddcPublicIpObject, AsyncCallback<Task> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PublicipsDefinitions.__updateInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      strBuilder.addStructField("id", id);
      strBuilder.addStructField("action", action);
      strBuilder.addStructField("sddc_public_ip_object", sddcPublicIpObject);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "update"), strBuilder, PublicipsDefinitions.__updateInput, PublicipsDefinitions.__updateOutput, Arrays.asList(new TypeReference<StructType>() {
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
}
