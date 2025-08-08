package com.vmware.vapi.data;

public class BooleanDefinition extends DataDefinition {
   private static BooleanDefinition instance = new BooleanDefinition();

   private BooleanDefinition() {
   }

   public static BooleanDefinition getInstance() {
      return instance;
   }

   public DataType getType() {
      return DataType.BOOLEAN;
   }

   public String toString() {
      return "Boolean";
   }

   public void accept(DefinitionVisitor visitor) {
      visitor.visit(this);
   }
}
