package com.vmware.vcenter.ovf;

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

public class LibraryItemStub extends Stub implements LibraryItem {
   public LibraryItemStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vcenter.ovf.library_item"), config);
   }

   public LibraryItemStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public LibraryItemTypes.DeploymentResult deploy(String clientToken, String ovfLibraryItemId, LibraryItemTypes.DeploymentTarget target, LibraryItemTypes.ResourcePoolDeploymentSpec deploymentSpec) {
      return this.deploy(clientToken, ovfLibraryItemId, target, deploymentSpec, (InvocationConfig)null);
   }

   public LibraryItemTypes.DeploymentResult deploy(String clientToken, String ovfLibraryItemId, LibraryItemTypes.DeploymentTarget target, LibraryItemTypes.ResourcePoolDeploymentSpec deploymentSpec, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LibraryItemDefinitions.__deployInput, this.converter);
      strBuilder.addStructField("client_token", clientToken);
      strBuilder.addStructField("ovf_library_item_id", ovfLibraryItemId);
      strBuilder.addStructField("target", target);
      strBuilder.addStructField("deployment_spec", deploymentSpec);
      LibraryItemTypes.DeploymentResult result = null;
      result = (LibraryItemTypes.DeploymentResult)this.invokeMethod(new MethodIdentifier(this.ifaceId, "deploy"), strBuilder, LibraryItemDefinitions.__deployInput, LibraryItemDefinitions.__deployOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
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
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig);
      return result;
   }

   public void deploy(String clientToken, String ovfLibraryItemId, LibraryItemTypes.DeploymentTarget target, LibraryItemTypes.ResourcePoolDeploymentSpec deploymentSpec, AsyncCallback<LibraryItemTypes.DeploymentResult> asyncCallback) {
      this.deploy(clientToken, ovfLibraryItemId, target, deploymentSpec, asyncCallback, (InvocationConfig)null);
   }

   public void deploy(String clientToken, String ovfLibraryItemId, LibraryItemTypes.DeploymentTarget target, LibraryItemTypes.ResourcePoolDeploymentSpec deploymentSpec, AsyncCallback<LibraryItemTypes.DeploymentResult> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LibraryItemDefinitions.__deployInput, this.converter);
      strBuilder.addStructField("client_token", clientToken);
      strBuilder.addStructField("ovf_library_item_id", ovfLibraryItemId);
      strBuilder.addStructField("target", target);
      strBuilder.addStructField("deployment_spec", deploymentSpec);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "deploy"), strBuilder, LibraryItemDefinitions.__deployInput, LibraryItemDefinitions.__deployOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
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
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig, asyncCallback);
   }

   public LibraryItemTypes.OvfSummary filter(String ovfLibraryItemId, LibraryItemTypes.DeploymentTarget target) {
      return this.filter(ovfLibraryItemId, target, (InvocationConfig)null);
   }

   public LibraryItemTypes.OvfSummary filter(String ovfLibraryItemId, LibraryItemTypes.DeploymentTarget target, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LibraryItemDefinitions.__filterInput, this.converter);
      strBuilder.addStructField("ovf_library_item_id", ovfLibraryItemId);
      strBuilder.addStructField("target", target);
      LibraryItemTypes.OvfSummary result = null;
      result = (LibraryItemTypes.OvfSummary)this.invokeMethod(new MethodIdentifier(this.ifaceId, "filter"), strBuilder, LibraryItemDefinitions.__filterInput, LibraryItemDefinitions.__filterOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.resourceInaccessible;
         }
      }), invocationConfig);
      return result;
   }

   public void filter(String ovfLibraryItemId, LibraryItemTypes.DeploymentTarget target, AsyncCallback<LibraryItemTypes.OvfSummary> asyncCallback) {
      this.filter(ovfLibraryItemId, target, asyncCallback, (InvocationConfig)null);
   }

   public void filter(String ovfLibraryItemId, LibraryItemTypes.DeploymentTarget target, AsyncCallback<LibraryItemTypes.OvfSummary> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LibraryItemDefinitions.__filterInput, this.converter);
      strBuilder.addStructField("ovf_library_item_id", ovfLibraryItemId);
      strBuilder.addStructField("target", target);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "filter"), strBuilder, LibraryItemDefinitions.__filterInput, LibraryItemDefinitions.__filterOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.resourceInaccessible;
         }
      }), invocationConfig, asyncCallback);
   }

   public LibraryItemTypes.CreateResult create(String clientToken, LibraryItemTypes.DeployableIdentity source, LibraryItemTypes.CreateTarget target, LibraryItemTypes.CreateSpec createSpec) {
      return this.create(clientToken, source, target, createSpec, (InvocationConfig)null);
   }

   public LibraryItemTypes.CreateResult create(String clientToken, LibraryItemTypes.DeployableIdentity source, LibraryItemTypes.CreateTarget target, LibraryItemTypes.CreateSpec createSpec, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LibraryItemDefinitions.__createInput, this.converter);
      strBuilder.addStructField("client_token", clientToken);
      strBuilder.addStructField("source", source);
      strBuilder.addStructField("target", target);
      strBuilder.addStructField("create_spec", createSpec);
      LibraryItemTypes.CreateResult result = null;
      result = (LibraryItemTypes.CreateResult)this.invokeMethod(new MethodIdentifier(this.ifaceId, "create"), strBuilder, LibraryItemDefinitions.__createInput, LibraryItemDefinitions.__createOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.resourceInaccessible;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.resourceBusy;
         }
      }), invocationConfig);
      return result;
   }

   public void create(String clientToken, LibraryItemTypes.DeployableIdentity source, LibraryItemTypes.CreateTarget target, LibraryItemTypes.CreateSpec createSpec, AsyncCallback<LibraryItemTypes.CreateResult> asyncCallback) {
      this.create(clientToken, source, target, createSpec, asyncCallback, (InvocationConfig)null);
   }

   public void create(String clientToken, LibraryItemTypes.DeployableIdentity source, LibraryItemTypes.CreateTarget target, LibraryItemTypes.CreateSpec createSpec, AsyncCallback<LibraryItemTypes.CreateResult> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LibraryItemDefinitions.__createInput, this.converter);
      strBuilder.addStructField("client_token", clientToken);
      strBuilder.addStructField("source", source);
      strBuilder.addStructField("target", target);
      strBuilder.addStructField("create_spec", createSpec);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "create"), strBuilder, LibraryItemDefinitions.__createInput, LibraryItemDefinitions.__createOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.resourceInaccessible;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.resourceBusy;
         }
      }), invocationConfig, asyncCallback);
   }
}
