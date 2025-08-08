package com.vmware.vmc.orgs.sddcs.mgw;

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
import com.vmware.vmc.model.SddcPublicIp;
import java.util.Arrays;
import java.util.List;

public class PublicipsStub extends Stub implements Publicips {
   public PublicipsStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vmc.orgs.sddcs.mgw.publicips"), config);
   }

   public PublicipsStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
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
}
