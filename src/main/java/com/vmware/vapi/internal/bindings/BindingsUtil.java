package com.vmware.vapi.internal.bindings;

import com.vmware.vapi.CoreException;
import com.vmware.vapi.Message;
import com.vmware.vapi.MessageFactory;
import com.vmware.vapi.bindings.DynamicStructure;
import com.vmware.vapi.bindings.DynamicStructureImpl;
import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.convert.ConverterException;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.convert.impl.JavaUtilCalendarDateTimeConverter;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import org.apache.commons.lang.Validate;

public final class BindingsUtil {
   private static final TypeConverter converter = new TypeConverterImpl();
   private static final JavaUtilCalendarDateTimeConverter calendarConverter = new JavaUtilCalendarDateTimeConverter();
   private static final String SINGLE_INDENT = "    ";
   private static final ThreadLocal<SimpleDateFormat> dateTimeFormatter = new ThreadLocal<SimpleDateFormat>() {
      protected SimpleDateFormat initialValue() {
         return new SimpleDateFormat("M/d/yy HH:mm:ss Z");
      }
   };
   private static final TimeZone defaultTimeZone = TimeZone.getDefault();

   private BindingsUtil() {
   }

   public static boolean areEqual(StaticStructure leftStruct, Object rightStruct) {
      if (leftStruct == null) {
         return rightStruct == null;
      } else if (leftStruct == rightStruct) {
         return true;
      } else if (rightStruct == null) {
         return false;
      } else if (leftStruct.getClass() != rightStruct.getClass()) {
         return false;
      } else {
         StaticStructure staticRightStruct = (StaticStructure)rightStruct;
         Iterator i$ = leftStruct._getType().getFieldNames().iterator();

         Object left;
         Object right;
         do {
            if (!i$.hasNext()) {
               Set<String> leftDynamicFieldNames = leftStruct._getDynamicFieldNames();
               Set<String> rightDynamicFields = staticRightStruct._getDynamicFieldNames();
               if (!leftDynamicFieldNames.equals(rightDynamicFields)) {
                  return false;
               }

               Iterator j$ = leftDynamicFieldNames.iterator();

               DataValue rightValue;
               DataValue leftValue;
               do {
                  if (!j$.hasNext()) {
                     return true;
                  }

                  String fieldName = (String)j$.next();
                  leftValue = leftStruct._getDynamicField(fieldName);
                  rightValue = staticRightStruct._getDynamicField(fieldName);
               } while(leftValue.equals(rightValue));

               return false;
            }

            String field = (String)i$.next();
            Method getter = leftStruct._getType().getGetterMethodForField(field);
            left = invokeGetter(getter, leftStruct);
            right = invokeGetter(getter, staticRightStruct);
         } while(compareStructureField(left, right));

         return false;
      }
   }

   private static boolean compareStructureField(Object left, Object right) {
      if (left == null ^ right == null) {
         return false;
      } else if (left == right) {
         return true;
      } else {
         if (left.getClass() == char[].class) {
            if (right.getClass() != char[].class || !Arrays.equals((char[])((char[])left), (char[])((char[])right))) {
               return false;
            }
         } else if (left.getClass() == byte[].class) {
            if (right.getClass() != byte[].class || !Arrays.equals((byte[])((byte[])left), (byte[])((byte[])right))) {
               return false;
            }
         } else if (left instanceof Calendar) {
            if (!calendarConverter.toValue(left).equals(calendarConverter.toValue(right))) {
               return false;
            }
         } else if (left instanceof List) {
            List<?> leftList = (List)left;
            List<?> rightList = (List)right;
            if (leftList.size() != rightList.size()) {
               return false;
            }

            for(int i = 0; i < leftList.size(); ++i) {
               if (!compareStructureField(leftList.get(i), rightList.get(i))) {
                  return false;
               }
            }
         } else if (left instanceof Map) {
            Map<?, ?> leftMap = (Map)left;
            Map<?, ?> rightMap = (Map)right;
            if (!leftMap.keySet().equals(rightMap.keySet())) {
               return false;
            }

            Iterator keyIterator = leftMap.keySet().iterator();

            while(keyIterator.hasNext()) {
               Object key = keyIterator.next();
               if (!compareStructureField(leftMap.get(key), rightMap.get(key))) {
                  return false;
               }
            }
         } else if (!left.equals(right)) {
            return false;
         }

         return true;
      }
   }

