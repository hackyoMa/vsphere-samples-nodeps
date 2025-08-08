package com.vmware.vapi.internal.protocol.client.rpc.http;

import com.vmware.vapi.core.ExecutionContext;
import com.vmware.vapi.core.MethodResult;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.internal.protocol.client.rpc.HttpRequest;
import com.vmware.vapi.internal.protocol.client.rpc.HttpResponse;
import com.vmware.vapi.protocol.client.http.RequestPreProcessor;
import com.vmware.vapi.protocol.client.http.ResponsePostProcessor;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.lang.Validate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ProcessorManager implements ResponsePostProcessor, RequestPreProcessor {
   private static final Logger LOGGER = LoggerFactory.getLogger(ProcessorManager.class);
   private List<RequestPreProcessor> preProcessors = Collections.emptyList();
   private List<ResponsePostProcessor> postProcessors = Collections.emptyList();

   public void setPreProcessors(List<RequestPreProcessor> processors) {
      Validate.notNull(processors);
      this.preProcessors = processors;
   }

   public void setPostProcessors(List<ResponsePostProcessor> processors) {
      Validate.notNull(processors);
      this.postProcessors = processors;
   }

   public HttpRequest handle(String serviceId, String operationId, HttpRequest request, DataValue params, ExecutionContext executionContext) {
      Iterator i$ = this.preProcessors.iterator();

      while(i$.hasNext()) {
         RequestPreProcessor processor = (RequestPreProcessor)i$.next();

         try {
            request = processor.handle(serviceId, operationId, request, params, executionContext);
         } catch (Exception var9) {
            if (LOGGER.isErrorEnabled()) {
               LOGGER.error((String)("ResponsePostProcessor " + processor + " threw an exception"), (Throwable)var9);
            }
         }
      }

      return request;
   }

   public MethodResult handle(String serviceId, String operationId, MethodResult result, HttpResponse response) {
      Iterator i$ = this.postProcessors.iterator();

      while(i$.hasNext()) {
         ResponsePostProcessor processor = (ResponsePostProcessor)i$.next();

         try {
            result = processor.handle(serviceId, operationId, result, response);
         } catch (Exception var8) {
            if (LOGGER.isErrorEnabled()) {
               LOGGER.error((String)("ResponsePostProcessor " + processor + " threw an exception"), (Throwable)var8);
            }
         }
      }

      return result;
   }
}
