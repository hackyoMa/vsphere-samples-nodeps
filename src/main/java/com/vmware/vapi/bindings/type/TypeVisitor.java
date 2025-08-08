package com.vmware.vapi.bindings.type;

public interface TypeVisitor {
   void visit(VoidType var1);

   void visit(IntegerType var1);

   void visit(DoubleType var1);

   void visit(StringType var1);

   void visit(BooleanType var1);

   void visit(BinaryType var1);

   void visit(DateTimeType var1);

   void visit(UriType var1);

   void visit(OptionalType var1);

   void visit(ListType var1);

   void visit(StructType var1);

   void visit(OpaqueType var1);

   void visit(SecretType var1);

   void visit(TypeReference<? extends Type> var1);

   void visit(EnumType var1);

   void visit(ErrorType var1);

   void visit(IdType var1);

   void visit(SetType var1);

   void visit(MapType var1);

   void visit(DynamicStructType var1);

   void visit(AnyErrorType var1);
}
