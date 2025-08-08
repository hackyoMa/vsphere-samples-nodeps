package com.vmware.vapi.internal.bindings;

import com.vmware.vapi.Message;
import com.vmware.vapi.MessageFactory;
import com.vmware.vapi.bindings.convert.ConverterException;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.data.ConstraintValidationException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.internal.data.TypeConverterDrivenConstraintValidator;
import org.apache.commons.lang.Validate;

public class HasFieldsOfValidator implements TypeConverterDrivenConstraintValidator {
   private static final Message FAILED_VALIDATION_MSG = MessageFactory.getMessage("vapi.data.structure.hasfieldsof.invalid");
   private final TypeReference<? extends StructType> structTypeRef;
   private TypeConverter converter;

   public HasFieldsOfValidator(TypeReference<? extends StructType> structTypeRef) {
      Validate.notNull(structTypeRef);
      this.structTypeRef = structTypeRef;
   }

   public void validate(DataValue dataValue) {
      if (this.converter == null) {
         this.converter = new TypeConverterImpl(true);
      }

      try {
         this.converter.convertToJava(dataValue, this.structTypeRef.resolve());
      } catch (ConverterException var3) {
         throw new ConstraintValidationException(FAILED_VALIDATION_MSG, var3);
      }
   }

   public void validate(DataValue dataValue, TypeConverter converter) {
      Validate.notNull(converter);
      converter.convertToJava(dataValue, this.structTypeRef.resolve());
   }
}
