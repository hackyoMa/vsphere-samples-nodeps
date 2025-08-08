package com.vmware.vapi.internal.bindings;

import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.IntegerValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.std.Progress;
import org.apache.commons.lang.Validate;

public final class ProgressConverter {
   public static final String PROGRESS_STRUCT_NAME = "com.vmware.vapi.std.progress";
   public static final String PROGRESS_FIELD_MIN = "min";
   public static final String PROGRESS_FIELD_MAX = "max";
   public static final String PROGRESS_FIELD_CURRENT = "current";

   public static StructValue toValue(Progress progress) {
      Validate.notNull(progress);
      StructValue s = new StructValue("com.vmware.vapi.std.progress");
      s.setField("min", progress.getMin());
      s.setField("max", progress.getMax());
      s.setField("current", progress.getCurrent());
      return s;
   }

   public static Progress fromValue(DataValue value) {
      Validate.notNull(value);
      if (!(value instanceof StructValue)) {
         throw new BindingsException(String.format("Invalid progress notification format: expected structure '%s', found '%s' value", "com.vmware.vapi.std.progress", value.getType().name()));
      } else {
         StructValue s = (StructValue)value;
         if (!"com.vmware.vapi.std.progress".equals(s.getName())) {
            throw new BindingsException(String.format("Invalid progress notification format: expected structure '%s', found structure '%s'", "com.vmware.vapi.std.progress", s.getName()));
         } else {
            long min = getProgressField(s, "min");
            long max = getProgressField(s, "max");
            long current = getProgressField(s, "current");

            try {
               return new Progress(min, max, current);
            } catch (IllegalArgumentException var9) {
               throw new BindingsException("Invalid progress notification: " + var9.getMessage(), var9);
            }
         }
      }
   }

   private static long getProgressField(StructValue progressStruct, String fieldName) {
      if (!progressStruct.hasField(fieldName)) {
         throw new BindingsException(String.format("Invalid progress notification format: missing field '%s'", fieldName));
      } else {
         DataValue fieldValue = progressStruct.getField(fieldName);
         if (!(fieldValue instanceof IntegerValue)) {
            throw new BindingsException(String.format("Invalid progress notification format: expected integer field '%s', found '%s' value", fieldName, fieldValue.getType().name()));
         } else {
            return ((IntegerValue)fieldValue).getValue();
         }
      }
   }
}
