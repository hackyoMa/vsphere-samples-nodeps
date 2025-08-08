package com.vmware.vapi.bindings.type;

public class OptionalType implements Type {
   private final Type elementType;

   public OptionalType(Type elementType) {
      if (elementType == null) {
         throw new NullPointerException();
      } else {
         this.elementType = elementType;
      }
   }

   public Type getElementType() {
      return this.elementType;
   }

   public void accept(TypeVisitor visitor) {
      visitor.visit(this);
   }
}
