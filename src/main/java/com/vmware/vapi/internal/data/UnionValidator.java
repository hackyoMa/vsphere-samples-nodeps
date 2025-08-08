package com.vmware.vapi.internal.data;

import com.vmware.vapi.Message;
import com.vmware.vapi.MessageFactory;
import com.vmware.vapi.data.ConstraintValidationException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.OptionalValue;
import com.vmware.vapi.data.StringValue;
import com.vmware.vapi.data.StructValue;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import org.apache.commons.lang.Validate;

public class UnionValidator implements ConstraintValidator {
   private final String discriminantFieldName;
   private final Map<String, List<UnionValidator.FieldData>> caseFields;
   private final Set<UnionValidator.FieldData> allUnionFields;

   public UnionValidator(String discriminantFieldName, Map<String, List<UnionValidator.FieldData>> caseFields) {
      Validate.notNull(discriminantFieldName);
      Validate.notNull(caseFields);
      Iterator i$ = caseFields.values().iterator();

      while(i$.hasNext()) {
         List<UnionValidator.FieldData> fieldDataList = (List)i$.next();
         Validate.notNull(fieldDataList);
      }

      this.discriminantFieldName = discriminantFieldName;
      this.caseFields = caseFields;
      this.allUnionFields = new HashSet();
      i$ = caseFields.entrySet().iterator();

      while(i$.hasNext()) {
         Entry<String, List<UnionValidator.FieldData>> entry = (Entry)i$.next();
         this.allUnionFields.addAll((Collection)entry.getValue());
      }

   }

   public void validate(DataValue dataValue) {
      Validate.isTrue(dataValue instanceof StructValue);
      StructValue structValue = (StructValue)dataValue;
      DataValue discriminantValue = null;
      if (structValue.hasField(this.discriminantFieldName)) {
         discriminantValue = structValue.getField(this.discriminantFieldName);
      }

      if (this.isMissingOrUnsetOptionalValue(discriminantValue)) {
         this.validateOtherFieldsAreNotSet(structValue, discriminantValue, Collections.emptyList());
      } else {
         if (discriminantValue instanceof OptionalValue) {
            discriminantValue = ((OptionalValue)discriminantValue).getValue();
         }

         Validate.isTrue(discriminantValue instanceof StringValue);
         List<UnionValidator.FieldData> expectedFields = (List)this.caseFields.get(((StringValue)discriminantValue).getValue());
         if (expectedFields == null) {
            expectedFields = Collections.emptyList();
         }

         this.validateExpectedFieldsAreSet(structValue, expectedFields);
         this.validateOtherFieldsAreNotSet(structValue, discriminantValue, expectedFields);
      }
   }

   void validateExpectedFieldsAreSet(StructValue struct, List<UnionValidator.FieldData> expectedFields) {
      Iterator i$ = expectedFields.iterator();

      while(i$.hasNext()) {
         UnionValidator.FieldData expField = (UnionValidator.FieldData)i$.next();
         if (!expField.isOptional()) {
            DataValue fieldValue = null;
            if (struct.hasField(expField.getName())) {
               fieldValue = struct.getField(expField.getName());
            }

            if (this.isMissingOrUnsetOptionalValue(fieldValue)) {
               throw new ConstraintValidationException(MessageFactory.getMessage("vapi.data.structure.union.missing", struct.getName(), expField.getName()));
            }
         }
      }

   }

   void validateOtherFieldsAreNotSet(StructValue struct, DataValue discriminantValue, List<UnionValidator.FieldData> expectedFields) {
      Set<UnionValidator.FieldData> otherFields = new HashSet(this.allUnionFields);
      otherFields.removeAll(expectedFields);
      Iterator i$ = otherFields.iterator();

      UnionValidator.FieldData otherField;
      DataValue fieldValue;
      do {
         if (!i$.hasNext()) {
            return;
         }

         otherField = (UnionValidator.FieldData)i$.next();
         fieldValue = null;
         if (struct.hasField(otherField.getName())) {
            fieldValue = struct.getField(otherField.getName());
         }
      } while(this.isMissingOrUnsetOptionalValue(fieldValue));

      Message errMessage = MessageFactory.getMessage("vapi.data.structure.union.extra", struct.getName(), this.discriminantFieldName, discriminantValue == null ? "<unset>" : discriminantValue.toString(), otherField.getName());
      throw new ConstraintValidationException(errMessage);
   }

   private boolean isMissingOrUnsetOptionalValue(DataValue dataValue) {
      if (dataValue == null) {
         return true;
      } else if (dataValue instanceof OptionalValue) {
         return !((OptionalValue)dataValue).isSet();
      } else {
         return false;
      }
   }

   public static final class FieldData {
      private final String name;
      private final boolean isOptional;

      public FieldData(String name, boolean isOptional) {
         Validate.notEmpty(name);
         this.name = name;
         this.isOptional = isOptional;
      }

      public String getName() {
         return this.name;
      }

      public boolean isOptional() {
         return this.isOptional;
      }

      public int hashCode() {
         int result = 31 + (this.isOptional ? 1231 : 1237);
         result = 31 * result + this.name.hashCode();
         return result;
      }

      public boolean equals(Object obj) {
         if (this == obj) {
            return true;
         } else if (obj == null) {
            return false;
         } else if (this.getClass() != obj.getClass()) {
            return false;
         } else {
            UnionValidator.FieldData other = (UnionValidator.FieldData)obj;
            if (this.isOptional != other.isOptional) {
               return false;
            } else {
               return this.name.equals(other.name);
            }
         }
      }

      public String toString() {
         return this.getClass().getSimpleName() + "<" + this.name + ", " + this.isOptional + ">";
      }
   }
}
