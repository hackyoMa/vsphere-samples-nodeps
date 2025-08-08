package com.vmware.vapi.dsig.json;

import java.security.cert.X509Certificate;

public interface StsTrustChain {
   X509Certificate[] getStsTrustChain();
}
