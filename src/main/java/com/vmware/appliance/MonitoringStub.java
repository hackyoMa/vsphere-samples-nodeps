package com.vmware.appliance;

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

public class MonitoringStub extends Stub implements Monitoring {
   public MonitoringStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.appliance.monitoring"), config);
   }

   public MonitoringStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public List<MonitoringTypes.MonitoredItemData> query(MonitoringTypes.MonitoredItemDataRequest item) {
      return this.query(item, (InvocationConfig)null);
   }

   public List<MonitoringTypes.MonitoredItemData> query(MonitoringTypes.MonitoredItemDataRequest item, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(MonitoringDefinitions.__queryInput, this.converter);
      strBuilder.addStructField("item", item);
      List<MonitoringTypes.MonitoredItemData> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "query"), strBuilder, MonitoringDefinitions.__queryInput, MonitoringDefinitions.__queryOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void query(MonitoringTypes.MonitoredItemDataRequest item, AsyncCallback<List<MonitoringTypes.MonitoredItemData>> asyncCallback) {
      this.query(item, asyncCallback, (InvocationConfig)null);
   }

   public void query(MonitoringTypes.MonitoredItemDataRequest item, AsyncCallback<List<MonitoringTypes.MonitoredItemData>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(MonitoringDefinitions.__queryInput, this.converter);
      strBuilder.addStructField("item", item);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "query"), strBuilder, MonitoringDefinitions.__queryInput, MonitoringDefinitions.__queryOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public List<MonitoringTypes.MonitoredItem> list() {
      return this.list((InvocationConfig)null);
   }

   public List<MonitoringTypes.MonitoredItem> list(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(MonitoringDefinitions.__listInput, this.converter);
      List<MonitoringTypes.MonitoredItem> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, MonitoringDefinitions.__listInput, MonitoringDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void list(AsyncCallback<List<MonitoringTypes.MonitoredItem>> asyncCallback) {
      this.list(asyncCallback, (InvocationConfig)null);
   }

   public void list(AsyncCallback<List<MonitoringTypes.MonitoredItem>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(MonitoringDefinitions.__listInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, MonitoringDefinitions.__listInput, MonitoringDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public MonitoringTypes.MonitoredItem get(String statId) {
      return this.get(statId, (InvocationConfig)null);
   }

   public MonitoringTypes.MonitoredItem get(String statId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(MonitoringDefinitions.__getInput, this.converter);
      strBuilder.addStructField("stat_id", statId);
      MonitoringTypes.MonitoredItem result = null;
      result = (MonitoringTypes.MonitoredItem)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, MonitoringDefinitions.__getInput, MonitoringDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void get(String statId, AsyncCallback<MonitoringTypes.MonitoredItem> asyncCallback) {
      this.get(statId, asyncCallback, (InvocationConfig)null);
   }

   public void get(String statId, AsyncCallback<MonitoringTypes.MonitoredItem> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(MonitoringDefinitions.__getInput, this.converter);
      strBuilder.addStructField("stat_id", statId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, MonitoringDefinitions.__getInput, MonitoringDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }
}
