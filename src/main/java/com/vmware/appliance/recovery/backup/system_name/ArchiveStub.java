package com.vmware.appliance.recovery.backup.system_name;

import com.vmware.appliance.recovery.backup.LocationSpec;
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

public class ArchiveStub extends Stub implements Archive {
   public ArchiveStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.appliance.recovery.backup.system_name.archive"), config);
   }

   public ArchiveStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public ArchiveTypes.Info get(LocationSpec spec, String systemName, String archive) {
      return this.get(spec, systemName, archive, (InvocationConfig)null);
   }

   public ArchiveTypes.Info get(LocationSpec spec, String systemName, String archive, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ArchiveDefinitions.__getInput, this.converter);
      strBuilder.addStructField("spec", spec);
      strBuilder.addStructField("system_name", systemName);
      strBuilder.addStructField("archive", archive);
      ArchiveTypes.Info result = null;
      result = (ArchiveTypes.Info)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, ArchiveDefinitions.__getInput, ArchiveDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void get(LocationSpec spec, String systemName, String archive, AsyncCallback<ArchiveTypes.Info> asyncCallback) {
      this.get(spec, systemName, archive, asyncCallback, (InvocationConfig)null);
   }

   public void get(LocationSpec spec, String systemName, String archive, AsyncCallback<ArchiveTypes.Info> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ArchiveDefinitions.__getInput, this.converter);
      strBuilder.addStructField("spec", spec);
      strBuilder.addStructField("system_name", systemName);
      strBuilder.addStructField("archive", archive);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, ArchiveDefinitions.__getInput, ArchiveDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public List<ArchiveTypes.Summary> list(LocationSpec locSpec, String systemName, ArchiveTypes.FilterSpec filterSpec) {
      return this.list(locSpec, systemName, filterSpec, (InvocationConfig)null);
   }

   public List<ArchiveTypes.Summary> list(LocationSpec locSpec, String systemName, ArchiveTypes.FilterSpec filterSpec, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ArchiveDefinitions.__listInput, this.converter);
      strBuilder.addStructField("loc_spec", locSpec);
      strBuilder.addStructField("system_name", systemName);
      strBuilder.addStructField("filter_spec", filterSpec);
      List<ArchiveTypes.Summary> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, ArchiveDefinitions.__listInput, ArchiveDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void list(LocationSpec locSpec, String systemName, ArchiveTypes.FilterSpec filterSpec, AsyncCallback<List<ArchiveTypes.Summary>> asyncCallback) {
      this.list(locSpec, systemName, filterSpec, asyncCallback, (InvocationConfig)null);
   }

   public void list(LocationSpec locSpec, String systemName, ArchiveTypes.FilterSpec filterSpec, AsyncCallback<List<ArchiveTypes.Summary>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ArchiveDefinitions.__listInput, this.converter);
      strBuilder.addStructField("loc_spec", locSpec);
      strBuilder.addStructField("system_name", systemName);
      strBuilder.addStructField("filter_spec", filterSpec);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, ArchiveDefinitions.__listInput, ArchiveDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }
}
