package com.vmware.vapi.internal.common.exception;

import com.vmware.vapi.client.exception.ClientException;

public abstract class ExceptionTranslatorBase {
   public static ClientException fixStackTrace(ClientException e) {
      StackTraceElement[] stackTrace = e.getStackTrace();
      StackTraceElement[] newStackTrace = new StackTraceElement[stackTrace.length - 1];

      for(int i = 1; i < stackTrace.length; ++i) {
         newStackTrace[i - 1] = stackTrace[i];
      }

      e.setStackTrace(newStackTrace);
      return e;
   }
}
