package com.vmware.vapi.internal.bindings;

import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.data.StructValue;

public class StructValueExtractor {
   private final StructType structType;
   private final StructValue structValue;
   private final TypeConverter converter;

   public StructValueExtractor(StructValue structValue, StructType structType, TypeConverter converter) {
      this.structType = structType;
      this.structValue = structValue;
      this.converter = converter;
   }

   public <T> T valueForField(String fieldName) {
      Type fieldType = this.structType.getField(fieldName);
      return this.converter.convertToJava(this.structValue.getField(fieldName), fieldType);
   }
}
