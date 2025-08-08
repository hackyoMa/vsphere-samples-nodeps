package com.vmware.vapi.bindings;

import com.vmware.vapi.data.ErrorValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import org.apache.commons.lang.Validate;

public final class UnresolvedError extends ApiError {
   private final ErrorValue errorValue;

   public UnresolvedError(ErrorValue errorValue) {
      Validate.notNull(errorValue);
      this.errorValue = errorValue;
   }

   public ErrorValue _getDataValue() {
      return this.errorValue;
   }

   public boolean _hasTypeNameOf(Class<? extends Structure> clazz) {
      return BindingsUtil.hasTypeNameOf(this.errorValue, clazz);
   }

   public <T extends Structure> T _convertTo(Class<T> clazz) {
      return BindingsUtil.convertTo(this, clazz);
   }

   public String _getCanonicalName() {
      return this.errorValue.getName();
   }
}
