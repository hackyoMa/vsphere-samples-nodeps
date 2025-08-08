package com.vmware.vapi.internal.bindings;

import com.vmware.vapi.MessageFactory;
import com.vmware.vapi.bindings.convert.ConverterException;
import com.vmware.vapi.bindings.type.OptionalType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.apache.commons.lang.Validate;

public class StructValueBuilder {
   private final StructType structType;
   private final TypeConverter converter;
   private final Map<String, Object> fields = new HashMap();

   public StructValueBuilder(StructType structType, TypeConverter converter) {
      Validate.notNull(structType);
      Validate.notNull(converter);
      this.structType = structType;
      this.converter = converter;
   }

   public void addStructField(String name, Object value) {
      this.fields.put(name, value);
   }

   public StructValue getStructValue() {
      StructValue structValue = new StructValue(this.structType.getName());
      Iterator i$ = this.structType.getFieldNames().iterator();

      while(i$.hasNext()) {
         String name = (String)i$.next();
         Type fieldType = this.structType.getField(name);
         Object fieldBinding = this.fields.get(name);
         if (fieldBinding == null && !(fieldType instanceof OptionalType)) {
            throw new ConverterException(MessageFactory.getMessage("vapi.bindings.structvaluebuilder.operation.parameter.missing", name));
         }

         try {
            DataValue fieldVal = this.converter.convertToVapi(fieldBinding, fieldType);
            structValue.setField(name, fieldVal);
         } catch (RuntimeException var7) {
            throw new ConverterException(MessageFactory.getMessage("vapi.bindings.structvaluebuilder.operation.parameter.error", name), var7);
         }
      }

      return structValue;
   }
}
