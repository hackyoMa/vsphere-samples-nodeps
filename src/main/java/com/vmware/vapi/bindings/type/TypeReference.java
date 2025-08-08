package com.vmware.vapi.bindings.type;

public abstract class TypeReference<T extends Type> implements Type {
   public void accept(TypeVisitor visitor) {
      visitor.visit(this);
   }

   public abstract T resolve();
}
