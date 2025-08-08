package com.vmware.vcenter.hvc;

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

public class LinksStub extends Stub implements Links {
   public LinksStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vcenter.hvc.links"), config);
   }

   public LinksStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public String create(LinksTypes.CreateSpec spec) {
      return this.create(spec, (InvocationConfig)null);
   }

   public String create(LinksTypes.CreateSpec spec, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LinksDefinitions.__createInput, this.converter);
      strBuilder.addStructField("spec", spec);
      String result = null;
      result = (String)this.invokeMethod(new MethodIdentifier(this.ifaceId, "create"), strBuilder, LinksDefinitions.__createInput, LinksDefinitions.__createOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.alreadyExists;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unsupported;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidRequest;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void create(LinksTypes.CreateSpec spec, AsyncCallback<String> asyncCallback) {
      this.create(spec, asyncCallback, (InvocationConfig)null);
   }

   public void create(LinksTypes.CreateSpec spec, AsyncCallback<String> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LinksDefinitions.__createInput, this.converter);
      strBuilder.addStructField("spec", spec);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "create"), strBuilder, LinksDefinitions.__createInput, LinksDefinitions.__createOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.alreadyExists;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unsupported;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidRequest;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public void delete(String link) {
      this.delete(link, (InvocationConfig)null);
   }

   public void delete(String link, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LinksDefinitions.__deleteInput, this.converter);
      strBuilder.addStructField("link", link);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "delete"), strBuilder, LinksDefinitions.__deleteInput, LinksDefinitions.__deleteOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
   }

   public void delete(String link, AsyncCallback<Void> asyncCallback) {
      this.delete(link, asyncCallback, (InvocationConfig)null);
   }

   public void delete(String link, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LinksDefinitions.__deleteInput, this.converter);
      strBuilder.addStructField("link", link);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "delete"), strBuilder, LinksDefinitions.__deleteInput, LinksDefinitions.__deleteOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public List<LinksTypes.Summary> list() {
      return this.list((InvocationConfig)null);
   }

   public List<LinksTypes.Summary> list(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LinksDefinitions.__listInput, this.converter);
      List<LinksTypes.Summary> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, LinksDefinitions.__listInput, LinksDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void list(AsyncCallback<List<LinksTypes.Summary>> asyncCallback) {
      this.list(asyncCallback, (InvocationConfig)null);
   }

   public void list(AsyncCallback<List<LinksTypes.Summary>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LinksDefinitions.__listInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, LinksDefinitions.__listInput, LinksDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }
}
