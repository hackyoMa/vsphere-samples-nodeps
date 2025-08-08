package com.vmware.vapi.internal.protocol.client.rest.authn;

public class OauthAuthenticationAppender extends HeaderAuthenticationAppenderBase {
   protected String getHeaderName() {
      return "Authorization";
   }

   protected String getHeaderValue(String token) {
      return String.format("Bearer %s", token);
   }
}
