package vmware.samples.sso;

import com.vmware.vsphereautomation.lookup.LookupServiceContent;
import com.vmware.vsphereautomation.lookup.LookupServiceRegistrationAttribute;
import com.vmware.vsphereautomation.lookup.LookupServiceRegistrationEndpoint;
import com.vmware.vsphereautomation.lookup.LookupServiceRegistrationEndpointType;
import com.vmware.vsphereautomation.lookup.LookupServiceRegistrationFilter;
import com.vmware.vsphereautomation.lookup.LookupServiceRegistrationInfo;
import com.vmware.vsphereautomation.lookup.LookupServiceRegistrationServiceType;
import com.vmware.vsphereautomation.lookup.LsPortType;
import com.vmware.vsphereautomation.lookup.LsService;
import com.vmware.vsphereautomation.lookup.ManagedObjectReference;
import com.vmware.vsphereautomation.lookup.RuntimeFaultFaultMsg;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.xml.ws.BindingProvider;
import org.w3c.dom.Element;
import vmware.samples.common.SslUtil;

public class LookupServiceHelper {
   private final String lookupServiceUrl;
   private final LsPortType lsPort;
   private final ManagedObjectReference serviceInstanceRef;
   private final LookupServiceContent lookupServiceContent;
   private final ManagedObjectReference serviceRegistration;

   public String getLookupServiceUrl() {
      return this.lookupServiceUrl;
   }

   public LsPortType getLsPort() {
      return this.lsPort;
   }

   public ManagedObjectReference getServiceInstanceRef() {
      return this.serviceInstanceRef;
   }

   public LookupServiceContent getLookupServiceContent() {
      return this.lookupServiceContent;
   }

   public ManagedObjectReference getServiceRegistration() {
      return this.serviceRegistration;
   }

   public LookupServiceHelper(String lookupServiceUrl) throws RuntimeFaultFaultMsg {
      this(lookupServiceUrl, (Element)null);
   }

   public LookupServiceHelper(String lookupServiceUrl, Element samlBearerTokenElement) throws RuntimeFaultFaultMsg {
      try {
         new URL(lookupServiceUrl);
      } catch (MalformedURLException var4) {
         throw new RuntimeException("Malformed lookup service url - " + var4);
      }

      this.lookupServiceUrl = lookupServiceUrl;
      SslUtil.trustAllHttpsCertificates();
      this.serviceInstanceRef = new ManagedObjectReference();
      this.serviceInstanceRef.setType("LookupServiceInstance");
      this.serviceInstanceRef.setValue("ServiceInstance");
      LsService lookupService = new LsService();
      this.lsPort = lookupService.getLsPort();
      ((BindingProvider)this.lsPort).getRequestContext().put("javax.xml.ws.service.endpoint.address", lookupServiceUrl);
      this.lookupServiceContent = this.lsPort.retrieveServiceContent(this.serviceInstanceRef);
      this.serviceRegistration = this.lookupServiceContent.getServiceRegistration();
   }

   public String findSsoServer() throws RuntimeFaultFaultMsg {
      Map<String, String> result = this.getServiceEndpointUrl("com.vmware.cis", "cs.identity", "com.vmware.cis.cs.identity.sso", "wsTrust", (String)null);
      return ((String[])result.values().toArray(new String[0]))[0];
   }

   public Map<String, String> findSsoUrls() throws RuntimeFaultFaultMsg {
      return this.getServiceEndpointUrl("com.vmware.cis", "cs.identity", "com.vmware.cis.cs.identity.sso", "wsTrust", (String)null);
   }

   public String findSsoUrl() throws RuntimeFaultFaultMsg {
      Map<String, String> result = this.getServiceEndpointUrl("com.vmware.cis", "cs.identity", "com.vmware.cis.cs.identity.sso", "wsTrust", (String)null);
      return ((String[])result.values().toArray(new String[0]))[0];
   }

   public Map<String, String> findVapiUrls() throws RuntimeFaultFaultMsg {
      return this.getServiceEndpointUrl("com.vmware.cis", "cs.vapi", "com.vmware.vapi.endpoint", "vapi.json.https.public", (String)null);
   }

   public String findVapiUrl(String nodeId) throws RuntimeFaultFaultMsg {
      Map<String, String> result = this.getServiceEndpointUrl("com.vmware.cis", "cs.vapi", "com.vmware.vapi.endpoint", "vapi.json.https.public", nodeId);
      return (String)result.get(nodeId);
   }

   public Map<String, String> findVimUrls() throws RuntimeFaultFaultMsg {
      return this.getServiceEndpointUrl("com.vmware.cis", "vcenterserver", "com.vmware.vim", "vmomi", (String)null);
   }

   public String findVimUrl(String nodeId) throws RuntimeFaultFaultMsg {
      Map<String, String> result = this.getServiceEndpointUrl("com.vmware.cis", "vcenterserver", "com.vmware.vim", "vmomi", nodeId);
      return (String)result.get(nodeId);
   }

   public Map<String, String> findVimPbmUrls() throws RuntimeFaultFaultMsg {
      return this.getServiceEndpointUrl("com.vmware.vim.sms", "sms", "com.vmware.vim.pbm", "https", (String)null);
   }

