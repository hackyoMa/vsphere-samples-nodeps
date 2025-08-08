package com.vmware.vapi.metadata.cli;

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

public class CommandStub extends Stub implements Command {
   public CommandStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vapi.metadata.cli.command"), config);
   }

   public CommandStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public List<CommandTypes.Identity> list(String path) {
      return this.list(path, (InvocationConfig)null);
   }

   public List<CommandTypes.Identity> list(String path, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(CommandDefinitions.__listInput, this.converter);
      strBuilder.addStructField("path", path);
      List<CommandTypes.Identity> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, CommandDefinitions.__listInput, CommandDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig);
      return result;
   }

   public void list(String path, AsyncCallback<List<CommandTypes.Identity>> asyncCallback) {
      this.list(path, asyncCallback, (InvocationConfig)null);
   }

   public void list(String path, AsyncCallback<List<CommandTypes.Identity>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(CommandDefinitions.__listInput, this.converter);
      strBuilder.addStructField("path", path);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, CommandDefinitions.__listInput, CommandDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig, asyncCallback);
   }

   public CommandTypes.Info get(CommandTypes.Identity identity) {
      return this.get(identity, (InvocationConfig)null);
   }

   public CommandTypes.Info get(CommandTypes.Identity identity, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(CommandDefinitions.__getInput, this.converter);
      strBuilder.addStructField("identity", identity);
      CommandTypes.Info result = null;
      result = (CommandTypes.Info)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, CommandDefinitions.__getInput, CommandDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig);
      return result;
   }

   public void get(CommandTypes.Identity identity, AsyncCallback<CommandTypes.Info> asyncCallback) {
      this.get(identity, asyncCallback, (InvocationConfig)null);
   }

   public void get(CommandTypes.Identity identity, AsyncCallback<CommandTypes.Info> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(CommandDefinitions.__getInput, this.converter);
      strBuilder.addStructField("identity", identity);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, CommandDefinitions.__getInput, CommandDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig, asyncCallback);
   }

   public String fingerprint() {
      return this.fingerprint((InvocationConfig)null);
   }

   public String fingerprint(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(CommandDefinitions.__fingerprintInput, this.converter);
      String result = null;
      result = (String)this.invokeMethod(new MethodIdentifier(this.ifaceId, "fingerprint"), strBuilder, CommandDefinitions.__fingerprintInput, CommandDefinitions.__fingerprintOutput, (Collection)null, invocationConfig);
      return result;
   }

   public void fingerprint(AsyncCallback<String> asyncCallback) {
      this.fingerprint(asyncCallback, (InvocationConfig)null);
   }

   public void fingerprint(AsyncCallback<String> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(CommandDefinitions.__fingerprintInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "fingerprint"), strBuilder, CommandDefinitions.__fingerprintInput, CommandDefinitions.__fingerprintOutput, (Collection)null, invocationConfig, asyncCallback);
   }
}
