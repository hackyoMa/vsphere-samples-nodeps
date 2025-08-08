package com.vmware.vapi.internal.bindings;

import com.vmware.vapi.bindings.type.ListType;
import com.vmware.vapi.bindings.type.OptionalType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.core.MethodIdentifier;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.ListValue;
import com.vmware.vapi.data.OptionalValue;
import com.vmware.vapi.data.StructValue;
import java.util.Iterator;
import org.apache.commons.lang.Validate;

public final class ValidatorUtil {
   public static void validate(Type type, DataValue value, MethodIdentifier methodId) {
      Validate.notNull(methodId);
      if (type instanceof TypeReference) {
         validate(((TypeReference)type).resolve(), value, methodId);
      } else if (type instanceof OptionalType) {
         if (value instanceof OptionalValue && ((OptionalValue)value).isSet()) {
            validate(((OptionalType)type).getElementType(), ((OptionalValue)value).getValue(), methodId);
         }
      } else if (type instanceof ListType && value instanceof ListValue) {
         ListValue listValue = (ListValue)value;
         Iterator i$ = listValue.iterator();

         while(i$.hasNext()) {
            DataValue dataValue = (DataValue)i$.next();
            validate(((ListType)type).getElementType(), dataValue, methodId);
         }
      } else if (type instanceof StructType && value instanceof StructValue) {
         StructType structType = (StructType)type;
         StructValue structValue = (StructValue)value;
         structType.validate(structValue, methodId);
         Iterator i$ = structType.getFieldNames().iterator();

         while(i$.hasNext()) {
            String fieldName = (String)i$.next();
            DataValue fieldValue = structValue.hasField(fieldName) ? structValue.getField(fieldName) : null;
            validate(structType.getField(fieldName), fieldValue, methodId);
         }
      }

   }
}
