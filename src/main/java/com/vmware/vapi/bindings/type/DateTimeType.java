package com.vmware.vapi.bindings.type;

public class DateTimeType implements Type {
   public void accept(TypeVisitor visitor) {
      visitor.visit(this);
   }
}
