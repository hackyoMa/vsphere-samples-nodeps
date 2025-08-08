package com.vmware.vapi.protocol;

public final class Constants {
   public static final String RAW_REQUEST_LOGGING_SYS_PROP = "com.vmware.vapi.runtime.log.raw.request";

   public static boolean shouldLogRawRequestResponse() {
      String rawLogging = System.getProperty("com.vmware.vapi.runtime.log.raw.request");
      return Boolean.valueOf(rawLogging);
   }
}
