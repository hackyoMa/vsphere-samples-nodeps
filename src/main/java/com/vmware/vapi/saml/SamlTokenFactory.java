package com.vmware.vapi.saml;

import com.vmware.vapi.saml.exception.InvalidTokenException;
import java.security.cert.X509Certificate;
import org.w3c.dom.Element;

public interface SamlTokenFactory {
   SamlToken parseToken(Element var1, X509Certificate[] var2, long var3) throws InvalidTokenException;

   SamlToken parseToken(Element var1, X509Certificate... var2) throws InvalidTokenException;

   SamlToken parseToken(Element var1) throws InvalidTokenException;

   SamlToken parseToken(String var1, X509Certificate[] var2, long var3) throws InvalidTokenException;

   SamlToken parseToken(String var1, X509Certificate... var2) throws InvalidTokenException;

   SamlToken parseToken(String var1) throws InvalidTokenException;
}
