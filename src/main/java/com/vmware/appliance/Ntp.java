package com.vmware.appliance;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;

public interface Ntp extends Service, NtpTypes {
   List<NtpTypes.TestRunStatus> test(List<String> var1);

   List<NtpTypes.TestRunStatus> test(List<String> var1, InvocationConfig var2);

   void test(List<String> var1, AsyncCallback<List<NtpTypes.TestRunStatus>> var2);

   void test(List<String> var1, AsyncCallback<List<NtpTypes.TestRunStatus>> var2, InvocationConfig var3);

   void set(List<String> var1);

   void set(List<String> var1, InvocationConfig var2);

   void set(List<String> var1, AsyncCallback<Void> var2);

   void set(List<String> var1, AsyncCallback<Void> var2, InvocationConfig var3);

   List<String> get();

   List<String> get(InvocationConfig var1);

   void get(AsyncCallback<List<String>> var1);

   void get(AsyncCallback<List<String>> var1, InvocationConfig var2);
}
