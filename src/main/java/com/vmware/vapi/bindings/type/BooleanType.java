package com.vmware.vapi.bindings.type;

public class BooleanType implements Type {
   public void accept(TypeVisitor visitor) {
      visitor.visit(this);
   }
}
