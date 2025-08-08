package com.vmware.vapi.bindings.type;

public class BinaryType implements Type {
   public void accept(TypeVisitor visitor) {
      visitor.visit(this);
   }
}
