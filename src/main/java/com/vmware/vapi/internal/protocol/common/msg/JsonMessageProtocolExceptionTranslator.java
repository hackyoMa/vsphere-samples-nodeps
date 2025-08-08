package com.vmware.vapi.internal.protocol.common.msg;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.vmware.vapi.CoreException;
import com.vmware.vapi.client.exception.MessageProtocolException;
import com.vmware.vapi.client.exception.TransportProtocolException;
import com.vmware.vapi.internal.common.exception.ExceptionTranslatorBase;
import com.vmware.vapi.internal.protocol.common.json.JsonInvalidDataValueException;
import com.vmware.vapi.internal.protocol.common.json.JsonInvalidMethodException;
import com.vmware.vapi.internal.protocol.common.json.JsonInvalidMethodParamsException;
import java.io.IOException;

public class JsonMessageProtocolExceptionTranslator extends ExceptionTranslatorBase {
   public static RuntimeException translate(Exception e) {
      if (!(e instanceof JsonInvalidDataValueException) && !(e instanceof JsonInvalidMethodException) && !(e instanceof JsonInvalidMethodParamsException) && !(e instanceof JsonProcessingException) && !(e instanceof CoreException)) {
         if (e instanceof IOException) {
            return fixStackTrace(new TransportProtocolException(e.getMessage(), e));
         } else {
            return e instanceof RuntimeException ? (RuntimeException)e : new RuntimeException(e.getMessage(), e);
         }
      } else {
         return fixStackTrace(new MessageProtocolException(e.getMessage(), e));
      }
   }
}
