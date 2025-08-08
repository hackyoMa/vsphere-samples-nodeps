package com.vmware.vapi.data;

import java.util.Iterator;

public class ErrorValue extends StructValue {
   private static final long serialVersionUID = 1L;

   public ErrorValue(String name) {
      super(name);
   }

   public DataType getType() {
      return DataType.ERROR;
   }

   public ErrorValue copy() {
      ErrorValue result = new ErrorValue(this.getName());
      Iterator i$ = this.getFieldNames().iterator();

      while(i$.hasNext()) {
         String field = (String)i$.next();
         result.setField(field, this.getField(field).copy());
      }

      return result;
   }
}
