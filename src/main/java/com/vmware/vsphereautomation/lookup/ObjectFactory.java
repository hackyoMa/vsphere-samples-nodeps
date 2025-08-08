package com.vmware.vsphereautomation.lookup;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;

@XmlRegistry
public class ObjectFactory {
   private static final QName _HostNotReachableFault_QNAME = new QName("urn:lookup", "HostNotReachableFault");
   private static final QName _RequestCanceledFault_QNAME = new QName("urn:lookup", "RequestCanceledFault");
   private static final QName _Create_QNAME = new QName("urn:lookup", "Create");
   private static final QName _LookupFaultServiceFaultFault_QNAME = new QName("urn:lookup", "LookupFaultServiceFaultFault");
   private static final QName _Set_QNAME = new QName("urn:lookup", "Set");
   private static final QName _Delete_QNAME = new QName("urn:lookup", "Delete");
   private static final QName _NotEnoughLicensesFault_QNAME = new QName("urn:lookup", "NotEnoughLicensesFault");
   private static final QName _LookupFaultEntryExistsFaultFault_QNAME = new QName("urn:lookup", "LookupFaultEntryExistsFaultFault");
   private static final QName _VersionURI_QNAME = new QName("urn:lookup", "versionURI");
   private static final QName _List_QNAME = new QName("urn:lookup", "List");
   private static final QName _UnexpectedFaultFault_QNAME = new QName("urn:lookup", "UnexpectedFaultFault");
   private static final QName _RuntimeFaultFault_QNAME = new QName("urn:lookup", "RuntimeFaultFault");
   private static final QName _HostCommunicationFault_QNAME = new QName("urn:lookup", "HostCommunicationFault");
   private static final QName _ManagedObjectNotFoundFault_QNAME = new QName("urn:lookup", "ManagedObjectNotFoundFault");
   private static final QName _SetLocale_QNAME = new QName("urn:lookup", "SetLocale");
   private static final QName _MethodNotFoundFault_QNAME = new QName("urn:lookup", "MethodNotFoundFault");
   private static final QName _RetrieveServiceContent_QNAME = new QName("urn:lookup", "RetrieveServiceContent");
   private static final QName _InvalidArgumentFault_QNAME = new QName("urn:lookup", "InvalidArgumentFault");
   private static final QName _RetrieveHaBackupConfiguration_QNAME = new QName("urn:lookup", "RetrieveHaBackupConfiguration");
   private static final QName _GetLocale_QNAME = new QName("urn:lookup", "GetLocale");
   private static final QName _Get_QNAME = new QName("urn:lookup", "Get");
   private static final QName _LookupFaultEntryNotFoundFaultFault_QNAME = new QName("urn:lookup", "LookupFaultEntryNotFoundFaultFault");
   private static final QName _LookupFaultUnsupportedSiteFaultFault_QNAME = new QName("urn:lookup", "LookupFaultUnsupportedSiteFaultFault");
   private static final QName _NotImplementedFault_QNAME = new QName("urn:lookup", "NotImplementedFault");
   private static final QName _InvalidRequestFault_QNAME = new QName("urn:lookup", "InvalidRequestFault");
   private static final QName _MethodFaultFault_QNAME = new QName("urn:lookup", "MethodFaultFault");
   private static final QName _InvalidTypeFault_QNAME = new QName("urn:lookup", "InvalidTypeFault");
   private static final QName _SecurityErrorFault_QNAME = new QName("urn:lookup", "SecurityErrorFault");
   private static final QName _HostNotConnectedFault_QNAME = new QName("urn:lookup", "HostNotConnectedFault");
   private static final QName _NotSupportedFault_QNAME = new QName("urn:lookup", "NotSupportedFault");
   private static final QName _GetSiteId_QNAME = new QName("urn:lookup", "GetSiteId");
   private static final QName _SystemErrorFault_QNAME = new QName("urn:lookup", "SystemErrorFault");

   public UnexpectedFault createUnexpectedFault() {
      return new UnexpectedFault();
   }

