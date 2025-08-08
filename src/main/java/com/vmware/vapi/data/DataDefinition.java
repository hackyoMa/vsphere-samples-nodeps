package com.vmware.vapi.data;

import com.vmware.vapi.Message;
import com.vmware.vapi.MessageFactory;
import java.util.LinkedList;
import java.util.List;

public abstract class DataDefinition {
   protected DataDefinition() {
   }

   public abstract DataType getType();

   public abstract void accept(DefinitionVisitor var1);

   public boolean validInstanceOf(DataValue value) {
      List<Message> errors = this.validate(value);
      return errors.isEmpty();
   }

   public List<Message> validate(DataValue value) {
      List<Message> result = new LinkedList();
      if (value == null) {
         result.add(MessageFactory.getMessage("vapi.data.validate.mismatch", this.getType().toString(), "null"));
      } else if (value.getType() != this.getType()) {
         result.add(MessageFactory.getMessage("vapi.data.validate.mismatch", this.getType().toString(), value.getType().toString()));
      }

      return result;
   }

   public void completeValue(DataValue value) {
   }

   public String toString() {
      return this.getType().toString();
   }
}
