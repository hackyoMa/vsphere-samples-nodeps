package com.vmware.vmc.orgs.sddcs.networks;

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
import com.vmware.vmc.model.DataPageSddcNetwork;
import com.vmware.vmc.model.SddcNetwork;
import java.util.Arrays;

public class LogicalStub extends Stub implements Logical {
   public LogicalStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vmc.orgs.sddcs.networks.logical"), config);
   }

   public LogicalStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public void create(String org, String sddc, SddcNetwork sddcNetwork) {
      this.create(org, sddc, sddcNetwork, (InvocationConfig)null);
   }

   public void create(String org, String sddc, SddcNetwork sddcNetwork, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LogicalDefinitions.__createInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      strBuilder.addStructField("sddc_network", sddcNetwork);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "create"), strBuilder, LogicalDefinitions.__createInput, LogicalDefinitions.__createOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public void create(String org, String sddc, SddcNetwork sddcNetwork, AsyncCallback<Void> asyncCallback) {
      this.create(org, sddc, sddcNetwork, asyncCallback, (InvocationConfig)null);
   }

   public void create(String org, String sddc, SddcNetwork sddcNetwork, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LogicalDefinitions.__createInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      strBuilder.addStructField("sddc_network", sddcNetwork);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "create"), strBuilder, LogicalDefinitions.__createInput, LogicalDefinitions.__createOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public void delete(String org, String sddc, String networkId) {
      this.delete(org, sddc, networkId, (InvocationConfig)null);
   }

   public void delete(String org, String sddc, String networkId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LogicalDefinitions.__deleteInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      strBuilder.addStructField("network_id", networkId);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "delete"), strBuilder, LogicalDefinitions.__deleteInput, LogicalDefinitions.__deleteOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public void delete(String org, String sddc, String networkId, AsyncCallback<Void> asyncCallback) {
      this.delete(org, sddc, networkId, asyncCallback, (InvocationConfig)null);
   }

   public void delete(String org, String sddc, String networkId, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LogicalDefinitions.__deleteInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      strBuilder.addStructField("network_id", networkId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "delete"), strBuilder, LogicalDefinitions.__deleteInput, LogicalDefinitions.__deleteOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public SddcNetwork get(String org, String sddc, String networkId) {
      return this.get(org, sddc, networkId, (InvocationConfig)null);
   }

   public SddcNetwork get(String org, String sddc, String networkId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LogicalDefinitions.__getInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      strBuilder.addStructField("network_id", networkId);
      SddcNetwork result = null;
      result = (SddcNetwork)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, LogicalDefinitions.__getInput, LogicalDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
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
      return result;
   }

   public void get(String org, String sddc, String networkId, AsyncCallback<SddcNetwork> asyncCallback) {
      this.get(org, sddc, networkId, asyncCallback, (InvocationConfig)null);
   }

   public void get(String org, String sddc, String networkId, AsyncCallback<SddcNetwork> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LogicalDefinitions.__getInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      strBuilder.addStructField("network_id", networkId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, LogicalDefinitions.__getInput, LogicalDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public DataPageSddcNetwork get0(String org, String sddc, Long pageSize, Long startIndex, String prevSddcNetworkId, Boolean sortOrderAscending) {
      return this.get0(org, sddc, pageSize, startIndex, prevSddcNetworkId, sortOrderAscending, (InvocationConfig)null);
   }

   public DataPageSddcNetwork get0(String org, String sddc, Long pageSize, Long startIndex, String prevSddcNetworkId, Boolean sortOrderAscending, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LogicalDefinitions.__get0Input, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      strBuilder.addStructField("page_size", pageSize);
      strBuilder.addStructField("start_index", startIndex);
      strBuilder.addStructField("prev_sddc_network_id", prevSddcNetworkId);
      strBuilder.addStructField("sort_order_ascending", sortOrderAscending);
      DataPageSddcNetwork result = null;
      result = (DataPageSddcNetwork)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get_0"), strBuilder, LogicalDefinitions.__get0Input, LogicalDefinitions.__get0Output, Arrays.asList(new TypeReference<StructType>() {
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
      return result;
   }

   public void get0(String org, String sddc, Long pageSize, Long startIndex, String prevSddcNetworkId, Boolean sortOrderAscending, AsyncCallback<DataPageSddcNetwork> asyncCallback) {
      this.get0(org, sddc, pageSize, startIndex, prevSddcNetworkId, sortOrderAscending, asyncCallback, (InvocationConfig)null);
   }

   public void get0(String org, String sddc, Long pageSize, Long startIndex, String prevSddcNetworkId, Boolean sortOrderAscending, AsyncCallback<DataPageSddcNetwork> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LogicalDefinitions.__get0Input, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      strBuilder.addStructField("page_size", pageSize);
      strBuilder.addStructField("start_index", startIndex);
      strBuilder.addStructField("prev_sddc_network_id", prevSddcNetworkId);
      strBuilder.addStructField("sort_order_ascending", sortOrderAscending);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get_0"), strBuilder, LogicalDefinitions.__get0Input, LogicalDefinitions.__get0Output, Arrays.asList(new TypeReference<StructType>() {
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

   public void update(String org, String sddc, String networkId, SddcNetwork sddcNetwork) {
      this.update(org, sddc, networkId, sddcNetwork, (InvocationConfig)null);
   }

   public void update(String org, String sddc, String networkId, SddcNetwork sddcNetwork, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LogicalDefinitions.__updateInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      strBuilder.addStructField("network_id", networkId);
      strBuilder.addStructField("sddc_network", sddcNetwork);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "update"), strBuilder, LogicalDefinitions.__updateInput, LogicalDefinitions.__updateOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public void update(String org, String sddc, String networkId, SddcNetwork sddcNetwork, AsyncCallback<Void> asyncCallback) {
      this.update(org, sddc, networkId, sddcNetwork, asyncCallback, (InvocationConfig)null);
   }

   public void update(String org, String sddc, String networkId, SddcNetwork sddcNetwork, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LogicalDefinitions.__updateInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      strBuilder.addStructField("network_id", networkId);
      strBuilder.addStructField("sddc_network", sddcNetwork);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "update"), strBuilder, LogicalDefinitions.__updateInput, LogicalDefinitions.__updateOutput, Arrays.asList(new TypeReference<StructType>() {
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
