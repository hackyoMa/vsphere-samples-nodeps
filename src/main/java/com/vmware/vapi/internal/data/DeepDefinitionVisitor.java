package com.vmware.vapi.internal.data;

import com.vmware.vapi.data.AnyErrorDefinition;
import com.vmware.vapi.data.BlobDefinition;
import com.vmware.vapi.data.BooleanDefinition;
import com.vmware.vapi.data.DataDefinition;
import com.vmware.vapi.data.DefinitionVisitor;
import com.vmware.vapi.data.DoubleDefinition;
import com.vmware.vapi.data.DynamicStructDefinition;
import com.vmware.vapi.data.IntegerDefinition;
import com.vmware.vapi.data.ListDefinition;
import com.vmware.vapi.data.OpaqueDefinition;
import com.vmware.vapi.data.OptionalDefinition;
import com.vmware.vapi.data.SecretDefinition;
import com.vmware.vapi.data.StringDefinition;
import com.vmware.vapi.data.StructDefinition;
import com.vmware.vapi.data.StructRefDefinition;
import com.vmware.vapi.data.VoidDefinition;
import java.util.Iterator;

public class DeepDefinitionVisitor implements DefinitionVisitor {
   public void visit(VoidDefinition def) {
   }

   public void visit(BooleanDefinition def) {
   }

   public void visit(IntegerDefinition def) {
   }

   public void visit(DoubleDefinition def) {
   }

   public void visit(StringDefinition def) {
   }

   public void visit(BlobDefinition def) {
   }

   public void visit(OptionalDefinition def) {
      def.getElementType().accept(this);
   }

   public void visit(ListDefinition def) {
      def.getElementType().accept(this);
   }

   public void visit(StructDefinition def) {
      Iterator i$ = def.getFieldNames().iterator();

      while(i$.hasNext()) {
         String field = (String)i$.next();
         DataDefinition fieldDef = def.getField(field);
         fieldDef.accept(this);
      }

   }

   public void visit(OpaqueDefinition def) {
   }

   public void visit(SecretDefinition def) {
   }

   public void visit(StructRefDefinition def) {
      StructDefinition target = def.getTarget();
      if (target != null) {
         target.accept(this);
      }

   }

   public void visit(DynamicStructDefinition def) {
   }

   public void visit(AnyErrorDefinition def) {
   }
}
