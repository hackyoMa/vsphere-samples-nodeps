package com.vmware.vapi.internal.bindings.convert.impl;

import com.vmware.vapi.bindings.DynamicStructureImpl;
import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.DynamicStructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.TypeConverter;
import com.vmware.vapi.internal.bindings.convert.NameToTypeResolver;
import com.vmware.vapi.internal.bindings.convert.UniTypeConverter;
import org.apache.commons.lang.Validate;

public final class StaticStructureDynamicStructureConverter implements UniTypeConverter<StructValue, DynamicStructType> {
   private final NameToTypeResolver resolver;

   public StaticStructureDynamicStructureConverter(NameToTypeResolver resolver) {
      Validate.notNull(resolver);
      this.resolver = resolver;
   }

   public Object fromValue(StructValue value, DynamicStructType declaredType, TypeConverter typeConverter) {
      Type type = this.resolver.resolve(value.getName());
      return type != null ? typeConverter.convertToJava(value, type) : new DynamicStructureImpl(value, typeConverter);
   }

   public DataValue toValue(Object binding, DynamicStructType declaredType, TypeConverter typeConverter) {
      if (binding instanceof StaticStructure) {
         StaticStructure struct = (StaticStructure)binding;
         Type type = struct._getType();
         return typeConverter.convertToVapi(binding, type);
      } else {
         Structure struct = (Structure)ConvertUtil.narrowType(binding, Structure.class);
         return struct._getDataValue();
      }
   }
}
