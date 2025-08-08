package com.vmware.vapi.data;

import com.vmware.vapi.Message;
import com.vmware.vapi.MessageFactory;
import java.util.EnumSet;
import java.util.LinkedList;
import java.util.List;

public class DynamicStructDefinition extends DataDefinition {
   private static final DynamicStructDefinition INSTANCE = new DynamicStructDefinition();
   private static final EnumSet<DataType> VALID_DATA_TYPES;

   public static DynamicStructDefinition getInstance() {
      return INSTANCE;
   }

   private DynamicStructDefinition() {
   }

   public DataType getType() {
      return DataType.DYNAMIC_STRUCTURE;
   }

   public List<Message> validate(DataValue value) {
      List<Message> result = new LinkedList();
      if (value == null) {
         result.add(MessageFactory.getMessage("vapi.data.dynamicstruct.validate.mismatch", VALID_DATA_TYPES.toString(), "null"));
      } else if (!VALID_DATA_TYPES.contains(value.getType())) {
         result.add(MessageFactory.getMessage("vapi.data.dynamicstruct.validate.mismatch", VALID_DATA_TYPES.toString(), value.getType().toString()));
      }

      return result;
   }

   public void accept(DefinitionVisitor visitor) {
      visitor.visit(this);
   }

   static {
      VALID_DATA_TYPES = EnumSet.of(DataType.STRUCTURE, DataType.ERROR);
   }
}
