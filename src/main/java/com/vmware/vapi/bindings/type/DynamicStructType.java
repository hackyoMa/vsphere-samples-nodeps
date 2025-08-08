package com.vmware.vapi.bindings.type;

import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.TypeConverter;
import com.vmware.vapi.internal.data.ConstraintValidator;
import com.vmware.vapi.internal.data.TypeConverterDrivenConstraintValidator;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.lang.Validate;

public class DynamicStructType implements Type {
   private final List<ConstraintValidator> validators;

   public DynamicStructType() {
      this(Collections.emptyList());
   }

   public DynamicStructType(List<ConstraintValidator> validators) {
      Validate.notNull(validators);
      this.validators = validators;
   }

   public void accept(TypeVisitor visitor) {
      visitor.visit(this);
   }

   public void validate(StructValue structValue, TypeConverter converter) {
      Iterator i$ = this.validators.iterator();

      while(true) {
         while(i$.hasNext()) {
            ConstraintValidator validator = (ConstraintValidator)i$.next();
            if (validator instanceof TypeConverterDrivenConstraintValidator && converter != null) {
               ((TypeConverterDrivenConstraintValidator)validator).validate(structValue, converter);
            } else {
               validator.validate(structValue);
            }
         }

         return;
      }
   }
}
