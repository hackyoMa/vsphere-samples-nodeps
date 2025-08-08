package com.vmware.vapi.data;

public interface ValueVisitor {
   void visit(VoidValue var1);

   void visit(BooleanValue var1);

   void visit(IntegerValue var1);

   void visit(DoubleValue var1);

   void visit(StringValue var1);

   void visit(SecretValue var1);

   void visit(BlobValue var1);

   void visit(OptionalValue var1);

   void visit(ListValue var1);

   void visit(StructValue var1);
}
