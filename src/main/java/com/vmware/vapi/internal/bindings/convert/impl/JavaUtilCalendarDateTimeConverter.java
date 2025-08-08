package com.vmware.vapi.internal.bindings.convert.impl;

import com.vmware.vapi.data.StringValue;
import com.vmware.vapi.internal.bindings.convert.PrimitiveConverter;
import com.vmware.vapi.internal.util.DateTimeConverter;
import java.util.Calendar;

public final class JavaUtilCalendarDateTimeConverter implements PrimitiveConverter<StringValue> {
   private final DateTimeConverter converter = new DateTimeConverter();

   public Calendar fromValue(StringValue value) {
      return this.converter.fromStringValue(value.getValue());
   }

   public StringValue toValue(Object primitiveBinding) {
      Calendar calendar = (Calendar)ConvertUtil.narrowType(primitiveBinding, Calendar.class);
      return new StringValue(this.converter.toStringValue(calendar));
   }
}
