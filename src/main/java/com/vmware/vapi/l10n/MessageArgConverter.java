package com.vmware.vapi.l10n;

import com.vmware.vapi.bindings.convert.ConverterException;
import com.vmware.vapi.internal.util.DateTimeConverter;
import java.util.Calendar;
import org.apache.commons.lang.Validate;

public class MessageArgConverter {
   public Calendar toCalendarArgument(String arg) {
      Validate.notNull(arg);

      try {
         return (new DateTimeConverter()).fromStringValue(arg);
      } catch (ConverterException var3) {
         throw new LocalizationException("Can't convert Calendar message argument", var3);
      }
   }

   public String fromCalendar(Calendar arg) {
      Validate.notNull(arg);

      try {
         return (new DateTimeConverter()).toStringValue(arg);
      } catch (ConverterException var3) {
         throw new LocalizationException("Can't convert Calendar message argument", var3);
      }
   }

   public Long toLong(String arg) {
      try {
         return Long.valueOf(arg);
      } catch (NumberFormatException var3) {
         throw new LocalizationException("Can't convert Long message argument", var3);
      }
   }

   public String fromLong(Long arg) {
      try {
         return Long.toString(arg);
      } catch (NumberFormatException var3) {
         throw new LocalizationException("Can't convert Long message argument", var3);
      }
   }

   public Double toDouble(String arg) {
      try {
         return Double.valueOf(arg);
      } catch (NumberFormatException var3) {
         throw new LocalizationException("Can't convert Double message argument", var3);
      }
   }

   public String fromDouble(Double arg) {
      try {
         return Double.toString(arg);
      } catch (NumberFormatException var3) {
         throw new LocalizationException("Can't convert Double message argument", var3);
      }
   }

   public String[] convertToStrings(Object[] args) {
      if (args == null) {
         return new String[0];
      } else {
         String[] result = new String[args.length];

         for(int i = 0; i < args.length; ++i) {
            result[i] = this.convertArgToString(args[i]);
         }

         return result;
      }
   }

   String convertArgToString(Object arg) {
      Validate.notNull(arg);
      if (arg.getClass() == Long.class) {
         return this.fromLong((Long)arg);
      } else if (arg.getClass() == Double.class) {
         return this.fromDouble((Double)arg);
      } else if (arg.getClass() == String.class) {
         return (String)arg;
      } else if (arg instanceof Calendar) {
         return this.fromCalendar((Calendar)arg);
      } else {
         throw new LocalizationException("Unsupported type for message argument: " + arg.getClass());
      }
   }
}
