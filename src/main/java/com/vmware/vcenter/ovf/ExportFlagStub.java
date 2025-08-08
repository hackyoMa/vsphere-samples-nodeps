package com.vmware.vcenter.ovf;

import com.vmware.vapi.bindings.StubConfigurationBase;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vapi.core.ApiProvider;
import com.vmware.vapi.core.InterfaceIdentifier;
import com.vmware.vapi.core.MethodIdentifier;
import com.vmware.vapi.internal.bindings.StructValueBuilder;
import com.vmware.vapi.internal.bindings.Stub;
import com.vmware.vapi.internal.bindings.TypeConverter;
import java.util.Collection;
import java.util.List;

public class ExportFlagStub extends Stub implements ExportFlag {
   public ExportFlagStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vcenter.ovf.export_flag"), config);
   }

   public ExportFlagStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public List<ExportFlagTypes.Info> list() {
      return this.list((InvocationConfig)null);
   }

   public List<ExportFlagTypes.Info> list(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ExportFlagDefinitions.__listInput, this.converter);
      List<ExportFlagTypes.Info> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, ExportFlagDefinitions.__listInput, ExportFlagDefinitions.__listOutput, (Collection)null, invocationConfig);
      return result;
   }

   public void list(AsyncCallback<List<ExportFlagTypes.Info>> asyncCallback) {
      this.list(asyncCallback, (InvocationConfig)null);
   }

   public void list(AsyncCallback<List<ExportFlagTypes.Info>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ExportFlagDefinitions.__listInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, ExportFlagDefinitions.__listInput, ExportFlagDefinitions.__listOutput, (Collection)null, invocationConfig, asyncCallback);
   }
}
