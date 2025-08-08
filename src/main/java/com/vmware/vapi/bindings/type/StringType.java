package com.vmware.vapi.bindings.type;

public class StringType implements Type {
   public void accept(TypeVisitor visitor) {
      visitor.visit(this);
   }
}
