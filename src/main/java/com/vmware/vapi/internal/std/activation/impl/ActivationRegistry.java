package com.vmware.vapi.internal.std.activation.impl;

import com.vmware.vapi.core.MethodIdentifier;

public interface ActivationRegistry {
   void register(String var1, MethodIdentifier var2) throws IllegalArgumentException, IllegalStateException;

   void unregister(String var1) throws IllegalArgumentException;
}
