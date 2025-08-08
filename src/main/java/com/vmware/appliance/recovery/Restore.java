package com.vmware.appliance.recovery;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface Restore extends Service, RestoreTypes {
   RestoreTypes.Metadata validate(RestoreTypes.RestoreRequest var1);

   RestoreTypes.Metadata validate(RestoreTypes.RestoreRequest var1, InvocationConfig var2);

   void validate(RestoreTypes.RestoreRequest var1, AsyncCallback<RestoreTypes.Metadata> var2);

   void validate(RestoreTypes.RestoreRequest var1, AsyncCallback<RestoreTypes.Metadata> var2, InvocationConfig var3);
}
