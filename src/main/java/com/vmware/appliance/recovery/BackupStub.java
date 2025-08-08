package com.vmware.appliance.recovery;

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

public class BackupStub extends Stub implements Backup {
   public BackupStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.appliance.recovery.backup"), config);
   }

   public BackupStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public BackupTypes.ReturnResult validate(BackupTypes.BackupRequest piece) {
      return this.validate(piece, (InvocationConfig)null);
   }

   public BackupTypes.ReturnResult validate(BackupTypes.BackupRequest piece, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(BackupDefinitions.__validateInput, this.converter);
      strBuilder.addStructField("piece", piece);
      BackupTypes.ReturnResult result = null;
      result = (BackupTypes.ReturnResult)this.invokeMethod(new MethodIdentifier(this.ifaceId, "validate"), strBuilder, BackupDefinitions.__validateInput, BackupDefinitions.__validateOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.featureInUse;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void validate(BackupTypes.BackupRequest piece, AsyncCallback<BackupTypes.ReturnResult> asyncCallback) {
      this.validate(piece, asyncCallback, (InvocationConfig)null);
   }

   public void validate(BackupTypes.BackupRequest piece, AsyncCallback<BackupTypes.ReturnResult> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(BackupDefinitions.__validateInput, this.converter);
      strBuilder.addStructField("piece", piece);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "validate"), strBuilder, BackupDefinitions.__validateInput, BackupDefinitions.__validateOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.featureInUse;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }
}
