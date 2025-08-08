package com.vmware.vapi.data;

import com.vmware.vapi.CoreException;
import com.vmware.vapi.Message;
import com.vmware.vapi.MessageFactory;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import org.apache.commons.lang.Validate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class StructDefinition extends DataDefinition {
   static Logger logger = LoggerFactory.getLogger(StructDefinition.class);
   private final Map<String, DataDefinition> fields;
   private final String name;

   public StructDefinition(String name, Map<String, DataDefinition> fields) {
      Validate.notNull(name);
      Validate.notNull(fields);
      this.name = name;
      Iterator i$ = fields.entrySet().iterator();

      Entry field;
      do {
         if (!i$.hasNext()) {
            this.fields = new HashMap(fields);
            return;
         }

         field = (Entry)i$.next();
      } while(field.getValue() != null);

      throw new IllegalArgumentException("Missing definition for field " + (String)field.getKey());
   }

   public DataType getType() {
      return DataType.STRUCTURE;
   }

   public String getName() {
      return this.name;
   }

   public Set<String> getFieldNames() {
      return this.fields.keySet();
   }

   public DataDefinition getField(String field) {
      return (DataDefinition)this.fields.get(field);
   }

   public boolean hasField(String field) {
      return this.fields.containsKey(field);
   }

   public StructValue newInstance() {
      return new StructValue(this.getName());
   }

   public List<Message> validate(DataValue value) {
      List<Message> errors = super.validate(value);
      if (!errors.isEmpty()) {
         return errors;
      } else {
         StructValue str = (StructValue)value;
         if (!this.getName().equals(str.getName())) {
            errors.add(MessageFactory.getMessage("vapi.data.structure.name.mismatch", this.getName(), str.getName()));
            return errors;
         } else {
            Iterator i$ = this.fields.keySet().iterator();

            while(i$.hasNext()) {
               String fieldName = (String)i$.next();
               if (!str.hasField(fieldName)) {
                  errors.add(MessageFactory.getMessage("vapi.data.structure.field.missing", this.getName(), fieldName));
               } else {
                  DataDefinition fieldDef = (DataDefinition)this.fields.get(fieldName);

                  Object subErrors;
                  try {
                     DataValue fieldVal = str.getField(fieldName);
                     subErrors = fieldDef.validate(fieldVal);
                  } catch (CoreException var9) {
                     subErrors = new LinkedList();
                     ((List)subErrors).addAll(var9.getExceptionMessages());
                  }

                  if (!((List)subErrors).isEmpty()) {
                     errors.add(MessageFactory.getMessage("vapi.data.structure.field.invalid", fieldName));
                     errors.addAll((Collection)subErrors);
                  }
               }

               if (!errors.isEmpty()) {
                  break;
               }
            }

            return errors;
         }
      }
   }

   public void completeValue(DataValue value) {
      if (value != null && value.getType() == this.getType()) {
         StructValue str = (StructValue)value;
         Iterator i$ = this.fields.keySet().iterator();

         while(i$.hasNext()) {
            String fieldName = (String)i$.next();
            DataDefinition fieldDef;
            if (!str.hasField(fieldName)) {
               fieldDef = (DataDefinition)this.fields.get(fieldName);
               if (fieldDef.getType() == DataType.OPTIONAL) {
                  OptionalDefinition optDef = (OptionalDefinition)fieldDef;

                  try {
                     str.setField(fieldName, (DataValue)optDef.newInstance());
                  } catch (CoreException var8) {
                     logger.debug((String)("Unable to fill in optional value for " + fieldName), (Throwable)var8);
                  }
               }
            } else {
               fieldDef = (DataDefinition)this.fields.get(fieldName);
               fieldDef.completeValue(str.getField(fieldName));
            }
         }
      }

   }

   public boolean equals(Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof StructDefinition)) {
         return false;
      } else {
         StructDefinition otherStruct = (StructDefinition)other;
         return this.name.equals(otherStruct.name) && this.fields.equals(otherStruct.fields);
      }
   }

   public int hashCode() {
      int hash = 17 + 31 * this.name.hashCode();
      hash += 31 * this.fields.hashCode();
      return hash;
   }

   public String toString() {
      StringBuffer buf = new StringBuffer();
      buf.append(this.getName() + " {");
      Iterator i$ = this.fields.entrySet().iterator();

      while(i$.hasNext()) {
         Entry<String, DataDefinition> e = (Entry)i$.next();
         buf.append("'");
         buf.append((String)e.getKey());
         buf.append("' : ");
         buf.append(e.getValue());
         buf.append(", ");
      }

      buf.append("}");
      return buf.toString();
   }

   public void accept(DefinitionVisitor visitor) {
      visitor.visit(this);
   }
}
