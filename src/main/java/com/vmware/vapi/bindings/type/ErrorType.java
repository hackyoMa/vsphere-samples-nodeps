package com.vmware.vapi.bindings.type;

import java.util.List;
import java.util.Map;

public class ErrorType extends StructType implements Type {
   public ErrorType(String name, Map<String, Type> fields, Class<?> bindingClass, Map<String, StructType.FieldNameDetails> fieldNameDetails) {
      super(name, fields, bindingClass, (List)null, false, (List)null, fieldNameDetails);
   }

   public void accept(TypeVisitor visitor) {
      visitor.visit(this);
   }
}
