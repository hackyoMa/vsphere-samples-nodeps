package com.vmware.vapi.data;

public class StringDefinition extends DataDefinition {
   private static StringDefinition instance = new StringDefinition();

   private StringDefinition() {
   }

   public static StringDefinition getInstance() {
      return instance;
   }

   public DataType getType() {
      return DataType.STRING;
   }

   public String toString() {
      return "String";
   }

   public void accept(DefinitionVisitor visitor) {
      visitor.visit(this);
   }
}
