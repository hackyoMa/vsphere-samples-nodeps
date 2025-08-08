package com.vmware.vmc.orgs;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vmc.model.SubscriptionDetails;
import com.vmware.vmc.model.SubscriptionRequest;
import com.vmware.vmc.model.Task;
import java.util.List;

public interface Subscriptions extends Service, SubscriptionsTypes {
   Task create(String var1, SubscriptionRequest var2);

   Task create(String var1, SubscriptionRequest var2, InvocationConfig var3);

   void create(String var1, SubscriptionRequest var2, AsyncCallback<Task> var3);

   void create(String var1, SubscriptionRequest var2, AsyncCallback<Task> var3, InvocationConfig var4);

   Task delete(String var1, String var2);

   Task delete(String var1, String var2, InvocationConfig var3);

   void delete(String var1, String var2, AsyncCallback<Task> var3);

   void delete(String var1, String var2, AsyncCallback<Task> var3, InvocationConfig var4);

   SubscriptionDetails get(String var1, String var2);

   SubscriptionDetails get(String var1, String var2, InvocationConfig var3);

   void get(String var1, String var2, AsyncCallback<SubscriptionDetails> var3);

   void get(String var1, String var2, AsyncCallback<SubscriptionDetails> var3, InvocationConfig var4);

   List<SubscriptionDetails> get0(String var1, String var2);

   List<SubscriptionDetails> get0(String var1, String var2, InvocationConfig var3);

   void get0(String var1, String var2, AsyncCallback<List<SubscriptionDetails>> var3);

   void get0(String var1, String var2, AsyncCallback<List<SubscriptionDetails>> var3, InvocationConfig var4);
}
