package com.vmware.vapi.data;

public class SecretDefinition extends DataDefinition {
   private static SecretDefinition instance = new SecretDefinition();

   private SecretDefinition() {
   }

   public static SecretDefinition getInstance() {
      return instance;
   }

   public DataType getType() {
      return DataType.SECRET;
   }

   public String toString() {
      return "Secret";
   }

   public void accept(DefinitionVisitor visitor) {
      visitor.visit(this);
   }
}