   public GetSiteIdResponse createGetSiteIdResponse() {
      return new GetSiteIdResponse();
   }

   public RuntimeFault createRuntimeFault() {
      return new RuntimeFault();
   }

   public ManagedObjectNotFound createManagedObjectNotFound() {
      return new ManagedObjectNotFound();
   }

   public HostCommunication createHostCommunication() {
      return new HostCommunication();
   }

   public SetLocaleRequestType createSetLocaleRequestType() {
      return new SetLocaleRequestType();
   }

   public SetResponse createSetResponse() {
      return new SetResponse();
   }

   public GetResponse createGetResponse() {
      return new GetResponse();
   }

   public LookupServiceRegistrationInfo createLookupServiceRegistrationInfo() {
      return new LookupServiceRegistrationInfo();
   }

   public MethodNotFound createMethodNotFound() {
      return new MethodNotFound();
   }

   public RetrieveServiceContentResponse createRetrieveServiceContentResponse() {
      return new RetrieveServiceContentResponse();
   }

   public LookupServiceContent createLookupServiceContent() {
      return new LookupServiceContent();
   }

   public LookupFaultServiceFault createLookupFaultServiceFault() {
      return new LookupFaultServiceFault();
   }

   public HostNotReachable createHostNotReachable() {
      return new HostNotReachable();
   }

   public CreateRequestType createCreateRequestType() {
      return new CreateRequestType();
   }

   public RequestCanceled createRequestCanceled() {
      return new RequestCanceled();
   }

   public SetLocaleResponse createSetLocaleResponse() {
      return new SetLocaleResponse();
   }

   public NotEnoughLicenses createNotEnoughLicenses() {
      return new NotEnoughLicenses();
   }

   public LookupFaultEntryExistsFault createLookupFaultEntryExistsFault() {
      return new LookupFaultEntryExistsFault();
   }

   public SetRequestType createSetRequestType() {
      return new SetRequestType();
   }

   public DeleteRequestType createDeleteRequestType() {
      return new DeleteRequestType();
   }

   public ListRequestType createListRequestType() {
      return new ListRequestType();
   }

   public SecurityError createSecurityError() {
      return new SecurityError();
   }

   public ListResponse createListResponse() {
      return new ListResponse();
   }

   public RetrieveHaBackupConfigurationResponse createRetrieveHaBackupConfigurationResponse() {
      return new RetrieveHaBackupConfigurationResponse();
   }

   public LookupHaBackupNodeConfiguration createLookupHaBackupNodeConfiguration() {
      return new LookupHaBackupNodeConfiguration();
   }

   public HostNotConnected createHostNotConnected() {
      return new HostNotConnected();
   }

   public NotSupported createNotSupported() {
      return new NotSupported();
   }

   public GetSiteIdRequestType createGetSiteIdRequestType() {
      return new GetSiteIdRequestType();
   }

   public SystemError createSystemError() {
      return new SystemError();
   }

   public GetLocaleRequestType createGetLocaleRequestType() {
      return new GetLocaleRequestType();
   }

   public InvalidArgument createInvalidArgument() {
      return new InvalidArgument();
   }

   public RetrieveHaBackupConfigurationRequestType createRetrieveHaBackupConfigurationRequestType() {
      return new RetrieveHaBackupConfigurationRequestType();
   }

   public RetrieveServiceContentRequestType createRetrieveServiceContentRequestType() {
      return new RetrieveServiceContentRequestType();
   }

   public LookupFaultUnsupportedSiteFault createLookupFaultUnsupportedSiteFault() {
      return new LookupFaultUnsupportedSiteFault();
   }

   public LookupFaultEntryNotFoundFault createLookupFaultEntryNotFoundFault() {
      return new LookupFaultEntryNotFoundFault();
   }

   public DeleteResponse createDeleteResponse() {
      return new DeleteResponse();
   }

   public NotImplemented createNotImplemented() {
      return new NotImplemented();
   }

   public GetLocaleResponse createGetLocaleResponse() {
      return new GetLocaleResponse();
   }