   private static int generateHashCode(Object value) {
      if (value == null) {
         return 0;
      } else {
         int hashCode = 1;
         if (value.getClass() == char[].class) {
            hashCode = Arrays.hashCode((char[])((char[])value));
         } else if (value.getClass() == byte[].class) {
            hashCode = Arrays.hashCode((byte[])((byte[])value));
         } else if (value instanceof Calendar) {
            hashCode = calendarConverter.toValue(value).hashCode();
         } else if (value instanceof List) {
            List<?> list = (List)value;

            for(int i = 0; i < list.size(); ++i) {
               hashCode = 31 * hashCode + generateHashCode(list.get(i));
            }
         } else if (value instanceof Map) {
            Map<?, ?> map = (Map)value;

            Object key;
            for(Iterator keyIterator = map.keySet().iterator(); keyIterator.hasNext(); hashCode = 31 * hashCode + generateHashCode(map.get(key))) {
               key = keyIterator.next();
               hashCode = 31 * hashCode + key.hashCode();
            }
         } else {
            hashCode = hashCode * 31 + value.hashCode();
         }

         return hashCode;
      }
   }

   public static int computeHashCode(StaticStructure struct) {
      if (struct == null) {
         throw new NullPointerException();
      } else {
         int hashCode = struct._getType().getName().hashCode();

         Iterator i$;
         String fieldName;
         Object value;
         for(i$ = struct._getType().getFieldNames().iterator(); i$.hasNext(); hashCode += generateHashCode(value)) {
            fieldName = (String)i$.next();
            Method getter = struct._getType().getGetterMethodForField(fieldName);
            value = invokeGetter(getter, struct);
         }

         for(i$ = struct._getDynamicFieldNames().iterator(); i$.hasNext(); hashCode += struct._getDynamicField(fieldName).hashCode()) {
            fieldName = (String)i$.next();
            hashCode += hashCode + fieldName.hashCode();
         }

         return hashCode;
      }
   }

   private static Object invokeGetter(Method getter, StaticStructure struct) {
      try {
         return getter.invoke(struct);
      } catch (Exception var3) {
         throw new CoreException("vapi.bindings.structbinding.struct.getter.error", new String[]{getter.getName(), struct.getClass().getCanonicalName()});
      }
   }

   public static String convertToString(StaticStructure struct, StructValue dynamicFields) {
      return convertToString(struct, dynamicFields, 1);
   }

   static String convertToString(StaticStructure struct, StructValue dynamicFields, int indent) {
      Validate.notNull(struct);
      Validate.notNull(dynamicFields);
      Validate.isTrue(indent >= 0);
      StructType type = struct._getType();
      StringBuilder result = new StringBuilder();
      result.append(struct.getClass().getSimpleName());
      result.append(" (").append(type.getName()).append(")");
      result.append(" => {\n");
      boolean isFirst = true;
      Iterator i$ = type.getFieldNames().iterator();

      String field;
      while(i$.hasNext()) {
         field = (String)i$.next();
         StructType.FieldNameDetails fnd = type.getFieldNameDetails(field);
         Method getter = type.getGetterMethodForField(field);
         Object value = invokeGetter(getter, struct);
         if (isFirst) {
            isFirst = false;
         } else {
            result.append(",\n");
         }

         writeIndentation(indent, result);
         result.append(fnd.getMixedCaseName()).append(" = ");
         appendObject(value, indent + 1, result);
      }

      isFirst = true;
      i$ = dynamicFields.getFieldNames().iterator();

      while(i$.hasNext()) {
         field = (String)i$.next();
         if (!type.getFieldNames().contains(field)) {
            if (isFirst) {
               result.append("\n");
               writeIndentation(indent, result);
               result.append("[dynamic fields]: {\n");
               isFirst = false;
            } else {
               result.append(",\n");
            }

            writeIndentation(indent + 1, result);
            result.append(field);
            result.append(" = ");
            result.append(dynamicFields.getField(field));
         }
      }

      if (!isFirst) {
         result.append("\n");
         writeIndentation(indent, result);
         result.append("}");
      }

      result.append("\n");
      writeIndentation(indent - 1, result);
      result.append("}");
      return result.toString();
   }

   private static void writeIndentation(int indent, StringBuilder output) {
      for(int i = 0; i < indent; ++i) {
         output.append("    ");
      }

   }