   public String findVimPbmUrl(String nodeId) throws RuntimeFaultFaultMsg {
      Map<String, String> result = this.getServiceEndpointUrl("com.vmware.vim.sms", "sms", "com.vmware.vim.pbm", "https", nodeId);
      return (String)result.get(nodeId);
   }

   public Map<String, String> findMgmtNodes() throws RuntimeFaultFaultMsg {
      LookupServiceRegistrationServiceType filterServiceType = new LookupServiceRegistrationServiceType();
      filterServiceType.setProduct("com.vmware.cis");
      filterServiceType.setType("vcenterserver");
      LookupServiceRegistrationEndpointType filterEndpointType = new LookupServiceRegistrationEndpointType();
      filterEndpointType.setProtocol("vmomi");
      filterEndpointType.setType("com.vmware.vim");
      LookupServiceRegistrationFilter filterCriteria = new LookupServiceRegistrationFilter();
      filterCriteria.setServiceType(filterServiceType);
      filterCriteria.setEndpointType(filterEndpointType);
      Map<String, String> retVal = new HashMap();
      List<LookupServiceRegistrationInfo> results = this.lsPort.list(this.serviceRegistration, filterCriteria);
      Iterator var6 = results.iterator();

      while(var6.hasNext()) {
         LookupServiceRegistrationInfo service = (LookupServiceRegistrationInfo)var6.next();
         Iterator var8 = service.getServiceAttributes().iterator();

         while(var8.hasNext()) {
            LookupServiceRegistrationAttribute serviceAttr = (LookupServiceRegistrationAttribute)var8.next();
            if ("com.vmware.vim.vcenter.instanceName".equals(serviceAttr.getKey())) {
               retVal.put(serviceAttr.getValue(), service.getNodeId());
            }
         }
      }

      return retVal;
   }

   public String getMgmtNodeId(String instanceName) throws RuntimeFaultFaultMsg {
      Map<String, String> nodes = this.findMgmtNodes();
      return (String)nodes.get(instanceName);
   }

   public String getMgmtNodeInstanceName(String nodeId) throws RuntimeFaultFaultMsg {
      Map<String, String> nodes = this.findMgmtNodes();
      Iterator var3 = nodes.keySet().iterator();

      String name;
      do {
         if (!var3.hasNext()) {
            return null;
         }

         name = (String)var3.next();
      } while(!nodeId.equals(nodes.get(name)));

      return name;
   }

   public String getDefaultMgmtNode() throws RuntimeFaultFaultMsg, LookupServiceHelper.MultipleManagementNodeException {
      Map<String, String> nodes = this.findMgmtNodes();
      if (nodes.size() == 1) {
         return ((String[])nodes.values().toArray(new String[0]))[0];
      } else if (nodes.size() > 1) {
         throw new LookupServiceHelper.MultipleManagementNodeException(nodes);
      } else {
         throw new RuntimeException("No Management Node found");
      }
   }

   private Map<String, String> getServiceEndpointUrl(String productType, String serviceType, String endpointType, String endpointProtocol, String mgmtNodeId) throws RuntimeFaultFaultMsg {
      LookupServiceRegistrationServiceType filterServiceType = new LookupServiceRegistrationServiceType();
      filterServiceType.setProduct(productType);
      filterServiceType.setType(serviceType);
      LookupServiceRegistrationEndpointType filterEndpointType = new LookupServiceRegistrationEndpointType();
      filterEndpointType.setProtocol(endpointProtocol);
      filterEndpointType.setType(endpointType);
      LookupServiceRegistrationFilter filterCriteria = new LookupServiceRegistrationFilter();
      filterCriteria.setServiceType(filterServiceType);
      filterCriteria.setEndpointType(filterEndpointType);
      if (mgmtNodeId != null) {
         filterCriteria.setNodeId(mgmtNodeId);
      }

      Map<String, String> retVal = new HashMap();
      List<LookupServiceRegistrationInfo> results = this.lsPort.list(this.serviceRegistration, filterCriteria);
      Iterator var11 = results.iterator();

      while(var11.hasNext()) {
         LookupServiceRegistrationInfo lookupServiceRegistrationInfo = (LookupServiceRegistrationInfo)var11.next();
         LookupServiceRegistrationEndpoint lookupServiceRegistrationEndpoint = (LookupServiceRegistrationEndpoint)lookupServiceRegistrationInfo.getServiceEndpoints().get(0);
         if (lookupServiceRegistrationEndpoint != null) {
            String nodeId = lookupServiceRegistrationInfo.getNodeId();
            String url = lookupServiceRegistrationEndpoint.getUrl();
            retVal.put(nodeId, url);
         }
      }

      return retVal;
   }

   private class MultipleManagementNodeException extends Exception {
      private static final long serialVersionUID = -6179103331243513328L;
      Map<String, String> nodes;

      public MultipleManagementNodeException(Map<String, String> nodes) {
         this.nodes = nodes;
      }

      public String getMessage() {
         String separator = System.getProperty("line.separator");
         String message = "Multiple Management Node Found on server";

         String name;
         for(Iterator var3 = this.nodes.keySet().iterator(); var3.hasNext(); message = message + String.format(separator + "Node name: %s uuid: %s", name, this.nodes.get(name))) {
            name = (String)var3.next();
         }

         return message;
      }
   }
}
