package com.vmware.vapi.internal.bindings.convert.impl;

import com.vmware.vapi.bindings.type.ListType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.ListValue;
import com.vmware.vapi.internal.bindings.TypeConverter;
import com.vmware.vapi.internal.bindings.convert.UniTypeConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class JavaUtilListListConverter implements UniTypeConverter<ListValue, ListType> {
   public Object fromValue(ListValue value, ListType declaredType, TypeConverter typeConverter) {
      List<Object> binding = new ArrayList();
      Type elementType = declaredType.getElementType();
      Iterator i$ = value.iterator();

      while(i$.hasNext()) {
         DataValue elementVal = (DataValue)i$.next();
         Object elem = typeConverter.convertToJava(elementVal, elementType);
         binding.add(elem);
      }

      return binding;
   }

   public DataValue toValue(Object binding, ListType declaredType, TypeConverter typeConverter) {
      List<Object> list = (List)ConvertUtil.narrowType(binding, List.class);
      Type elementType = declaredType.getElementType();
      ListValue value = new ListValue();
      Iterator i$ = list.iterator();

      while(i$.hasNext()) {
         Object elem = i$.next();
         DataValue elemVal = typeConverter.convertToVapi(elem, elementType);
         value.add(elemVal);
      }

      return value;
   }
}
