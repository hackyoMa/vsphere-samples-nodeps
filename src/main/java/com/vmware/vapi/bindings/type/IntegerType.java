package com.vmware.vapi.bindings.type;

public class IntegerType implements Type {
   public void accept(TypeVisitor visitor) {
      visitor.visit(this);
   }
}
