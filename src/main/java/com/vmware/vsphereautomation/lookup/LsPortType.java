package com.vmware.vsphereautomation.lookup;

import java.util.List;
import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebResult;
import javax.jws.WebService;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.ws.RequestWrapper;
import javax.xml.ws.ResponseWrapper;

@WebService(
   name = "LsPortType",
   targetNamespace = "urn:lookup"
)
@XmlSeeAlso({ObjectFactory.class})
public interface LsPortType {
   @WebMethod(
      operationName = "RetrieveHaBackupConfiguration",
      action = "urn:lookup/2.0"
   )
   @WebResult(
      name = "returnval",
      targetNamespace = "urn:lookup"
   )
   @RequestWrapper(
      localName = "RetrieveHaBackupConfiguration",
      targetNamespace = "urn:lookup",
      className = "com.vmware.vsphereautomation.lookup.RetrieveHaBackupConfigurationRequestType"
   )
   @ResponseWrapper(
      localName = "RetrieveHaBackupConfigurationResponse",
      targetNamespace = "urn:lookup",
      className = "com.vmware.vsphereautomation.lookup.RetrieveHaBackupConfigurationResponse"
   )
   LookupHaBackupNodeConfiguration retrieveHaBackupConfiguration(@WebParam(name = "_this",targetNamespace = "urn:lookup") ManagedObjectReference var1) throws RuntimeFaultFaultMsg;

   @WebMethod(
      operationName = "SetLocale",
      action = "urn:lookup/2.0"
   )
   @WebResult(
      name = "returnval",
      targetNamespace = "urn:lookup"
   )
   @RequestWrapper(
      localName = "SetLocale",
      targetNamespace = "urn:lookup",
      className = "com.vmware.vsphereautomation.lookup.SetLocaleRequestType"
   )
   @ResponseWrapper(
      localName = "SetLocaleResponse",
      targetNamespace = "urn:lookup",
      className = "com.vmware.vsphereautomation.lookup.SetLocaleResponse"
   )
   String setLocale(@WebParam(name = "_this",targetNamespace = "urn:lookup") ManagedObjectReference var1, @WebParam(name = "locale",targetNamespace = "urn:lookup") String var2) throws RuntimeFaultFaultMsg;

   @WebMethod(
      operationName = "GetLocale",
      action = "urn:lookup/2.0"
   )
   @WebResult(
      name = "returnval",
      targetNamespace = "urn:lookup"
   )
   @RequestWrapper(
      localName = "GetLocale",
      targetNamespace = "urn:lookup",
      className = "com.vmware.vsphereautomation.lookup.GetLocaleRequestType"
   )
   @ResponseWrapper(
      localName = "GetLocaleResponse",
      targetNamespace = "urn:lookup",
      className = "com.vmware.vsphereautomation.lookup.GetLocaleResponse"
   )
   String getLocale(@WebParam(name = "_this",targetNamespace = "urn:lookup") ManagedObjectReference var1) throws RuntimeFaultFaultMsg;

   @WebMethod(
      operationName = "RetrieveServiceContent",
      action = "urn:lookup/2.0"
   )
   @WebResult(
      name = "returnval",
      targetNamespace = "urn:lookup"
   )
   @RequestWrapper(
      localName = "RetrieveServiceContent",
      targetNamespace = "urn:lookup",
      className = "com.vmware.vsphereautomation.lookup.RetrieveServiceContentRequestType"
   )
   @ResponseWrapper(
      localName = "RetrieveServiceContentResponse",
      targetNamespace = "urn:lookup",
      className = "com.vmware.vsphereautomation.lookup.RetrieveServiceContentResponse"
   )
   LookupServiceContent retrieveServiceContent(@WebParam(name = "_this",targetNamespace = "urn:lookup") ManagedObjectReference var1) throws RuntimeFaultFaultMsg;

   @WebMethod(
      operationName = "Create",
      action = "urn:lookup/2.0"
   )
   @RequestWrapper(
      localName = "Create",
      targetNamespace = "urn:lookup",
      className = "com.vmware.vsphereautomation.lookup.CreateRequestType"
   )
   @ResponseWrapper(
      localName = "CreateResponse",
      targetNamespace = "urn:lookup",
      className = "com.vmware.vsphereautomation.lookup.CreateResponse"
   )
   void create(@WebParam(name = "_this",targetNamespace = "urn:lookup") ManagedObjectReference var1, @WebParam(name = "serviceId",targetNamespace = "urn:lookup") String var2, @WebParam(name = "createSpec",targetNamespace = "urn:lookup") LookupServiceRegistrationCreateSpec var3) throws InvalidArgumentFaultMsg, LookupFaultEntryExistsFaultFaultMsg, RuntimeFaultFaultMsg, SecurityErrorFaultMsg;

