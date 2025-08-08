package com.vmware.vapi.bindings.type;

public class DoubleType implements Type {
   public void accept(TypeVisitor visitor) {
      visitor.visit(this);
   }
}
