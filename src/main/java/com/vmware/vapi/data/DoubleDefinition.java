package com.vmware.vapi.data;

public class DoubleDefinition extends DataDefinition {
   private static DoubleDefinition instance = new DoubleDefinition();

   private DoubleDefinition() {
   }

   public static DoubleDefinition getInstance() {
      return instance;
   }

   public DataType getType() {
      return DataType.DOUBLE;
   }

   public String toString() {
      return "Double";
   }

   public void accept(DefinitionVisitor visitor) {
      visitor.visit(this);
   }
}
