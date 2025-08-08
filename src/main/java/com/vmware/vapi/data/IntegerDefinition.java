package com.vmware.vapi.data;

public class IntegerDefinition extends DataDefinition {
   private static final IntegerDefinition INSTANCE = new IntegerDefinition();

   private IntegerDefinition() {
   }

   public static IntegerDefinition getInstance() {
      return INSTANCE;
   }

   public DataType getType() {
      return DataType.INTEGER;
   }

   public String toString() {
      return "Integer";
   }

   public void accept(DefinitionVisitor visitor) {
      visitor.visit(this);
   }
}