   public GetRequestType createGetRequestType() {
      return new GetRequestType();
   }

   public CreateResponse createCreateResponse() {
      return new CreateResponse();
   }

   public MethodFault createMethodFault() {
      return new MethodFault();
   }

   public InvalidType createInvalidType() {
      return new InvalidType();
   }

   public InvalidRequest createInvalidRequest() {
      return new InvalidRequest();
   }

   public DynamicProperty createDynamicProperty() {
      return new DynamicProperty();
   }

   public LookupServiceRegistrationServiceType createLookupServiceRegistrationServiceType() {
      return new LookupServiceRegistrationServiceType();
   }

   public ArrayOfDynamicProperty createArrayOfDynamicProperty() {
      return new ArrayOfDynamicProperty();
   }

   public LookupServiceRegistrationCreateSpec createLookupServiceRegistrationCreateSpec() {
      return new LookupServiceRegistrationCreateSpec();
   }

   public ArrayOfKeyAnyValue createArrayOfKeyAnyValue() {
      return new ArrayOfKeyAnyValue();
   }

   public LookupServiceRegistrationEndpointType createLookupServiceRegistrationEndpointType() {
      return new LookupServiceRegistrationEndpointType();
   }

   public LookupServiceRegistrationFilter createLookupServiceRegistrationFilter() {
      return new LookupServiceRegistrationFilter();
   }

   public ArrayOfAnyType createArrayOfAnyType() {
      return new ArrayOfAnyType();
   }

   public LookupServiceRegistrationSetSpec createLookupServiceRegistrationSetSpec() {
      return new LookupServiceRegistrationSetSpec();
   }

   public ArrayOfString createArrayOfString() {
      return new ArrayOfString();
   }

   public KeyAnyValue createKeyAnyValue() {
      return new KeyAnyValue();
   }

   public ArrayOfLookupServiceRegistrationAttribute createArrayOfLookupServiceRegistrationAttribute() {
      return new ArrayOfLookupServiceRegistrationAttribute();
   }

   public LookupServiceRegistrationAttribute createLookupServiceRegistrationAttribute() {
      return new LookupServiceRegistrationAttribute();
   }

   public LookupServiceRegistrationCommonServiceInfo createLookupServiceRegistrationCommonServiceInfo() {
      return new LookupServiceRegistrationCommonServiceInfo();
   }

   public LocalizableMessage createLocalizableMessage() {
      return new LocalizableMessage();
   }

   public ArrayOfLookupServiceRegistrationInfo createArrayOfLookupServiceRegistrationInfo() {
      return new ArrayOfLookupServiceRegistrationInfo();
   }

   public DynamicData createDynamicData() {
      return new DynamicData();
   }

   public ArrayOfLocalizableMessage createArrayOfLocalizableMessage() {
      return new ArrayOfLocalizableMessage();
   }

   public LookupServiceRegistrationEndpoint createLookupServiceRegistrationEndpoint() {
      return new LookupServiceRegistrationEndpoint();
   }

   public ManagedObjectReference createManagedObjectReference() {
      return new ManagedObjectReference();
   }

   public LocalizedMethodFault createLocalizedMethodFault() {
      return new LocalizedMethodFault();
   }

   public LookupServiceRegistrationMutableServiceInfo createLookupServiceRegistrationMutableServiceInfo() {
      return new LookupServiceRegistrationMutableServiceInfo();
   }

   public DynamicArray createDynamicArray() {
      return new DynamicArray();
   }

   public ArrayOfLookupServiceRegistrationEndpoint createArrayOfLookupServiceRegistrationEndpoint() {
      return new ArrayOfLookupServiceRegistrationEndpoint();
   }

