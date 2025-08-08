package com.vmware.vmc.orgs.sddcs.networks.edges.ipsec;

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
import com.vmware.vmc.model.Ipsec;
import java.util.Arrays;

public class ConfigStub extends Stub implements Config {
   public ConfigStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vmc.orgs.sddcs.networks.edges.ipsec.config"), config);
   }

   public ConfigStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public void delete(String org, String sddc, String edgeId) {
      this.delete(org, sddc, edgeId, (InvocationConfig)null);
   }

   public void delete(String org, String sddc, String edgeId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ConfigDefinitions.__deleteInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      strBuilder.addStructField("edge_id", edgeId);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "delete"), strBuilder, ConfigDefinitions.__deleteInput, ConfigDefinitions.__deleteOutput, Arrays.asList(new TypeReference<StructType>() {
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
      }), invocationConfig);
   }

   public void delete(String org, String sddc, String edgeId, AsyncCallback<Void> asyncCallback) {
      this.delete(org, sddc, edgeId, asyncCallback, (InvocationConfig)null);
   }

   public void delete(String org, String sddc, String edgeId, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ConfigDefinitions.__deleteInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      strBuilder.addStructField("edge_id", edgeId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "delete"), strBuilder, ConfigDefinitions.__deleteInput, ConfigDefinitions.__deleteOutput, Arrays.asList(new TypeReference<StructType>() {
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
      }), invocationConfig, asyncCallback);
   }

   public Ipsec get(String org, String sddc, String edgeId, Boolean showSensitiveData) {
      return this.get(org, sddc, edgeId, showSensitiveData, (InvocationConfig)null);
   }

   public Ipsec get(String org, String sddc, String edgeId, Boolean showSensitiveData, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ConfigDefinitions.__getInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      strBuilder.addStructField("edge_id", edgeId);
      strBuilder.addStructField("show_sensitive_data", showSensitiveData);
      Ipsec result = null;
      result = (Ipsec)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, ConfigDefinitions.__getInput, ConfigDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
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
      }), invocationConfig);
      return result;
   }

   public void get(String org, String sddc, String edgeId, Boolean showSensitiveData, AsyncCallback<Ipsec> asyncCallback) {
      this.get(org, sddc, edgeId, showSensitiveData, asyncCallback, (InvocationConfig)null);
   }

   public void get(String org, String sddc, String edgeId, Boolean showSensitiveData, AsyncCallback<Ipsec> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ConfigDefinitions.__getInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      strBuilder.addStructField("edge_id", edgeId);
      strBuilder.addStructField("show_sensitive_data", showSensitiveData);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, ConfigDefinitions.__getInput, ConfigDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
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
      }), invocationConfig, asyncCallback);
   }

   public void update(String org, String sddc, String edgeId, Ipsec ipsec) {
      this.update(org, sddc, edgeId, ipsec, (InvocationConfig)null);
   }

   public void update(String org, String sddc, String edgeId, Ipsec ipsec, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ConfigDefinitions.__updateInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      strBuilder.addStructField("edge_id", edgeId);
      strBuilder.addStructField("ipsec", ipsec);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "update"), strBuilder, ConfigDefinitions.__updateInput, ConfigDefinitions.__updateOutput, Arrays.asList(new TypeReference<StructType>() {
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
      }), invocationConfig);
   }

   public void update(String org, String sddc, String edgeId, Ipsec ipsec, AsyncCallback<Void> asyncCallback) {
      this.update(org, sddc, edgeId, ipsec, asyncCallback, (InvocationConfig)null);
   }

   public void update(String org, String sddc, String edgeId, Ipsec ipsec, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ConfigDefinitions.__updateInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      strBuilder.addStructField("edge_id", edgeId);
      strBuilder.addStructField("ipsec", ipsec);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "update"), strBuilder, ConfigDefinitions.__updateInput, ConfigDefinitions.__updateOutput, Arrays.asList(new TypeReference<StructType>() {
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
      }), invocationConfig, asyncCallback);
   }
}
