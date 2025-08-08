package com.vmware.vmc.orgs.account_link;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vmc.model.AwsCustomerConnectedAccount;
import java.util.List;

public interface ConnectedAccounts extends Service, ConnectedAccountsTypes {
   AwsCustomerConnectedAccount delete(String var1, String var2, Boolean var3);

   AwsCustomerConnectedAccount delete(String var1, String var2, Boolean var3, InvocationConfig var4);

   void delete(String var1, String var2, Boolean var3, AsyncCallback<AwsCustomerConnectedAccount> var4);

   void delete(String var1, String var2, Boolean var3, AsyncCallback<AwsCustomerConnectedAccount> var4, InvocationConfig var5);

   List<AwsCustomerConnectedAccount> get(String var1);

   List<AwsCustomerConnectedAccount> get(String var1, InvocationConfig var2);

   void get(String var1, AsyncCallback<List<AwsCustomerConnectedAccount>> var2);

   void get(String var1, AsyncCallback<List<AwsCustomerConnectedAccount>> var2, InvocationConfig var3);
}
