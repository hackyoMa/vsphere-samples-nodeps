package com.vmware.content.library.item.updatesession;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;

public interface File extends Service, FileTypes {
   FileTypes.ValidationResult validate(String var1);

   FileTypes.ValidationResult validate(String var1, InvocationConfig var2);

   void validate(String var1, AsyncCallback<FileTypes.ValidationResult> var2);

   void validate(String var1, AsyncCallback<FileTypes.ValidationResult> var2, InvocationConfig var3);

   FileTypes.Info add(String var1, FileTypes.AddSpec var2);

   FileTypes.Info add(String var1, FileTypes.AddSpec var2, InvocationConfig var3);

   void add(String var1, FileTypes.AddSpec var2, AsyncCallback<FileTypes.Info> var3);

   void add(String var1, FileTypes.AddSpec var2, AsyncCallback<FileTypes.Info> var3, InvocationConfig var4);

   void remove(String var1, String var2);

   void remove(String var1, String var2, InvocationConfig var3);

   void remove(String var1, String var2, AsyncCallback<Void> var3);

   void remove(String var1, String var2, AsyncCallback<Void> var3, InvocationConfig var4);

   List<FileTypes.Info> list(String var1);

   List<FileTypes.Info> list(String var1, InvocationConfig var2);

   void list(String var1, AsyncCallback<List<FileTypes.Info>> var2);

   void list(String var1, AsyncCallback<List<FileTypes.Info>> var2, InvocationConfig var3);

   FileTypes.Info get(String var1, String var2);

   FileTypes.Info get(String var1, String var2, InvocationConfig var3);

   void get(String var1, String var2, AsyncCallback<FileTypes.Info> var3);

   void get(String var1, String var2, AsyncCallback<FileTypes.Info> var3, InvocationConfig var4);
}
