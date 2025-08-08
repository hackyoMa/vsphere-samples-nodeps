package com.vmware.vapi.internal.bindings.convert.impl;

import com.vmware.vapi.bindings.convert.ConverterException;
import com.vmware.vapi.bindings.type.MapType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.ListValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.TypeConverter;
import com.vmware.vapi.internal.bindings.convert.UniTypeConverter;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public final class JavaUtilMapMapConverter implements UniTypeConverter<DataValue, MapType> {
   private static final Set<String> MAP_ENTRY_VALUE_FIELDS = new HashSet(Arrays.asList("key", "value"));

   public Object fromValue(DataValue value, MapType declaredType, TypeConverter typeConverter) {
      ListValue listValue = (ListValue)ConvertUtil.narrowType(value, ListValue.class);
      Type keyType = declaredType.getKeyType();
      Type valueType = declaredType.getValueType();
      Map<Object, Object> mapBinding = new HashMap();
      Iterator i$ = listValue.iterator();

      while(i$.hasNext()) {
         DataValue elementVal = (DataValue)i$.next();
         if (!(elementVal instanceof StructValue)) {
            throw new ConverterException("vapi.bindings.typeconverter.map.unexpected.key.value.entry", new String[0]);
         }

         StructValue structVal = (StructValue)elementVal;
         if (!MAP_ENTRY_VALUE_FIELDS.equals(structVal.getFieldNames())) {
            throw new ConverterException("vapi.bindings.typeconverter.map.unexpected.key.value.entry", new String[0]);
         }

         Object key = typeConverter.convertToJava(structVal.getField("key"), keyType);
         Object val = typeConverter.convertToJava(structVal.getField("value"), valueType);
         if (mapBinding.containsKey(key)) {
            throw new ConverterException("vapi.bindings.typeconverter.map.duplicate.element", new String[0]);
         }

         mapBinding.put(key, val);
      }

      return mapBinding;
   }

   public DataValue toValue(Object binding, MapType declaredType, TypeConverter typeConverter) {
      Map<Object, Object> mapBinding = (Map)ConvertUtil.narrowType(binding, Map.class);
      Type keyType = declaredType.getKeyType();
      Type valueType = declaredType.getValueType();
      ListValue mapValue = new ListValue();
      Iterator i$ = mapBinding.entrySet().iterator();

      while(i$.hasNext()) {
         Entry<Object, Object> elem = (Entry)i$.next();
         StructValue entry = new StructValue("map-entry");
         DataValue key = typeConverter.convertToVapi(elem.getKey(), keyType);
         DataValue val = typeConverter.convertToVapi(elem.getValue(), valueType);
         entry.setField("key", key);
         entry.setField("value", val);
         mapValue.add(entry);
      }

      return mapValue;
   }
}
