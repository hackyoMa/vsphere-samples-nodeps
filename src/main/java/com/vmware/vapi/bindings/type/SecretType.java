package com.vmware.vapi.bindings.type;

public class SecretType implements Type {
   public void accept(TypeVisitor visitor) {
      visitor.visit(this);
   }
}
