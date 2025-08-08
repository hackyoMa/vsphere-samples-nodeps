package com.vmware.vapi.data;

public enum DataType {
   VOID("VOID"),
   INTEGER("INTEGER"),
   DOUBLE("DOUBLE"),
   BOOLEAN("BOOLEAN"),
   BLOB("BINARY"),
   STRING("STRING"),
   ERROR("ERROR"),
   OPTIONAL("OPTIONAL"),
   LIST("LIST"),
   STRUCTURE("STRUCTURE"),
   OPAQUE("OPAQUE"),
   SECRET("SECRET"),
   STRUCTURE_REF("STRUCTURE_REF"),
   DYNAMIC_STRUCTURE("DYNAMIC_STRUCTURE"),
   ANY_ERROR("ANY_ERROR");

   private final String typeName;

   private DataType(String typeName) {
      this.typeName = typeName;
   }

   public String getValue() {
      return this.typeName;
   }

   public int getIntValue() {
      return this.ordinal();
   }
}
