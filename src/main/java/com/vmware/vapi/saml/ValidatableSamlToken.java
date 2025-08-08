package com.vmware.vapi.saml;

import com.vmware.vapi.saml.exception.InvalidTokenException;
import java.security.cert.X509Certificate;

public interface ValidatableSamlToken extends SamlToken {
   void validate(X509Certificate[] var1, long var2) throws InvalidTokenException;
}
