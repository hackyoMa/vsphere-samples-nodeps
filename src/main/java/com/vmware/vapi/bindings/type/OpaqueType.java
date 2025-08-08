package com.vmware.vapi.bindings.type;

public class OpaqueType implements Type {
   public void accept(TypeVisitor visitor) {
      visitor.visit(this);
   }
}
