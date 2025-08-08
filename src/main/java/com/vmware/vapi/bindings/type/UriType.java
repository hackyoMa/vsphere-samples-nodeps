package com.vmware.vapi.bindings.type;

public class UriType implements Type {
   public void accept(TypeVisitor visitor) {
      visitor.visit(this);
   }
}
