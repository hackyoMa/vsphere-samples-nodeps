package com.vmware.vcenter.hvc.links.sync;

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

public class ProvidersStub extends Stub implements Providers {
   public ProvidersStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vcenter.hvc.links.sync.providers"), config);
   }

   public ProvidersStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public List<ProvidersTypes.Summary> list(String link) {
      return this.list(link, (InvocationConfig)null);
   }

   public List<ProvidersTypes.Summary> list(String link, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ProvidersDefinitions.__listInput, this.converter);
      strBuilder.addStructField("link", link);
      List<ProvidersTypes.Summary> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, ProvidersDefinitions.__listInput, ProvidersDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig);
      return result;
   }

   public void list(String link, AsyncCallback<List<ProvidersTypes.Summary>> asyncCallback) {
      this.list(link, asyncCallback, (InvocationConfig)null);
   }

   public void list(String link, AsyncCallback<List<ProvidersTypes.Summary>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ProvidersDefinitions.__listInput, this.converter);
      strBuilder.addStructField("link", link);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, ProvidersDefinitions.__listInput, ProvidersDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig, asyncCallback);
   }

   public ProvidersTypes.Info get(String link, String provider) {
      return this.get(link, provider, (InvocationConfig)null);
   }

   public ProvidersTypes.Info get(String link, String provider, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ProvidersDefinitions.__getInput, this.converter);
      strBuilder.addStructField("link", link);
      strBuilder.addStructField("provider", provider);
      ProvidersTypes.Info result = null;
      result = (ProvidersTypes.Info)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, ProvidersDefinitions.__getInput, ProvidersDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig);
      return result;
   }

   public void get(String link, String provider, AsyncCallback<ProvidersTypes.Info> asyncCallback) {
      this.get(link, provider, asyncCallback, (InvocationConfig)null);
   }

   public void get(String link, String provider, AsyncCallback<ProvidersTypes.Info> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ProvidersDefinitions.__getInput, this.converter);
      strBuilder.addStructField("link", link);
      strBuilder.addStructField("provider", provider);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, ProvidersDefinitions.__getInput, ProvidersDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig, asyncCallback);
   }

   public void start(String link, String provider) {
      this.start(link, provider, (InvocationConfig)null);
   }

   public void start(String link, String provider, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ProvidersDefinitions.__startInput, this.converter);
      strBuilder.addStructField("link", link);
      strBuilder.addStructField("provider", provider);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "start"), strBuilder, ProvidersDefinitions.__startInput, ProvidersDefinitions.__startOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.resourceBusy;
         }
      }), invocationConfig);
   }

   public void start(String link, String provider, AsyncCallback<Void> asyncCallback) {
      this.start(link, provider, asyncCallback, (InvocationConfig)null);
   }

   public void start(String link, String provider, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ProvidersDefinitions.__startInput, this.converter);
      strBuilder.addStructField("link", link);
      strBuilder.addStructField("provider", provider);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "start"), strBuilder, ProvidersDefinitions.__startInput, ProvidersDefinitions.__startOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.resourceBusy;
         }
      }), invocationConfig, asyncCallback);
   }
}
