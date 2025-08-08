package com.vmware.vapi.internal.bindings.convert.impl;

import com.vmware.vapi.data.StringValue;
import com.vmware.vapi.internal.bindings.convert.PrimitiveConverter;
import com.vmware.vapi.internal.util.Rfc3339DateTimeConverter;
import java.util.Calendar;

public final class JavaUtilCalendarRfc3339DateTimeConverter implements PrimitiveConverter<StringValue> {
   private final Rfc3339DateTimeConverter converter = new Rfc3339DateTimeConverter();

   public Calendar fromValue(StringValue value) {
      return this.converter.fromStringValue(value.getValue());
   }

   public StringValue toValue(Object primitiveBinding) {
      Calendar calendar = (Calendar)ConvertUtil.narrowType(primitiveBinding, Calendar.class);
      return new StringValue(this.converter.toStringValue(calendar));
   }
}
