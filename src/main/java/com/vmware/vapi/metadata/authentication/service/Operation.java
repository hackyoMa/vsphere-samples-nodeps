package com.vmware.vapi.metadata.authentication.service;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vapi.metadata.authentication.OperationInfo;
import java.util.List;

public interface Operation extends Service, OperationTypes {
   List<String> list(String var1);

   List<String> list(String var1, InvocationConfig var2);

   void list(String var1, AsyncCallback<List<String>> var2);

   void list(String var1, AsyncCallback<List<String>> var2, InvocationConfig var3);

   OperationInfo get(String var1, String var2);

   OperationInfo get(String var1, String var2, InvocationConfig var3);

   void get(String var1, String var2, AsyncCallback<OperationInfo> var3);

   void get(String var1, String var2, AsyncCallback<OperationInfo> var3, InvocationConfig var4);
}
