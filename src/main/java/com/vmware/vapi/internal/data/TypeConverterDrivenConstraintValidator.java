package com.vmware.vapi.internal.data;

import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.internal.bindings.TypeConverter;

public interface TypeConverterDrivenConstraintValidator extends ConstraintValidator {
   void validate(DataValue var1, TypeConverter var2);
}
