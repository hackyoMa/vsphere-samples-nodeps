package com.vmware.vapi.metadata.cli;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;

public interface Command extends Service, CommandTypes {
   List<CommandTypes.Identity> list(String var1);

   List<CommandTypes.Identity> list(String var1, InvocationConfig var2);

   void list(String var1, AsyncCallback<List<CommandTypes.Identity>> var2);

   void list(String var1, AsyncCallback<List<CommandTypes.Identity>> var2, InvocationConfig var3);

   CommandTypes.Info get(CommandTypes.Identity var1);

   CommandTypes.Info get(CommandTypes.Identity var1, InvocationConfig var2);

   void get(CommandTypes.Identity var1, AsyncCallback<CommandTypes.Info> var2);

   void get(CommandTypes.Identity var1, AsyncCallback<CommandTypes.Info> var2, InvocationConfig var3);

   String fingerprint();

   String fingerprint(InvocationConfig var1);

   void fingerprint(AsyncCallback<String> var1);

   void fingerprint(AsyncCallback<String> var1, InvocationConfig var2);
}
