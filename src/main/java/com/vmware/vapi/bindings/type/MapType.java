package com.vmware.vapi.bindings.type;

import org.apache.commons.lang.Validate;

public class MapType implements Type {
   private final Type keyType;
   private final Type valueType;

   public MapType(Type keyType, Type valueType) {
      Validate.notNull(keyType);
      Validate.notNull(valueType);
      this.keyType = keyType;
      this.valueType = valueType;
   }

   public Type getKeyType() {
      return this.keyType;
   }

   public Type getValueType() {
      return this.valueType;
   }

   public void accept(TypeVisitor visitor) {
      visitor.visit(this);
   }
}
