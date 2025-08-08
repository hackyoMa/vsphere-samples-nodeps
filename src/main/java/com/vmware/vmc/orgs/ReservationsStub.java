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
import com.vmware.vmc.model.MaintenanceWindowEntry;
import java.util.Arrays;
import java.util.List;

public class ReservationsStub extends Stub implements Reservations {
   public ReservationsStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vmc.orgs.reservations"), config);
   }

   public ReservationsStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public List<MaintenanceWindowEntry> list(String org) {
      return this.list(org, (InvocationConfig)null);
   }

   public List<MaintenanceWindowEntry> list(String org, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ReservationsDefinitions.__listInput, this.converter);
      strBuilder.addStructField("org", org);
      List<MaintenanceWindowEntry> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, ReservationsDefinitions.__listInput, ReservationsDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public void list(String org, AsyncCallback<List<MaintenanceWindowEntry>> asyncCallback) {
      this.list(org, asyncCallback, (InvocationConfig)null);
   }

   public void list(String org, AsyncCallback<List<MaintenanceWindowEntry>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ReservationsDefinitions.__listInput, this.converter);
      strBuilder.addStructField("org", org);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, ReservationsDefinitions.__listInput, ReservationsDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }), invocationConfig, asyncCallback);
   }
}
