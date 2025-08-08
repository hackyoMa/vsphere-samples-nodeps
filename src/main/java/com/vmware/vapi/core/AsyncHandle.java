package com.vmware.vapi.core;

import com.vmware.vapi.data.DataValue;

public abstract class AsyncHandle<T> {
   public abstract void updateProgress(DataValue var1);

   public abstract void setResult(T var1);

   public abstract void setError(RuntimeException var1);
}