   private static void appendObject(Object value, int indent, StringBuilder output) {
      Validate.isTrue(indent >= 0);
      if (value == null) {
         output.append("<null>");
      } else if (value instanceof Calendar) {
         appendCalendar((Calendar)value, output);
      } else if (value.getClass() == char[].class) {
         output.append("<secret>");
      } else if (value.getClass() == byte[].class) {
         output.append("<array of ");
         output.append(((byte[])((byte[])value)).length);
         output.append(" bytes>");
      } else if (value instanceof StaticStructure) {
         StaticStructure staticStruct = (StaticStructure)value;
         output.append(convertToString(staticStruct, staticStruct._getDataValue(), indent));
      } else {
         output.append(value.toString());
      }

   }

   private static void appendCalendar(Calendar cal, StringBuilder output) {
      TimeZone targetZone = null;
      if (cal.getTimeZone() != null) {
         targetZone = cal.getTimeZone();
      } else {
         targetZone = defaultTimeZone;
      }

      ((SimpleDateFormat)dateTimeFormatter.get()).setTimeZone(targetZone);
      output.append(((SimpleDateFormat)dateTimeFormatter.get()).format(cal.getTime()));
   }

   public static boolean hasTypeNameOf(StructValue structValue, Class<? extends Structure> structBindingClass) {
      Validate.notNull(structValue);
      Validate.notNull(structBindingClass);
      if (DynamicStructure.class.isAssignableFrom(structBindingClass)) {
         return false;
      } else if (!StaticStructure.class.isAssignableFrom(structBindingClass)) {
         throw new IllegalArgumentException(String.format("Unknown structure binding class '%s'", structBindingClass.getCanonicalName()));
      } else {
          Class<? extends StaticStructure> bindingClass = structBindingClass.asSubclass(StaticStructure.class);
          StructType structType = extractBindingType(bindingClass);
         return structType.getName().equals(structValue.getName());
      }
   }

   public static <T extends Structure> T convertTo(Structure struct, Class<T> clazz) {
      return convertTo(struct, clazz, (TypeConverter)null);
   }

   public static <T extends Structure> T convertTo(Structure struct, Class<T> clazz, TypeConverter converter) {
      Validate.notNull(struct);
      Validate.notNull(clazz);
      if (clazz == DynamicStructure.class) {
         return clazz.cast(new DynamicStructureImpl(struct._getDataValue(), (TypeConverter)converter));
      } else if (StaticStructure.class.isAssignableFrom(clazz)) {
         Class<? extends StaticStructure> bindingClass = clazz.asSubclass(StaticStructure.class);
         Type targetType = extractBindingType(bindingClass);
         if (converter == null) {
            boolean permissive = struct instanceof DynamicStructure;
            converter = new TypeConverterImpl(permissive);
         }

         Structure staticStructure = (Structure)((TypeConverter)converter).convertToJava(struct._getDataValue().copy(), targetType);
         return clazz.cast(staticStructure);
      } else {
         throw new IllegalArgumentException("Unknown structure type " + clazz.getName());
      }
   }

   public static <T extends StaticStructure> StructType extractBindingType(Class<T> targetClass) {
      Validate.notNull(targetClass);
      StructType structType = null;

      try {
         structType = (StructType)targetClass.getMethod("_getClassType").invoke((Object)null);
      } catch (Exception var3) {
         throw new IllegalArgumentException("Can not extract type information from non-binding object.", var3);
      }

      if (structType == null) {
         throw new IllegalArgumentException(String.format("Structure binding class '%s' provides no type information", targetClass.getCanonicalName()));
      } else {
         return structType;
      }
   }

   public static DataValue toDataValue(Object object, Type type) {
      return converter.convertToVapi(object, type);
   }

   public static Object getStructureFieldValue(StaticStructure structure, StructType declaredType, String fieldName) {
      Method getterMethod = declaredType.getGetterMethodForField(fieldName);

      try {
         return getterMethod.invoke(structure);
      } catch (Exception var6) {
         Message msg = MessageFactory.getMessage("vapi.bindings.structbinding.struct.getter.error", getterMethod.getName(), structure.getClass().getCanonicalName());
         throw new ConverterException(msg, var6);
      }
   }

   public static void setStructureFieldValue(StaticStructure structure, StructType declaredType, String fieldName, Object fieldValue) {
      Method setterMethod = declaredType.getSetterMethodForField(fieldName);

      try {
         setterMethod.invoke(structure, fieldValue);
      } catch (Exception var8) {
         String fieldValueClass = fieldValue != null ? fieldValue.getClass().getCanonicalName() : "null";
         Message msg = MessageFactory.getMessage("vapi.bindings.structbinding.struct.set.field.error", setterMethod.getName(), structure.getClass().getCanonicalName(), fieldValueClass);
         throw new ConverterException(msg, var8);
      }
   }
}
