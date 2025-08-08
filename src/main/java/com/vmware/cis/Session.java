package com.vmware.cis;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface Session extends Service, SessionTypes {
   char[] create();

   char[] create(InvocationConfig var1);

   void create(AsyncCallback<char[]> var1);

   void create(AsyncCallback<char[]> var1, InvocationConfig var2);

   void delete();

   void delete(InvocationConfig var1);

   void delete(AsyncCallback<Void> var1);

   void delete(AsyncCallback<Void> var1, InvocationConfig var2);

   SessionTypes.Info get();

   SessionTypes.Info get(InvocationConfig var1);

   void get(AsyncCallback<SessionTypes.Info> var1);

   void get(AsyncCallback<SessionTypes.Info> var1, InvocationConfig var2);
}
