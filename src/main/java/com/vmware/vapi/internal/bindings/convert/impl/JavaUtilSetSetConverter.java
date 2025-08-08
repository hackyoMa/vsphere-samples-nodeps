package com.vmware.vapi.internal.bindings.convert.impl;

import com.vmware.vapi.bindings.convert.ConverterException;
import com.vmware.vapi.bindings.type.SetType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.ListValue;
import com.vmware.vapi.internal.bindings.TypeConverter;
import com.vmware.vapi.internal.bindings.convert.UniTypeConverter;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public final class JavaUtilSetSetConverter implements UniTypeConverter<ListValue, SetType> {
   public Object fromValue(ListValue value, SetType declaredType, TypeConverter typeConverter) {
      Set<Object> binding = new HashSet();
      Type elemType = declaredType.getElementType();
      Iterator i$ = value.iterator();

      while(i$.hasNext()) {
         DataValue elemValue = (DataValue)i$.next();
         Object elem = typeConverter.convertToJava(elemValue, elemType);
         if (binding.contains(elem)) {
            throw new ConverterException("vapi.bindings.typeconverter.set.duplicate.element", new String[0]);
         }

         binding.add(elem);
      }

      return binding;
   }

   public DataValue toValue(Object binding, SetType declaredType, TypeConverter typeConverter) {
      Set<Object> set = (Set)ConvertUtil.narrowType(binding, Set.class);
      Type elemType = declaredType.getElementType();
      ListValue setValue = new ListValue();
      Iterator i$ = set.iterator();

      while(i$.hasNext()) {
         Object elem = i$.next();
         DataValue elemValue = typeConverter.convertToVapi(elem, elemType);
         setValue.add(elemValue);
      }

      return setValue;
   }
}
