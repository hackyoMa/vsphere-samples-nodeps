package com.vmware.content.library.item;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;

public interface File extends Service, FileTypes {
   FileTypes.Info get(String var1, String var2);

   FileTypes.Info get(String var1, String var2, InvocationConfig var3);

   void get(String var1, String var2, AsyncCallback<FileTypes.Info> var3);

   void get(String var1, String var2, AsyncCallback<FileTypes.Info> var3, InvocationConfig var4);

   List<FileTypes.Info> list(String var1);

   List<FileTypes.Info> list(String var1, InvocationConfig var2);

   void list(String var1, AsyncCallback<List<FileTypes.Info>> var2);

   void list(String var1, AsyncCallback<List<FileTypes.Info>> var2, InvocationConfig var3);
}
