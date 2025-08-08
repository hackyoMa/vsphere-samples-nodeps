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
import com.vmware.vmc.model.EsxConfig;
import com.vmware.vmc.model.Task;
import java.util.Arrays;

public class EsxsStub extends Stub implements Esxs {
   public EsxsStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vmc.orgs.sddcs.esxs"), config);
   }

   public EsxsStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public Task create(String org, String sddc, EsxConfig esxConfig, String action) {
      return this.create(org, sddc, esxConfig, action, (InvocationConfig)null);
   }

   public Task create(String org, String sddc, EsxConfig esxConfig, String action, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(EsxsDefinitions.__createInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      strBuilder.addStructField("esx_config", esxConfig);
      strBuilder.addStructField("action", action);
      Task result = null;
      result = (Task)this.invokeMethod(new MethodIdentifier(this.ifaceId, "create"), strBuilder, EsxsDefinitions.__createInput, EsxsDefinitions.__createOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public void create(String org, String sddc, EsxConfig esxConfig, String action, AsyncCallback<Task> asyncCallback) {
      this.create(org, sddc, esxConfig, action, asyncCallback, (InvocationConfig)null);
   }

   public void create(String org, String sddc, EsxConfig esxConfig, String action, AsyncCallback<Task> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(EsxsDefinitions.__createInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      strBuilder.addStructField("esx_config", esxConfig);
      strBuilder.addStructField("action", action);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "create"), strBuilder, EsxsDefinitions.__createInput, EsxsDefinitions.__createOutput, Arrays.asList(new TypeReference<StructType>() {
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
