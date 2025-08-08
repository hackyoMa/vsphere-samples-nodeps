package com.vmware.vapi.internal.cis.authn;

import com.vmware.vapi.dsig.json.SignatureException;
import com.vmware.vapi.saml.SamlToken;
import java.security.PrivateKey;

public interface Signer {
   String sign(String var1, SamlToken var2, PrivateKey var3) throws SignatureException;
}
