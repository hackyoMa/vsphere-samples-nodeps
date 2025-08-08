package com.vmware.vapi.data;

import com.vmware.vapi.Message;
import com.vmware.vapi.MessageFactory;
import java.util.List;
import org.apache.commons.lang.Validate;

public class OptionalDefinition extends DataDefinition {
   private DataDefinition elementType;

   public OptionalDefinition(DataDefinition elementType) {
      Validate.notNull(elementType, "Optional definition requires element definition.");
      this.elementType = elementType;
   }

   public DataType getType() {
      return DataType.OPTIONAL;
   }

   public OptionalValue newInstance() {
      return OptionalValue.UNSET;
   }

   public DataDefinition getElementType() {
      return this.elementType;
   }

   public List<Message> validate(DataValue value) {
      List<Message> errors = super.validate(value);
      if (!errors.isEmpty()) {
         return errors;
      } else {
         OptionalValue optVal = (OptionalValue)value;
         if (optVal.isSet()) {
            List<Message> subErrors = this.getElementType().validate(optVal.getValue());
            if (!subErrors.isEmpty()) {
               errors.add(MessageFactory.getMessage("vapi.data.optional.validate"));
               errors.addAll(subErrors);
            }
         }

         return errors;
      }
   }

   public void completeValue(DataValue value) {
      if (value != null && value.getType() == DataType.OPTIONAL) {
         OptionalValue optValue = (OptionalValue)value;
         this.elementType.completeValue(optValue.getValue());
      }

   }

   public boolean equals(Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof OptionalDefinition)) {
         return false;
      } else {
         OptionalDefinition otherOptional = (OptionalDefinition)other;
         return this.elementType.equals(otherOptional.elementType);
      }
   }

   public int hashCode() {
      return 17 + 31 * this.elementType.hashCode();
   }

   public String toString() {
      return "Optional[" + this.elementType.toString() + "]";
   }

   public void accept(DefinitionVisitor visitor) {
      visitor.visit(this);
   }
}
