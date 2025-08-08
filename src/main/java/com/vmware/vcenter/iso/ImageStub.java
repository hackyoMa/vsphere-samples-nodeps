package com.vmware.vcenter.iso;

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

public class ImageStub extends Stub implements Image {
   public ImageStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vcenter.iso.image"), config);
   }

   public ImageStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public String mount(String libraryItem, String vm) {
      return this.mount(libraryItem, vm, (InvocationConfig)null);
   }

   public String mount(String libraryItem, String vm, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ImageDefinitions.__mountInput, this.converter);
      strBuilder.addStructField("library_item", libraryItem);
      strBuilder.addStructField("vm", vm);
      String result = null;
      result = (String)this.invokeMethod(new MethodIdentifier(this.ifaceId, "mount"), strBuilder, ImageDefinitions.__mountInput, ImageDefinitions.__mountOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.resourceInaccessible;
         }
      }), invocationConfig);
      return result;
   }

   public void mount(String libraryItem, String vm, AsyncCallback<String> asyncCallback) {
      this.mount(libraryItem, vm, asyncCallback, (InvocationConfig)null);
   }

   public void mount(String libraryItem, String vm, AsyncCallback<String> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ImageDefinitions.__mountInput, this.converter);
      strBuilder.addStructField("library_item", libraryItem);
      strBuilder.addStructField("vm", vm);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "mount"), strBuilder, ImageDefinitions.__mountInput, ImageDefinitions.__mountOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.resourceInaccessible;
         }
      }), invocationConfig, asyncCallback);
   }

   public void unmount(String vm, String cdrom) {
      this.unmount(vm, cdrom, (InvocationConfig)null);
   }

   public void unmount(String vm, String cdrom, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ImageDefinitions.__unmountInput, this.converter);
      strBuilder.addStructField("vm", vm);
      strBuilder.addStructField("cdrom", cdrom);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "unmount"), strBuilder, ImageDefinitions.__unmountInput, ImageDefinitions.__unmountOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig);
   }

   public void unmount(String vm, String cdrom, AsyncCallback<Void> asyncCallback) {
      this.unmount(vm, cdrom, asyncCallback, (InvocationConfig)null);
   }

   public void unmount(String vm, String cdrom, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ImageDefinitions.__unmountInput, this.converter);
      strBuilder.addStructField("vm", vm);
      strBuilder.addStructField("cdrom", cdrom);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "unmount"), strBuilder, ImageDefinitions.__unmountInput, ImageDefinitions.__unmountOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig, asyncCallback);
   }
}
