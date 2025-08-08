package com.vmware.vapi.data;

import com.vmware.vapi.CoreException;
import com.vmware.vapi.Message;
import com.vmware.vapi.MessageFactory;
import java.util.List;
import org.apache.commons.lang.Validate;

public class StructRefDefinition extends DataDefinition {
   private final String name;
   private StructDefinition structDefinition;

   public StructRefDefinition(String name) {
      Validate.notNull(name);
      this.name = name;
   }

   public StructRefDefinition(StructDefinition structDefinition) {
      Validate.notNull(structDefinition);
      this.name = structDefinition.getName();
      this.structDefinition = structDefinition;
   }

   public String getName() {
      return this.name;
   }

   public StructDefinition getTarget() {
      return this.structDefinition;
   }

   public void setTarget(StructDefinition structDefinition) {
      Validate.notNull(structDefinition);
      if (this.structDefinition != null) {
         throw new CoreException(MessageFactory.getMessage("vapi.data.structref.already.resolved", this.name));
      } else if (!this.name.equals(structDefinition.getName())) {
         throw new CoreException(MessageFactory.getMessage("vapi.data.structref.resolve.type.mismatch", this.name, structDefinition.getName()));
      } else {
         this.structDefinition = structDefinition;
      }
   }

   public DataType getType() {
      return DataType.STRUCTURE_REF;
   }

   public void accept(DefinitionVisitor visitor) {
      visitor.visit(this);
   }

   public List<Message> validate(DataValue value) {
      this.checkResolved();
      return this.structDefinition.validate(value);
   }

   public void completeValue(DataValue value) {
      this.checkResolved();
      this.structDefinition.completeValue(value);
   }

   private void checkResolved() {
      if (this.structDefinition == null) {
         throw new CoreException(MessageFactory.getMessage("vapi.data.structref.not.resolved", this.name));
      }
   }

   public boolean equals(Object obj) {
      if (this == obj) {
         return true;
      } else if (!(obj instanceof StructRefDefinition)) {
         return false;
      } else {
         StructRefDefinition other = (StructRefDefinition)obj;
         return this.name.equals(other.getName());
      }
   }

   public int hashCode() {
      return 17 + 31 * this.name.hashCode();
   }

   public String toString() {
      StringBuffer buf = new StringBuffer();
      buf.append(this.getName() + " {...}");
      return buf.toString();
   }
}
