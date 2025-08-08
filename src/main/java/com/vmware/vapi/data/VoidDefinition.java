package com.vmware.vapi.data;

public class VoidDefinition extends DataDefinition {
   private static VoidDefinition instance = new VoidDefinition();

   private VoidDefinition() {
   }

   public static VoidDefinition getInstance() {
      return instance;
   }

   public DataType getType() {
      return DataType.VOID;
   }

   public String toString() {
      return "Void";
   }

   public void accept(DefinitionVisitor visitor) {
      visitor.visit(this);
   }
}
