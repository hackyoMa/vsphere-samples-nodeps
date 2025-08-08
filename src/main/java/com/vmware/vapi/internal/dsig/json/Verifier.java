package com.vmware.vapi.internal.dsig.json;

import com.vmware.vapi.dsig.json.SignatureException;
import java.util.Map;

public interface Verifier {
   long DEFAULT_CLOCK_TOLERANCE_SEC = 600L;

   boolean verifySignature(String var1, Map<String, Object> var2, long var3) throws SignatureException;
}
