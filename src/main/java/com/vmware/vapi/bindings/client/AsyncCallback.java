package com.vmware.vapi.bindings.client;

import com.vmware.vapi.std.Progress;

public abstract class AsyncCallback<T> {
   public abstract void onProgress(Progress var1);

   public abstract void onResult(T var1);

   public abstract void onError(RuntimeException var1);
}
