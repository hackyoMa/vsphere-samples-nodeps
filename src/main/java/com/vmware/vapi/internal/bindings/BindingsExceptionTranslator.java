package com.vmware.vapi.internal.bindings;

import com.vmware.vapi.bindings.convert.ConverterException;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.ConstraintValidationException;
import com.vmware.vapi.internal.common.exception.ExceptionTranslatorBase;

public class BindingsExceptionTranslator extends ExceptionTranslatorBase {
   public static RuntimeException translate(Exception e) {
      if (!(e instanceof ConverterException) && !(e instanceof ConstraintValidationException)) {
         return e instanceof RuntimeException ? (RuntimeException)e : new RuntimeException(e.getMessage(), e);
      } else {
         return fixStackTrace(new BindingsException(e.getMessage(), e));
      }
   }
}
