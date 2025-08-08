package com.vmware.vapi.bindings.type;

public final class AnyErrorType implements Type {
   public void accept(TypeVisitor visitor) {
      visitor.visit(this);
   }
}
