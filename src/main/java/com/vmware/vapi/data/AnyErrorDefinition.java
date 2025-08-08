package com.vmware.vapi.data;

import com.vmware.vapi.Message;
import com.vmware.vapi.MessageFactory;
import java.util.LinkedList;
import java.util.List;

public class AnyErrorDefinition extends DataDefinition {
   private static final AnyErrorDefinition INSTANCE = new AnyErrorDefinition();

   public static AnyErrorDefinition getInstance() {
      return INSTANCE;
   }

   private AnyErrorDefinition() {
   }

   public DataType getType() {
      return DataType.ANY_ERROR;
   }

   public List<Message> validate(DataValue value) {
      List<Message> result = new LinkedList();
      if (value == null) {
         result.add(MessageFactory.getMessage("vapi.data.validate.mismatch", this.getType().toString(), "null"));
      } else if (value.getType() != DataType.ERROR) {
         result.add(MessageFactory.getMessage("vapi.data.validate.mismatch", this.getType().toString(), value.getType().toString()));
      }

      return result;
   }

   public void accept(DefinitionVisitor visitor) {
      visitor.visit(this);
   }
}
