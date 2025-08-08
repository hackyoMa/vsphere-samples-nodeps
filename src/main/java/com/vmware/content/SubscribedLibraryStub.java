package com.vmware.content;

import com.vmware.content.library.SubscriptionInfo;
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
import java.util.Collection;
import java.util.List;

public class SubscribedLibraryStub extends Stub implements SubscribedLibrary {
   public SubscribedLibraryStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.content.subscribed_library"), config);
   }

   public SubscribedLibraryStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public String create(String clientToken, LibraryModel createSpec) {
      return this.create(clientToken, createSpec, (InvocationConfig)null);
   }

   public String create(String clientToken, LibraryModel createSpec, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SubscribedLibraryDefinitions.__createInput, this.converter);
      strBuilder.addStructField("client_token", clientToken);
      strBuilder.addStructField("create_spec", createSpec);
      String result = null;
      result = (String)this.invokeMethod(new MethodIdentifier(this.ifaceId, "create"), strBuilder, SubscribedLibraryDefinitions.__createInput, SubscribedLibraryDefinitions.__createOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unsupported;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.resourceInaccessible;
         }
      }), invocationConfig);
      return result;
   }

   public void create(String clientToken, LibraryModel createSpec, AsyncCallback<String> asyncCallback) {
      this.create(clientToken, createSpec, asyncCallback, (InvocationConfig)null);
   }

   public void create(String clientToken, LibraryModel createSpec, AsyncCallback<String> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SubscribedLibraryDefinitions.__createInput, this.converter);
      strBuilder.addStructField("client_token", clientToken);
      strBuilder.addStructField("create_spec", createSpec);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "create"), strBuilder, SubscribedLibraryDefinitions.__createInput, SubscribedLibraryDefinitions.__createOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unsupported;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.resourceInaccessible;
         }
      }), invocationConfig, asyncCallback);
   }

   public void delete(String libraryId) {
      this.delete(libraryId, (InvocationConfig)null);
   }

   public void delete(String libraryId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SubscribedLibraryDefinitions.__deleteInput, this.converter);
      strBuilder.addStructField("library_id", libraryId);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "delete"), strBuilder, SubscribedLibraryDefinitions.__deleteInput, SubscribedLibraryDefinitions.__deleteOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidElementType;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig);
   }

   public void delete(String libraryId, AsyncCallback<Void> asyncCallback) {
      this.delete(libraryId, asyncCallback, (InvocationConfig)null);
   }

   public void delete(String libraryId, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SubscribedLibraryDefinitions.__deleteInput, this.converter);
      strBuilder.addStructField("library_id", libraryId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "delete"), strBuilder, SubscribedLibraryDefinitions.__deleteInput, SubscribedLibraryDefinitions.__deleteOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidElementType;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig, asyncCallback);
   }

   public void evict(String libraryId) {
      this.evict(libraryId, (InvocationConfig)null);
   }

   public void evict(String libraryId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SubscribedLibraryDefinitions.__evictInput, this.converter);
      strBuilder.addStructField("library_id", libraryId);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "evict"), strBuilder, SubscribedLibraryDefinitions.__evictInput, SubscribedLibraryDefinitions.__evictOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public void evict(String libraryId, AsyncCallback<Void> asyncCallback) {
      this.evict(libraryId, asyncCallback, (InvocationConfig)null);
   }

   public void evict(String libraryId, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SubscribedLibraryDefinitions.__evictInput, this.converter);
      strBuilder.addStructField("library_id", libraryId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "evict"), strBuilder, SubscribedLibraryDefinitions.__evictInput, SubscribedLibraryDefinitions.__evictOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public LibraryModel get(String libraryId) {
      return this.get(libraryId, (InvocationConfig)null);
   }

   public LibraryModel get(String libraryId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SubscribedLibraryDefinitions.__getInput, this.converter);
      strBuilder.addStructField("library_id", libraryId);
      LibraryModel result = null;
      result = (LibraryModel)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, SubscribedLibraryDefinitions.__getInput, SubscribedLibraryDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidElementType;
         }
      }), invocationConfig);
      return result;
   }

   public void get(String libraryId, AsyncCallback<LibraryModel> asyncCallback) {
      this.get(libraryId, asyncCallback, (InvocationConfig)null);
   }

   public void get(String libraryId, AsyncCallback<LibraryModel> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SubscribedLibraryDefinitions.__getInput, this.converter);
      strBuilder.addStructField("library_id", libraryId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, SubscribedLibraryDefinitions.__getInput, SubscribedLibraryDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidElementType;
         }
      }), invocationConfig, asyncCallback);
   }

   public List<String> list() {
      return this.list((InvocationConfig)null);
   }

   public List<String> list(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SubscribedLibraryDefinitions.__listInput, this.converter);
      List<String> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, SubscribedLibraryDefinitions.__listInput, SubscribedLibraryDefinitions.__listOutput, (Collection)null, invocationConfig);
      return result;
   }

   public void list(AsyncCallback<List<String>> asyncCallback) {
      this.list(asyncCallback, (InvocationConfig)null);
   }

   public void list(AsyncCallback<List<String>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SubscribedLibraryDefinitions.__listInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, SubscribedLibraryDefinitions.__listInput, SubscribedLibraryDefinitions.__listOutput, (Collection)null, invocationConfig, asyncCallback);
   }

   public void sync(String libraryId) {
      this.sync(libraryId, (InvocationConfig)null);
   }

   public void sync(String libraryId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SubscribedLibraryDefinitions.__syncInput, this.converter);
      strBuilder.addStructField("library_id", libraryId);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "sync"), strBuilder, SubscribedLibraryDefinitions.__syncInput, SubscribedLibraryDefinitions.__syncOutput, Arrays.asList(new TypeReference<StructType>() {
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
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.resourceInaccessible;
         }
      }), invocationConfig);
   }

   public void sync(String libraryId, AsyncCallback<Void> asyncCallback) {
      this.sync(libraryId, asyncCallback, (InvocationConfig)null);
   }

   public void sync(String libraryId, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SubscribedLibraryDefinitions.__syncInput, this.converter);
      strBuilder.addStructField("library_id", libraryId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "sync"), strBuilder, SubscribedLibraryDefinitions.__syncInput, SubscribedLibraryDefinitions.__syncOutput, Arrays.asList(new TypeReference<StructType>() {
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
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.resourceInaccessible;
         }
      }), invocationConfig, asyncCallback);
   }

   public void update(String libraryId, LibraryModel updateSpec) {
      this.update(libraryId, updateSpec, (InvocationConfig)null);
   }

   public void update(String libraryId, LibraryModel updateSpec, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SubscribedLibraryDefinitions.__updateInput, this.converter);
      strBuilder.addStructField("library_id", libraryId);
      strBuilder.addStructField("update_spec", updateSpec);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "update"), strBuilder, SubscribedLibraryDefinitions.__updateInput, SubscribedLibraryDefinitions.__updateOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidElementType;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.resourceInaccessible;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.resourceBusy;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.concurrentChange;
         }
      }), invocationConfig);
   }

   public void update(String libraryId, LibraryModel updateSpec, AsyncCallback<Void> asyncCallback) {
      this.update(libraryId, updateSpec, asyncCallback, (InvocationConfig)null);
   }

   public void update(String libraryId, LibraryModel updateSpec, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SubscribedLibraryDefinitions.__updateInput, this.converter);
      strBuilder.addStructField("library_id", libraryId);
      strBuilder.addStructField("update_spec", updateSpec);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "update"), strBuilder, SubscribedLibraryDefinitions.__updateInput, SubscribedLibraryDefinitions.__updateOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidElementType;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.resourceInaccessible;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.resourceBusy;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.concurrentChange;
         }
      }), invocationConfig, asyncCallback);
   }

   public SubscribedLibraryTypes.ProbeResult probe(SubscriptionInfo subscriptionInfo) {
      return this.probe(subscriptionInfo, (InvocationConfig)null);
   }

   public SubscribedLibraryTypes.ProbeResult probe(SubscriptionInfo subscriptionInfo, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SubscribedLibraryDefinitions.__probeInput, this.converter);
      strBuilder.addStructField("subscription_info", subscriptionInfo);
      SubscribedLibraryTypes.ProbeResult result = null;
      result = (SubscribedLibraryTypes.ProbeResult)this.invokeMethod(new MethodIdentifier(this.ifaceId, "probe"), strBuilder, SubscribedLibraryDefinitions.__probeInput, SubscribedLibraryDefinitions.__probeOutput, (Collection)null, invocationConfig);
      return result;
   }

   public void probe(SubscriptionInfo subscriptionInfo, AsyncCallback<SubscribedLibraryTypes.ProbeResult> asyncCallback) {
      this.probe(subscriptionInfo, asyncCallback, (InvocationConfig)null);
   }

   public void probe(SubscriptionInfo subscriptionInfo, AsyncCallback<SubscribedLibraryTypes.ProbeResult> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SubscribedLibraryDefinitions.__probeInput, this.converter);
      strBuilder.addStructField("subscription_info", subscriptionInfo);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "probe"), strBuilder, SubscribedLibraryDefinitions.__probeInput, SubscribedLibraryDefinitions.__probeOutput, (Collection)null, invocationConfig, asyncCallback);
   }
}
