package com.vmware.vapi.internal.protocol.client.rest;

import com.vmware.vapi.internal.bindings.OperationDef;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.commons.lang.Validate;

public class BindingsOperationRestMetadataProvider implements OperationRestMetadataProvider {
   private final Map<String, BindingsOperationRestMetadata> metadataPerOp = new HashMap();

   public BindingsOperationRestMetadataProvider(List<OperationDef> operationDefs) {
      Validate.notNull(operationDefs);
      Iterator i$ = operationDefs.iterator();

      while(i$.hasNext()) {
         OperationDef oper = (OperationDef)i$.next();
         this.metadataPerOp.put(oper.getOperationId(), new BindingsOperationRestMetadata(oper));
      }

   }

   public OperationRestMetadata getRestMetadata(String serviceId, String operationId) {
      return (OperationRestMetadata)this.metadataPerOp.get(operationId);
   }
}
