package com.vmware.vapi.bindings.type;

import org.apache.commons.lang.Validate;

public class EnumType implements Type {
   private final Class<?> bindingClass;
   private final String name;

   public EnumType(String name, Class<?> bindingClass) {
      Validate.notNull(name);
      Validate.notNull(bindingClass);
      this.bindingClass = bindingClass;
      this.name = name;
   }

   public Class<?> getBindingClass() {
      return this.bindingClass;
   }

   public String getName() {
      return this.name;
   }

   public void accept(TypeVisitor visitor) {
      visitor.visit(this);
   }
}
