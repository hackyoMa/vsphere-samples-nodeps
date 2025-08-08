package com.vmware.vapi.data;

import com.vmware.vapi.Message;
import com.vmware.vapi.MessageFactory;
import java.util.Iterator;
import java.util.List;

public class ListDefinition extends DataDefinition {
   private DataDefinition elementType;

   public ListDefinition(DataDefinition elementType) {
      if (elementType == null) {
         throw new IllegalArgumentException("List definition requires element definition.");
      } else {
         this.elementType = elementType;
      }
   }

   public DataType getType() {
      return DataType.LIST;
   }

   public DataDefinition getElementType() {
      return this.elementType;
   }

   public ListValue newInstance() {
      return new ListValue();
   }

   public List<Message> validate(DataValue value) {
      List<Message> errors = super.validate(value);
      if (!errors.isEmpty()) {
         return errors;
      } else {
         ListValue list = (ListValue)value;
         int index = 0;

         for(Iterator i$ = list.iterator(); i$.hasNext(); ++index) {
            DataValue elem = (DataValue)i$.next();
            List<Message> subErrors = this.elementType.validate(elem);
            if (!subErrors.isEmpty()) {
               errors.add(MessageFactory.getMessage("vapi.data.list.invalid.entry", elem.toString(), String.valueOf(index)));
               errors.addAll(subErrors);
               break;
            }
         }

         return errors;
      }
   }

   public void completeValue(DataValue value) {
      if (value != null && value.getType() == DataType.LIST) {
         ListValue list = (ListValue)value;
         Iterator i$ = list.iterator();

         while(i$.hasNext()) {
            DataValue elem = (DataValue)i$.next();
            this.elementType.completeValue(elem);
         }
      }

   }

   public boolean equals(Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ListDefinition)) {
         return false;
      } else {
         ListDefinition otherList = (ListDefinition)other;
         return this.elementType.equals(otherList.elementType);
      }
   }

   public int hashCode() {
      return 17 + 31 * this.elementType.hashCode();
   }

   public String toString() {
      return "List[" + this.elementType.toString() + "]";
   }

   public void accept(DefinitionVisitor visitor) {
      visitor.visit(this);
   }
}
