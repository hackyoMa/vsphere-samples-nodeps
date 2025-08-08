package vmware.samples.common.authentication;

import com.vmware.vapi.client.ApiClient;
import com.vmware.vapi.vmc.client.VmcClients;

public class VmcAuthenticationHelper {
   public static final String CSP_AUTHORIZATION_URL = "/csp/gateway/am/api/auth/api-tokens/authorize";

   public ApiClient newVmcClient(String vmcServer, String cspServer, String refreshToken) {
      String cspUrl = "https://" + cspServer + "/csp/gateway/am/api/auth/api-tokens/authorize";
      String vmcUrl = "https://" + vmcServer;
      return VmcClients.custom().setBaseUrl(vmcUrl).setAuthorizationUrl(cspUrl).setRefreshToken(refreshToken.toCharArray()).build();
   }
}
