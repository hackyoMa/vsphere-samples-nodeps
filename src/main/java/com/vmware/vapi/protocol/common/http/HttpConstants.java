package com.vmware.vapi.protocol.common.http;

import java.util.Arrays;
import java.util.List;

public final class HttpConstants {
   public static final String HEADER_CONTENT_TYPE = "Content-Type";
   public static final String HEADER_USER_AGENT = "User-Agent";
   public static final String HEADER_ACCEPT = "Accept";
   public static final String CONTENT_TYPE_JSON = "application/json";
   public static final String CONTENT_TYPE_FRAMED = "application/vnd.vmware.vapi.framed";
   public static final List<String> RESERVED_HEADERS = Arrays.asList("Content-Type", "User-Agent", "Accept");

   private HttpConstants() {
   }
}
