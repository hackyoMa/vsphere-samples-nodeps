package com.vmware.vapi.data;

public class BlobDefinition extends DataDefinition {
   private static BlobDefinition instance = new BlobDefinition();

   private BlobDefinition() {
   }

   public static BlobDefinition getInstance() {
      return instance;
   }

   public DataType getType() {
      return DataType.BLOB;
   }

   public String toString() {
      return "BLOB";
   }

   public void accept(DefinitionVisitor visitor) {
      visitor.visit(this);
   }
}
