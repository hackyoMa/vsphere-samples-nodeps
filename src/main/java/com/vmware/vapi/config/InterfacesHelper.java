package com.vmware.vapi.config;

import com.vmware.vapi.core.ApiProvider;
import com.vmware.vapi.core.ApiProviderStub;
import com.vmware.vapi.core.ExecutionContext;
import com.vmware.vapi.core.InterfaceIdentifier;
import com.vmware.vapi.internal.provider.introspection.ApiIntrospectionStubImpl;
import com.vmware.vapi.protocol.ProtocolConnection;
import com.vmware.vapi.provider.introspection.ApiIntrospectionStub;
import com.vmware.vapi.provider.local.LocalProvider;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class InterfacesHelper {
   static final Logger logger = LoggerFactory.getLogger(InterfacesHelper.class);

   public Map<String, ApiProvider> buildInterfacesMap(LocalProvider localProvider) {
      logger.debug("Adding local interfaces.");
      Map<String, ApiProvider> result = new HashMap();
      Set<InterfaceIdentifier> localInterfaces = localProvider.getInterfaceIdentifiers((ExecutionContext)null);
      Iterator i$ = localInterfaces.iterator();

      while(i$.hasNext()) {
         InterfaceIdentifier interfaceIdentifier = (InterfaceIdentifier)i$.next();
         result.put(interfaceIdentifier.toString(), localProvider);
      }

      return result;
   }

   public Map<String, ApiProvider> buildInterfacesMap(ApiProvider apiProvider) {
      Map<String, ApiProvider> result = new HashMap();
      ApiIntrospectionStub introspectionService = new ApiIntrospectionStubImpl(apiProvider);
      Set<InterfaceIdentifier> interfaces = introspectionService.getInterfaceIdentifiers();
      Iterator i$ = interfaces.iterator();

      while(i$.hasNext()) {
         InterfaceIdentifier interfaceIdentifier = (InterfaceIdentifier)i$.next();
         result.put(interfaceIdentifier.toString(), apiProvider);
      }

      return result;
   }

   public Map<String, ApiProvider> buildInterfacesMap(ProtocolConnection protocolConnection) {
      ApiProvider provider = protocolConnection.getApiProvider();
      ApiProviderStub stub = protocolConnection.getApiProviderStub();
      Map<String, ApiProvider> result = new HashMap();
      Iterator i$ = stub.getInterfaceIdentifiers().iterator();

      while(i$.hasNext()) {
         InterfaceIdentifier id = (InterfaceIdentifier)i$.next();
         result.put(id.getName(), provider);
      }

      return result;
   }
}
