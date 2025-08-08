package com.vmware.vmc.orgs.sddcs.networks.edges.nat.config;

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
import com.vmware.vmc.model.NatRules;
import com.vmware.vmc.model.Nsxnatrule;
import java.util.Arrays;

public class RulesStub extends Stub implements Rules {
   public RulesStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vmc.orgs.sddcs.networks.edges.nat.config.rules"), config);
   }

   public RulesStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public void add(String org, String sddc, String edgeId, NatRules natRules) {
      this.add(org, sddc, edgeId, natRules, (InvocationConfig)null);
   }

   public void add(String org, String sddc, String edgeId, NatRules natRules, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(RulesDefinitions.__addInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      strBuilder.addStructField("edge_id", edgeId);
      strBuilder.addStructField("nat_rules", natRules);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "add"), strBuilder, RulesDefinitions.__addInput, RulesDefinitions.__addOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidRequest;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig);
   }

   public void add(String org, String sddc, String edgeId, NatRules natRules, AsyncCallback<Void> asyncCallback) {
      this.add(org, sddc, edgeId, natRules, asyncCallback, (InvocationConfig)null);
   }

   public void add(String org, String sddc, String edgeId, NatRules natRules, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(RulesDefinitions.__addInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      strBuilder.addStructField("edge_id", edgeId);
      strBuilder.addStructField("nat_rules", natRules);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "add"), strBuilder, RulesDefinitions.__addInput, RulesDefinitions.__addOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidRequest;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig, asyncCallback);
   }

   public void delete(String org, String sddc, String edgeId, long ruleId) {
      this.delete(org, sddc, edgeId, ruleId, (InvocationConfig)null);
   }

   public void delete(String org, String sddc, String edgeId, long ruleId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(RulesDefinitions.__deleteInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      strBuilder.addStructField("edge_id", edgeId);
      strBuilder.addStructField("rule_id", ruleId);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "delete"), strBuilder, RulesDefinitions.__deleteInput, RulesDefinitions.__deleteOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidRequest;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig);
   }

   public void delete(String org, String sddc, String edgeId, long ruleId, AsyncCallback<Void> asyncCallback) {
      this.delete(org, sddc, edgeId, ruleId, asyncCallback, (InvocationConfig)null);
   }

   public void delete(String org, String sddc, String edgeId, long ruleId, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(RulesDefinitions.__deleteInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      strBuilder.addStructField("edge_id", edgeId);
      strBuilder.addStructField("rule_id", ruleId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "delete"), strBuilder, RulesDefinitions.__deleteInput, RulesDefinitions.__deleteOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidRequest;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig, asyncCallback);
   }

   public void update(String org, String sddc, String edgeId, long ruleId, Nsxnatrule nsxnatrule) {
      this.update(org, sddc, edgeId, ruleId, nsxnatrule, (InvocationConfig)null);
   }

   public void update(String org, String sddc, String edgeId, long ruleId, Nsxnatrule nsxnatrule, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(RulesDefinitions.__updateInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      strBuilder.addStructField("edge_id", edgeId);
      strBuilder.addStructField("rule_id", ruleId);
      strBuilder.addStructField("nsxnatrule", nsxnatrule);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "update"), strBuilder, RulesDefinitions.__updateInput, RulesDefinitions.__updateOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidRequest;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig);
   }

   public void update(String org, String sddc, String edgeId, long ruleId, Nsxnatrule nsxnatrule, AsyncCallback<Void> asyncCallback) {
      this.update(org, sddc, edgeId, ruleId, nsxnatrule, asyncCallback, (InvocationConfig)null);
   }

   public void update(String org, String sddc, String edgeId, long ruleId, Nsxnatrule nsxnatrule, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(RulesDefinitions.__updateInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      strBuilder.addStructField("edge_id", edgeId);
      strBuilder.addStructField("rule_id", ruleId);
      strBuilder.addStructField("nsxnatrule", nsxnatrule);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "update"), strBuilder, RulesDefinitions.__updateInput, RulesDefinitions.__updateOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidRequest;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig, asyncCallback);
   }
}
