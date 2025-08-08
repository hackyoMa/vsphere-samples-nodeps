package com.vmware.content.library;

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

public class SubscribedItemStub extends Stub implements SubscribedItem {
   public SubscribedItemStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.content.library.subscribed_item"), config);
   }

   public SubscribedItemStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public void evict(String libraryItemId) {
      this.evict(libraryItemId, (InvocationConfig)null);
   }

   public void evict(String libraryItemId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SubscribedItemDefinitions.__evictInput, this.converter);
      strBuilder.addStructField("library_item_id", libraryItemId);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "evict"), strBuilder, SubscribedItemDefinitions.__evictInput, SubscribedItemDefinitions.__evictOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidElementType;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidElementConfiguration;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig);
   }

   public void evict(String libraryItemId, AsyncCallback<Void> asyncCallback) {
      this.evict(libraryItemId, asyncCallback, (InvocationConfig)null);
   }

   public void evict(String libraryItemId, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SubscribedItemDefinitions.__evictInput, this.converter);
      strBuilder.addStructField("library_item_id", libraryItemId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "evict"), strBuilder, SubscribedItemDefinitions.__evictInput, SubscribedItemDefinitions.__evictOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidElementType;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidElementConfiguration;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig, asyncCallback);
   }

   public void sync(String libraryItemId, boolean forceSyncContent) {
      this.sync(libraryItemId, forceSyncContent, (InvocationConfig)null);
   }

   public void sync(String libraryItemId, boolean forceSyncContent, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SubscribedItemDefinitions.__syncInput, this.converter);
      strBuilder.addStructField("library_item_id", libraryItemId);
      strBuilder.addStructField("force_sync_content", forceSyncContent);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "sync"), strBuilder, SubscribedItemDefinitions.__syncInput, SubscribedItemDefinitions.__syncOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidElementType;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig);
   }

   public void sync(String libraryItemId, boolean forceSyncContent, AsyncCallback<Void> asyncCallback) {
      this.sync(libraryItemId, forceSyncContent, asyncCallback, (InvocationConfig)null);
   }

   public void sync(String libraryItemId, boolean forceSyncContent, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SubscribedItemDefinitions.__syncInput, this.converter);
      strBuilder.addStructField("library_item_id", libraryItemId);
      strBuilder.addStructField("force_sync_content", forceSyncContent);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "sync"), strBuilder, SubscribedItemDefinitions.__syncInput, SubscribedItemDefinitions.__syncOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidElementType;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig, asyncCallback);
   }
}
