package com.vmware.vapi.internal.protocol.client.rest.authn;

import org.apache.commons.lang.Validate;

public class CustomHeaderAuthenticationAppender extends HeaderAuthenticationAppenderBase {
   private final String headerName;

   public CustomHeaderAuthenticationAppender(String headerName) {
      Validate.notEmpty(headerName);
      this.headerName = headerName;
   }

   protected String getHeaderName() {
      return this.headerName;
   }

   protected String getHeaderValue(String token) {
      return token;
   }
}
