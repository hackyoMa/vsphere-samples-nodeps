package com.vmware.vapi.data;

import com.vmware.vapi.Message;
import com.vmware.vapi.MessageFactory;
import java.util.LinkedList;
import java.util.List;

public class OpaqueDefinition extends DataDefinition {
   private static OpaqueDefinition instance = new OpaqueDefinition();

   private OpaqueDefinition() {
   }

   public static OpaqueDefinition getInstance() {
      return instance;
   }

   public DataType getType() {
      return DataType.OPAQUE;
   }

   public List<Message> validate(DataValue value) {
      List<Message> errors = new LinkedList();
      if (value != null) {
         return errors;
      } else {
         errors.add(MessageFactory.getMessage("vapi.data.opaque.definition.null.value"));
         return errors;
      }
   }

   public String toString() {
      return "Opaque";
   }

   public void accept(DefinitionVisitor visitor) {
      visitor.visit(this);
   }
}