   @XmlElementDecl(
      namespace = "urn:lookup",
      name = "HostNotReachableFault"
   )
   public JAXBElement<HostNotReachable> createHostNotReachableFault(HostNotReachable var1) {
      return new JAXBElement(_HostNotReachableFault_QNAME, HostNotReachable.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:lookup",
      name = "RequestCanceledFault"
   )
   public JAXBElement<RequestCanceled> createRequestCanceledFault(RequestCanceled var1) {
      return new JAXBElement(_RequestCanceledFault_QNAME, RequestCanceled.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:lookup",
      name = "Create"
   )
   public JAXBElement<CreateRequestType> createCreate(CreateRequestType var1) {
      return new JAXBElement(_Create_QNAME, CreateRequestType.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:lookup",
      name = "LookupFaultServiceFaultFault"
   )
   public JAXBElement<LookupFaultServiceFault> createLookupFaultServiceFaultFault(LookupFaultServiceFault var1) {
      return new JAXBElement(_LookupFaultServiceFaultFault_QNAME, LookupFaultServiceFault.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:lookup",
      name = "Set"
   )
   public JAXBElement<SetRequestType> createSet(SetRequestType var1) {
      return new JAXBElement(_Set_QNAME, SetRequestType.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:lookup",
      name = "Delete"
   )
   public JAXBElement<DeleteRequestType> createDelete(DeleteRequestType var1) {
      return new JAXBElement(_Delete_QNAME, DeleteRequestType.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:lookup",
      name = "NotEnoughLicensesFault"
   )
   public JAXBElement<NotEnoughLicenses> createNotEnoughLicensesFault(NotEnoughLicenses var1) {
      return new JAXBElement(_NotEnoughLicensesFault_QNAME, NotEnoughLicenses.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:lookup",
      name = "LookupFaultEntryExistsFaultFault"
   )
   public JAXBElement<LookupFaultEntryExistsFault> createLookupFaultEntryExistsFaultFault(LookupFaultEntryExistsFault var1) {
      return new JAXBElement(_LookupFaultEntryExistsFaultFault_QNAME, LookupFaultEntryExistsFault.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:lookup",
      name = "versionURI"
   )
   public JAXBElement<String> createVersionURI(String var1) {
      return new JAXBElement(_VersionURI_QNAME, String.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:lookup",
      name = "List"
   )
   public JAXBElement<ListRequestType> createList(ListRequestType var1) {
      return new JAXBElement(_List_QNAME, ListRequestType.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:lookup",
      name = "UnexpectedFaultFault"
   )
   public JAXBElement<UnexpectedFault> createUnexpectedFaultFault(UnexpectedFault var1) {
      return new JAXBElement(_UnexpectedFaultFault_QNAME, UnexpectedFault.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:lookup",
      name = "RuntimeFaultFault"
   )
   public JAXBElement<RuntimeFault> createRuntimeFaultFault(RuntimeFault var1) {
      return new JAXBElement(_RuntimeFaultFault_QNAME, RuntimeFault.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:lookup",
      name = "HostCommunicationFault"
   )
   public JAXBElement<HostCommunication> createHostCommunicationFault(HostCommunication var1) {
      return new JAXBElement(_HostCommunicationFault_QNAME, HostCommunication.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:lookup",
      name = "ManagedObjectNotFoundFault"
   )
   public JAXBElement<ManagedObjectNotFound> createManagedObjectNotFoundFault(ManagedObjectNotFound var1) {
      return new JAXBElement(_ManagedObjectNotFoundFault_QNAME, ManagedObjectNotFound.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:lookup",
      name = "SetLocale"
   )
   public JAXBElement<SetLocaleRequestType> createSetLocale(SetLocaleRequestType var1) {
      return new JAXBElement(_SetLocale_QNAME, SetLocaleRequestType.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:lookup",
      name = "MethodNotFoundFault"
   )
   public JAXBElement<MethodNotFound> createMethodNotFoundFault(MethodNotFound var1) {
      return new JAXBElement(_MethodNotFoundFault_QNAME, MethodNotFound.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:lookup",
      name = "RetrieveServiceContent"
   )
   public JAXBElement<RetrieveServiceContentRequestType> createRetrieveServiceContent(RetrieveServiceContentRequestType var1) {
      return new JAXBElement(_RetrieveServiceContent_QNAME, RetrieveServiceContentRequestType.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:lookup",
      name = "InvalidArgumentFault"
   )
   public JAXBElement<InvalidArgument> createInvalidArgumentFault(InvalidArgument var1) {
      return new JAXBElement(_InvalidArgumentFault_QNAME, InvalidArgument.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:lookup",
      name = "RetrieveHaBackupConfiguration"
   )
   public JAXBElement<RetrieveHaBackupConfigurationRequestType> createRetrieveHaBackupConfiguration(RetrieveHaBackupConfigurationRequestType var1) {
      return new JAXBElement(_RetrieveHaBackupConfiguration_QNAME, RetrieveHaBackupConfigurationRequestType.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:lookup",
      name = "GetLocale"
   )
   public JAXBElement<GetLocaleRequestType> createGetLocale(GetLocaleRequestType var1) {
      return new JAXBElement(_GetLocale_QNAME, GetLocaleRequestType.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:lookup",
      name = "Get"
   )
   public JAXBElement<GetRequestType> createGet(GetRequestType var1) {
      return new JAXBElement(_Get_QNAME, GetRequestType.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:lookup",
      name = "LookupFaultEntryNotFoundFaultFault"
   )
   public JAXBElement<LookupFaultEntryNotFoundFault> createLookupFaultEntryNotFoundFaultFault(LookupFaultEntryNotFoundFault var1) {
      return new JAXBElement(_LookupFaultEntryNotFoundFaultFault_QNAME, LookupFaultEntryNotFoundFault.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:lookup",
      name = "LookupFaultUnsupportedSiteFaultFault"
   )
   public JAXBElement<LookupFaultUnsupportedSiteFault> createLookupFaultUnsupportedSiteFaultFault(LookupFaultUnsupportedSiteFault var1) {
      return new JAXBElement(_LookupFaultUnsupportedSiteFaultFault_QNAME, LookupFaultUnsupportedSiteFault.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:lookup",
      name = "NotImplementedFault"
   )
   public JAXBElement<NotImplemented> createNotImplementedFault(NotImplemented var1) {
      return new JAXBElement(_NotImplementedFault_QNAME, NotImplemented.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:lookup",
      name = "InvalidRequestFault"
   )
   public JAXBElement<InvalidRequest> createInvalidRequestFault(InvalidRequest var1) {
      return new JAXBElement(_InvalidRequestFault_QNAME, InvalidRequest.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:lookup",
      name = "MethodFaultFault"
   )
   public JAXBElement<MethodFault> createMethodFaultFault(MethodFault var1) {
      return new JAXBElement(_MethodFaultFault_QNAME, MethodFault.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:lookup",
      name = "InvalidTypeFault"
   )
   public JAXBElement<InvalidType> createInvalidTypeFault(InvalidType var1) {
      return new JAXBElement(_InvalidTypeFault_QNAME, InvalidType.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:lookup",
      name = "SecurityErrorFault"
   )
   public JAXBElement<SecurityError> createSecurityErrorFault(SecurityError var1) {
      return new JAXBElement(_SecurityErrorFault_QNAME, SecurityError.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:lookup",
      name = "HostNotConnectedFault"
   )
   public JAXBElement<HostNotConnected> createHostNotConnectedFault(HostNotConnected var1) {
      return new JAXBElement(_HostNotConnectedFault_QNAME, HostNotConnected.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:lookup",
      name = "NotSupportedFault"
   )
   public JAXBElement<NotSupported> createNotSupportedFault(NotSupported var1) {
      return new JAXBElement(_NotSupportedFault_QNAME, NotSupported.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:lookup",
      name = "GetSiteId"
   )
   public JAXBElement<GetSiteIdRequestType> createGetSiteId(GetSiteIdRequestType var1) {
      return new JAXBElement(_GetSiteId_QNAME, GetSiteIdRequestType.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "urn:lookup",
      name = "SystemErrorFault"
   )
   public JAXBElement<SystemError> createSystemErrorFault(SystemError var1) {
      return new JAXBElement(_SystemErrorFault_QNAME, SystemError.class, (Class)null, var1);
   }
}
