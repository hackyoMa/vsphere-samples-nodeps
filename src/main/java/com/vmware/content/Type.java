package com.vmware.content;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;

public interface Type extends Service, TypeTypes {
   List<TypeTypes.Info> list();

   List<TypeTypes.Info> list(InvocationConfig var1);

   void list(AsyncCallback<List<TypeTypes.Info>> var1);

   void list(AsyncCallback<List<TypeTypes.Info>> var1, InvocationConfig var2);
}
