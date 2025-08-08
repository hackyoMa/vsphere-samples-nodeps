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
import java.util.List;

public class ImportFlagStub extends Stub implements ImportFlag {
   public ImportFlagStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vcenter.ovf.import_flag"), config);
   }

   public ImportFlagStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public List<ImportFlagTypes.Info> list(String rp) {
      return this.list(rp, (InvocationConfig)null);
   }

   public List<ImportFlagTypes.Info> list(String rp, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ImportFlagDefinitions.__listInput, this.converter);
      strBuilder.addStructField("rp", rp);
      List<ImportFlagTypes.Info> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, ImportFlagDefinitions.__listInput, ImportFlagDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig);
      return result;
   }

   public void list(String rp, AsyncCallback<List<ImportFlagTypes.Info>> asyncCallback) {
      this.list(rp, asyncCallback, (InvocationConfig)null);
   }

   public void list(String rp, AsyncCallback<List<ImportFlagTypes.Info>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ImportFlagDefinitions.__listInput, this.converter);
      strBuilder.addStructField("rp", rp);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, ImportFlagDefinitions.__listInput, ImportFlagDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig, asyncCallback);
   }
}
