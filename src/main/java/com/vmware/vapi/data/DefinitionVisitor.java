package com.vmware.vapi.data;

public interface DefinitionVisitor {
   void visit(VoidDefinition var1);

   void visit(BooleanDefinition var1);

   void visit(IntegerDefinition var1);

   void visit(DoubleDefinition var1);

   void visit(StringDefinition var1);

   void visit(BlobDefinition var1);

   void visit(OptionalDefinition var1);

   void visit(ListDefinition var1);

   void visit(StructDefinition var1);

   void visit(OpaqueDefinition var1);

   void visit(SecretDefinition var1);

   void visit(StructRefDefinition var1);

   void visit(DynamicStructDefinition var1);

   void visit(AnyErrorDefinition var1);
}
