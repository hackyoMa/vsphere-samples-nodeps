package com.vmware.vapi.bindings.type;

import org.apache.commons.lang.Validate;

public class SetType implements Type {
   private final Type elementType;

   public SetType(Type elementType) {
      Validate.notNull(elementType);
      this.elementType = elementType;
   }

   public Type getElementType() {
      return this.elementType;
   }

   public void accept(TypeVisitor visitor) {
      visitor.visit(this);
   }
}
