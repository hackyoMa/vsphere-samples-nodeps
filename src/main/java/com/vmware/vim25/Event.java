package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "Event",
   propOrder = {"key", "chainId", "createdTime", "userName", "datacenter", "computeResource", "host", "vm", "ds", "net", "dvs", "fullFormattedMessage", "changeTag"}
)
@XmlSeeAlso({EventEx.class, LockerMisconfiguredEvent.class, HostInventoryUnreadableEvent.class, TaskEvent.class, NetworkRollbackEvent.class, LockerReconfiguredEvent.class, DatacenterEvent.class, LicenseExpiredEvent.class, SessionEvent.class, DatastoreEvent.class, CustomFieldEvent.class, GeneralEvent.class, AuthorizationEvent.class, UpgradeEvent.class, TemplateUpgradeEvent.class, ClusterEvent.class, ScheduledTaskEvent.class, ProfileEvent.class, LicenseEvent.class, DVPortgroupEvent.class, HealthStatusChangedEvent.class, AlarmEvent.class, VmEvent.class, ResourcePoolEvent.class, DvsEvent.class, HostEvent.class})
public class Event extends DynamicData {
   protected int key;
   protected int chainId;
   @XmlElement(
      required = true
   )
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar createdTime;
   @XmlElement(
      required = true
   )
   protected String userName;
   protected DatacenterEventArgument datacenter;
   protected ComputeResourceEventArgument computeResource;
   protected HostEventArgument host;
   protected VmEventArgument vm;
   protected DatastoreEventArgument ds;
   protected NetworkEventArgument net;
   protected DvsEventArgument dvs;
   protected String fullFormattedMessage;
   protected String changeTag;

   public int getKey() {
      return this.key;
   }

   public void setKey(int var1) {
      this.key = var1;
   }

   public int getChainId() {
      return this.chainId;
   }

   public void setChainId(int var1) {
      this.chainId = var1;
   }

   public XMLGregorianCalendar getCreatedTime() {
      return this.createdTime;
   }

   public void setCreatedTime(XMLGregorianCalendar var1) {
      this.createdTime = var1;
   }

   public String getUserName() {
      return this.userName;
   }

   public void setUserName(String var1) {
      this.userName = var1;
   }

   public DatacenterEventArgument getDatacenter() {
      return this.datacenter;
   }

   public void setDatacenter(DatacenterEventArgument var1) {
      this.datacenter = var1;
   }

   public ComputeResourceEventArgument getComputeResource() {
      return this.computeResource;
   }

   public void setComputeResource(ComputeResourceEventArgument var1) {
      this.computeResource = var1;
   }

   public HostEventArgument getHost() {
      return this.host;
   }

   public void setHost(HostEventArgument var1) {
      this.host = var1;
   }

   public VmEventArgument getVm() {
      return this.vm;
   }

   public void setVm(VmEventArgument var1) {
      this.vm = var1;
   }

   public DatastoreEventArgument getDs() {
      return this.ds;
   }

   public void setDs(DatastoreEventArgument var1) {
      this.ds = var1;
   }

   public NetworkEventArgument getNet() {
      return this.net;
   }

   public void setNet(NetworkEventArgument var1) {
      this.net = var1;
   }

   public DvsEventArgument getDvs() {
      return this.dvs;
   }

   public void setDvs(DvsEventArgument var1) {
      this.dvs = var1;
   }

   public String getFullFormattedMessage() {
      return this.fullFormattedMessage;
   }

   public void setFullFormattedMessage(String var1) {
      this.fullFormattedMessage = var1;
   }

   public String getChangeTag() {
      return this.changeTag;
   }

   public void setChangeTag(String var1) {
      this.changeTag = var1;
   }
}
