package com.vmware.vapi.data;

import java.util.Map;

public class ErrorDefinition extends StructDefinition {
   public ErrorDefinition(String name, Map<String, DataDefinition> fields) {
      super(name, fields);
   }

   public DataType getType() {
      return DataType.ERROR;
   }

   public ErrorValue newInstance() {
      return new ErrorValue(this.getName());
   }
}
