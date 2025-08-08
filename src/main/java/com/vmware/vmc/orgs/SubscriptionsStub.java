package com.vmware.vmc.orgs;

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
import com.vmware.vmc.model.SubscriptionDetails;
import com.vmware.vmc.model.SubscriptionRequest;
import com.vmware.vmc.model.Task;
import java.util.Arrays;
import java.util.List;

public class SubscriptionsStub extends Stub implements Subscriptions {
   public SubscriptionsStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vmc.orgs.subscriptions"), config);
   }

   public SubscriptionsStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public Task create(String org, SubscriptionRequest subscriptionRequest) {
      return this.create(org, subscriptionRequest, (InvocationConfig)null);
   }

   public Task create(String org, SubscriptionRequest subscriptionRequest, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SubscriptionsDefinitions.__createInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("subscription_request", subscriptionRequest);
      Task result = null;
      result = (Task)this.invokeMethod(new MethodIdentifier(this.ifaceId, "create"), strBuilder, SubscriptionsDefinitions.__createInput, SubscriptionsDefinitions.__createOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.internalServerError;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }), invocationConfig);
      return result;
   }

   public void create(String org, SubscriptionRequest subscriptionRequest, AsyncCallback<Task> asyncCallback) {
      this.create(org, subscriptionRequest, asyncCallback, (InvocationConfig)null);
   }

   public void create(String org, SubscriptionRequest subscriptionRequest, AsyncCallback<Task> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SubscriptionsDefinitions.__createInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("subscription_request", subscriptionRequest);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "create"), strBuilder, SubscriptionsDefinitions.__createInput, SubscriptionsDefinitions.__createOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.internalServerError;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }), invocationConfig, asyncCallback);
   }

   public Task delete(String org, String subscription) {
      return this.delete(org, subscription, (InvocationConfig)null);
   }

   public Task delete(String org, String subscription, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SubscriptionsDefinitions.__deleteInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("subscription", subscription);
      Task result = null;
      result = (Task)this.invokeMethod(new MethodIdentifier(this.ifaceId, "delete"), strBuilder, SubscriptionsDefinitions.__deleteInput, SubscriptionsDefinitions.__deleteOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidRequest;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.internalServerError;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }), invocationConfig);
      return result;
   }

   public void delete(String org, String subscription, AsyncCallback<Task> asyncCallback) {
      this.delete(org, subscription, asyncCallback, (InvocationConfig)null);
   }

   public void delete(String org, String subscription, AsyncCallback<Task> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SubscriptionsDefinitions.__deleteInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("subscription", subscription);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "delete"), strBuilder, SubscriptionsDefinitions.__deleteInput, SubscriptionsDefinitions.__deleteOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidRequest;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.internalServerError;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }), invocationConfig, asyncCallback);
   }

   public SubscriptionDetails get(String org, String subscription) {
      return this.get(org, subscription, (InvocationConfig)null);
   }

   public SubscriptionDetails get(String org, String subscription, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SubscriptionsDefinitions.__getInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("subscription", subscription);
      SubscriptionDetails result = null;
      result = (SubscriptionDetails)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, SubscriptionsDefinitions.__getInput, SubscriptionsDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.internalServerError;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig);
      return result;
   }

   public void get(String org, String subscription, AsyncCallback<SubscriptionDetails> asyncCallback) {
      this.get(org, subscription, asyncCallback, (InvocationConfig)null);
   }

   public void get(String org, String subscription, AsyncCallback<SubscriptionDetails> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SubscriptionsDefinitions.__getInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("subscription", subscription);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, SubscriptionsDefinitions.__getInput, SubscriptionsDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.internalServerError;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig, asyncCallback);
   }

   public List<SubscriptionDetails> get0(String org, String offerType) {
      return this.get0(org, offerType, (InvocationConfig)null);
   }

   public List<SubscriptionDetails> get0(String org, String offerType, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SubscriptionsDefinitions.__get0Input, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("offer_type", offerType);
      List<SubscriptionDetails> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get_0"), strBuilder, SubscriptionsDefinitions.__get0Input, SubscriptionsDefinitions.__get0Output, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.internalServerError;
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

   public void get0(String org, String offerType, AsyncCallback<List<SubscriptionDetails>> asyncCallback) {
      this.get0(org, offerType, asyncCallback, (InvocationConfig)null);
   }

   public void get0(String org, String offerType, AsyncCallback<List<SubscriptionDetails>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SubscriptionsDefinitions.__get0Input, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("offer_type", offerType);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get_0"), strBuilder, SubscriptionsDefinitions.__get0Input, SubscriptionsDefinitions.__get0Output, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.internalServerError;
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
