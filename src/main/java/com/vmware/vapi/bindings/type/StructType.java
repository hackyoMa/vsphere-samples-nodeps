package com.vmware.vapi.bindings.type;

import com.vmware.vapi.bindings.convert.ConverterException;
import com.vmware.vapi.core.MethodIdentifier;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.data.ConstraintValidator;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import org.apache.commons.lang.Validate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class StructType implements Type {
   private static final Logger logger = LoggerFactory.getLogger(StructType.class);
   private final String name;
   private final Map<String, Type> fields;
   private final Class<?> bindingClass;
   private final List<ConstraintValidator> validators;
   private final boolean isModel;
   private final List<String> modelKeyFields;
   private final Map<String, StructType.FieldInfo> fieldInfos;

   public StructType(String name, Map<String, Type> fields, Class<?> bindingClass, List<ConstraintValidator> validators, boolean isModel, List<String> modelKeyFields, Map<String, StructType.FieldNameDetails> fieldNameDetails) {
      Validate.notNull(name);
      Validate.notNull(fields);
      Validate.notNull(bindingClass);
      this.name = name;
      this.fields = Collections.unmodifiableMap(fields);
      this.bindingClass = bindingClass;
      this.isModel = isModel;
      this.modelKeyFields = modelKeyFields;
      this.validators = validators == null ? Collections.emptyList() : validators;
      this.fieldInfos = fieldNameDetails == null ? Collections.emptyMap() : this.buildFieldInfoMap(fieldNameDetails);
      if (!this.fieldInfos.isEmpty()) {
         Validate.isTrue(this.fields.keySet().equals(this.fieldInfos.keySet()));
      }

   }

   private Map<String, StructType.FieldInfo> buildFieldInfoMap(Map<String, StructType.FieldNameDetails> fieldNameDetails) {
      Method[] methods = this.bindingClass.getMethods();
      Map<String, StructType.FieldInfo> result = new HashMap();
      Iterator i$ = fieldNameDetails.entrySet().iterator();

      while(i$.hasNext()) {
         Entry<String, StructType.FieldNameDetails> entry = (Entry)i$.next();
         Method getter = this.findMethodForName(((StructType.FieldNameDetails)entry.getValue()).getGetterName(), methods);
         this.logWarnIfMethodNotFound(getter, ((StructType.FieldNameDetails)entry.getValue()).getGetterName());
         Method setter = this.findMethodForName(((StructType.FieldNameDetails)entry.getValue()).getSetterName(), methods);
         this.logWarnIfMethodNotFound(setter, ((StructType.FieldNameDetails)entry.getValue()).getSetterName());
         result.put(entry.getKey(), new StructType.FieldInfo((StructType.FieldNameDetails)entry.getValue(), getter, setter));
      }

      return result;
   }

   private void logWarnIfMethodNotFound(Method method, String expectedMethodName) {
      if (method == null) {
         logger.warn((String)"Could not reflectively find getter/setter method {} in class {}", (Object)expectedMethodName, (Object)this.bindingClass.getCanonicalName());
      }

   }

   private Method findMethodForName(String methodName, Method[] methods) {
      for(int i = 0; i < methods.length; ++i) {
         if (methodName.equals(methods[i].getName())) {
            return methods[i];
         }
      }

      return null;
   }

   public String getName() {
      return this.name;
   }

   public Set<String> getFieldNames() {
      return this.fields.keySet();
   }

   public Type getField(String field) {
      Validate.notNull(field);
      return (Type)this.fields.get(field);
   }

   public Type getFieldByJavaName(String javaName) {
      Validate.notNull(javaName);
      Iterator i$ = this.fieldInfos.values().iterator();

      StructType.FieldInfo fieldInfo;
      do {
         if (!i$.hasNext()) {
            return null;
         }

         fieldInfo = (StructType.FieldInfo)i$.next();
      } while(!fieldInfo.getNameDetails().getMixedCaseName().equals(javaName));

      return this.getField(fieldInfo.getNameDetails().getCanonicalName());
   }

   public List<String> getModelKeyFields() {
      return this.modelKeyFields == null ? null : Collections.unmodifiableList(this.modelKeyFields);
   }

   public Method getGetterMethodForField(String fieldName) {
      Validate.notNull(fieldName);
      StructType.FieldInfo fieldInfo = this.getFieldInfo(fieldName);
      if (fieldInfo.getGetterMethod() == null) {
         throw new ConverterException("vapi.bindings.structbinding.struct.missing.getter", new String[]{fieldInfo.getNameDetails().getGetterName(), this.bindingClass.getClass().getCanonicalName()});
      } else {
         return fieldInfo.getGetterMethod();
      }
   }

   public Method getSetterMethodForField(String fieldName) {
      Validate.notNull(fieldName);
      StructType.FieldInfo fieldInfo = this.getFieldInfo(fieldName);
      if (fieldInfo.getSetterMethod() == null) {
         throw new ConverterException("vapi.bindings.structbinding.struct.missing.setter", new String[]{fieldInfo.getNameDetails().getSetterName(), this.bindingClass.getCanonicalName()});
      } else {
         return fieldInfo.getSetterMethod();
      }
   }

   StructType.FieldInfo getFieldInfo(String fieldName) {
      StructType.FieldInfo fieldInfo = (StructType.FieldInfo)this.fieldInfos.get(fieldName);
      if (fieldInfo == null) {
         throw new ConverterException("vapi.bindings.structbinding.struct.missing.field.details", new String[]{fieldName, this.bindingClass.getCanonicalName()});
      } else {
         return fieldInfo;
      }
   }

   public void validate(StructValue structValue) {
      Validate.notNull(structValue);
      Iterator i$ = this.validators.iterator();

      while(i$.hasNext()) {
         ConstraintValidator validator = (ConstraintValidator)i$.next();
         validator.validate(structValue);
      }

   }

   public void validate(StructValue structValue, MethodIdentifier methodId) {
      Validate.notNull(methodId);
      this.validate(structValue);
   }

   public Class<?> getBindingClass() {
      return this.bindingClass;
   }

   public boolean isModel() {
      return this.isModel;
   }

   public void accept(TypeVisitor visitor) {
      visitor.visit(this);
   }

   public StructType.FieldNameDetails getFieldNameDetails(String canonicalName) {
      StructType.FieldInfo fieldInfo = (StructType.FieldInfo)this.fieldInfos.get(canonicalName);
      return fieldInfo == null ? null : fieldInfo.getNameDetails();
   }

   private static class FieldInfo {
      private StructType.FieldNameDetails nameDetails;
      private Method getterMethod;
      private Method setterMethod;

      FieldInfo(StructType.FieldNameDetails nameDetails, Method getterMethod, Method setterMethod) {
         this.nameDetails = nameDetails;
         this.getterMethod = getterMethod;
         this.setterMethod = setterMethod;
      }

      StructType.FieldNameDetails getNameDetails() {
         return this.nameDetails;
      }

      Method getGetterMethod() {
         return this.getterMethod;
      }

      Method getSetterMethod() {
         return this.setterMethod;
      }
   }

   public static class FieldNameDetails {
      private final String canonicalName;
      private final String mixedCaseName;
      private final String getterName;
      private final String setterName;

      public FieldNameDetails(String canonicalName, String mixedCaseName, String getterName, String setterName) {
         Validate.notEmpty(canonicalName);
         Validate.notEmpty(mixedCaseName);
         Validate.notEmpty(getterName);
         Validate.notEmpty(setterName);
         this.canonicalName = canonicalName;
         this.mixedCaseName = mixedCaseName;
         this.getterName = getterName;
         this.setterName = setterName;
      }

      public String getCanonicalName() {
         return this.canonicalName;
      }

      public String getMixedCaseName() {
         return this.mixedCaseName;
      }

      public String getGetterName() {
         return this.getterName;
      }

      public String getSetterName() {
         return this.setterName;
      }
   }
}
