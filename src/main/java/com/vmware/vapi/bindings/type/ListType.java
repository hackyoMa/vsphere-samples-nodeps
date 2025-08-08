package com.vmware.vapi.bindings.type;

public class ListType implements Type {
   private final Type elementType;

   public ListType(Type elementType) {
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
