package com.vmware.appliance;

import com.vmware.vapi.bindings.ApiEnumeration;
import java.util.Map;

public interface TimesyncTypes {
   public static final class TimeSyncMode extends ApiEnumeration<TimesyncTypes.TimeSyncMode> {
      public static final TimesyncTypes.TimeSyncMode DISABLED = new TimesyncTypes.TimeSyncMode("DISABLED");
      public static final TimesyncTypes.TimeSyncMode NTP = new TimesyncTypes.TimeSyncMode("NTP");
      public static final TimesyncTypes.TimeSyncMode HOST = new TimesyncTypes.TimeSyncMode("HOST");
      private static final long serialVersionUID = 1L;
      private static final TimesyncTypes.TimeSyncMode[] $VALUES;
      private static final Map<String, TimesyncTypes.TimeSyncMode> $NAME_TO_VALUE_MAP;

      private TimeSyncMode() {
         super(TimesyncTypes.TimeSyncMode.Values._UNKNOWN.name());
      }

      private TimeSyncMode(String name) {
         super(name);
      }

      public static TimesyncTypes.TimeSyncMode[] values() {
         return (TimesyncTypes.TimeSyncMode[])$VALUES.clone();
      }

      public static TimesyncTypes.TimeSyncMode valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            TimesyncTypes.TimeSyncMode predefined = (TimesyncTypes.TimeSyncMode)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new TimesyncTypes.TimeSyncMode(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == TimesyncTypes.TimeSyncMode.Values._UNKNOWN;
      }

      public TimesyncTypes.TimeSyncMode.Values getEnumValue() {
         try {
            return TimesyncTypes.TimeSyncMode.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return TimesyncTypes.TimeSyncMode.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new TimesyncTypes.TimeSyncMode[]{DISABLED, NTP, HOST};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         DISABLED,
         NTP,
         HOST,
         _UNKNOWN;
      }
   }
}