   @WebMethod(
      operationName = "Delete",
      action = "urn:lookup/2.0"
   )
   @RequestWrapper(
      localName = "Delete",
      targetNamespace = "urn:lookup",
      className = "com.vmware.vsphereautomation.lookup.DeleteRequestType"
   )
   @ResponseWrapper(
      localName = "DeleteResponse",
      targetNamespace = "urn:lookup",
      className = "com.vmware.vsphereautomation.lookup.DeleteResponse"
   )
   void delete(@WebParam(name = "_this",targetNamespace = "urn:lookup") ManagedObjectReference var1, @WebParam(name = "serviceId",targetNamespace = "urn:lookup") String var2) throws LookupFaultEntryNotFoundFaultFaultMsg, RuntimeFaultFaultMsg, SecurityErrorFaultMsg;

   @WebMethod(
      operationName = "Set",
      action = "urn:lookup/2.0"
   )
   @RequestWrapper(
      localName = "Set",
      targetNamespace = "urn:lookup",
      className = "com.vmware.vsphereautomation.lookup.SetRequestType"
   )
   @ResponseWrapper(
      localName = "SetResponse",
      targetNamespace = "urn:lookup",
      className = "com.vmware.vsphereautomation.lookup.SetResponse"
   )
   void set(@WebParam(name = "_this",targetNamespace = "urn:lookup") ManagedObjectReference var1, @WebParam(name = "serviceId",targetNamespace = "urn:lookup") String var2, @WebParam(name = "serviceSpec",targetNamespace = "urn:lookup") LookupServiceRegistrationSetSpec var3) throws InvalidArgumentFaultMsg, LookupFaultEntryNotFoundFaultFaultMsg, RuntimeFaultFaultMsg, SecurityErrorFaultMsg;

   @WebMethod(
      operationName = "Get",
      action = "urn:lookup/2.0"
   )
   @WebResult(
      name = "returnval",
      targetNamespace = "urn:lookup"
   )
   @RequestWrapper(
      localName = "Get",
      targetNamespace = "urn:lookup",
      className = "com.vmware.vsphereautomation.lookup.GetRequestType"
   )
   @ResponseWrapper(
      localName = "GetResponse",
      targetNamespace = "urn:lookup",
      className = "com.vmware.vsphereautomation.lookup.GetResponse"
   )
   LookupServiceRegistrationInfo get(@WebParam(name = "_this",targetNamespace = "urn:lookup") ManagedObjectReference var1, @WebParam(name = "serviceId",targetNamespace = "urn:lookup") String var2) throws LookupFaultEntryNotFoundFaultFaultMsg, RuntimeFaultFaultMsg;

   @WebMethod(
      operationName = "List",
      action = "urn:lookup/2.0"
   )
   @WebResult(
      name = "returnval",
      targetNamespace = "urn:lookup"
   )
   @RequestWrapper(
      localName = "List",
      targetNamespace = "urn:lookup",
      className = "com.vmware.vsphereautomation.lookup.ListRequestType"
   )
   @ResponseWrapper(
      localName = "ListResponse",
      targetNamespace = "urn:lookup",
      className = "com.vmware.vsphereautomation.lookup.ListResponse"
   )
   List<LookupServiceRegistrationInfo> list(@WebParam(name = "_this",targetNamespace = "urn:lookup") ManagedObjectReference var1, @WebParam(name = "filterCriteria",targetNamespace = "urn:lookup") LookupServiceRegistrationFilter var2) throws RuntimeFaultFaultMsg;

   @WebMethod(
      operationName = "GetSiteId",
      action = "urn:lookup/2.0"
   )
   @WebResult(
      name = "returnval",
      targetNamespace = "urn:lookup"
   )
   @RequestWrapper(
      localName = "GetSiteId",
      targetNamespace = "urn:lookup",
      className = "com.vmware.vsphereautomation.lookup.GetSiteIdRequestType"
   )
   @ResponseWrapper(
      localName = "GetSiteIdResponse",
      targetNamespace = "urn:lookup",
      className = "com.vmware.vsphereautomation.lookup.GetSiteIdResponse"
   )
   String getSiteId(@WebParam(name = "_this",targetNamespace = "urn:lookup") ManagedObjectReference var1) throws RuntimeFaultFaultMsg;
}
