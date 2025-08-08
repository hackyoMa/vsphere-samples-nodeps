package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineConfigSummary",
   propOrder = {"name", "template", "vmPathName", "memorySizeMB", "cpuReservation", "memoryReservation", "numCpu", "numEthernetCards", "numVirtualDisks", "uuid", "instanceUuid", "guestId", "guestFullName", "annotation", "product", "installBootRequired", "ftInfo", "managedBy", "tpmPresent", "numVmiopBackings"}
)
public class VirtualMachineConfigSummary extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String name;
   protected boolean template;
   @XmlElement(
      required = true
   )
   protected String vmPathName;
   protected Integer memorySizeMB;
   protected Integer cpuReservation;
   protected Integer memoryReservation;
   protected Integer numCpu;
   protected Integer numEthernetCards;
   protected Integer numVirtualDisks;
   protected String uuid;
   protected String instanceUuid;
   protected String guestId;
   protected String guestFullName;
   protected String annotation;
   protected VAppProductInfo product;
   protected Boolean installBootRequired;
   protected FaultToleranceConfigInfo ftInfo;
   protected ManagedByInfo managedBy;
   protected Boolean tpmPresent;
   protected Integer numVmiopBackings;

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public boolean isTemplate() {
      return this.template;
   }

   public void setTemplate(boolean var1) {
      this.template = var1;
   }

   public String getVmPathName() {
      return this.vmPathName;
   }

   public void setVmPathName(String var1) {
      this.vmPathName = var1;
   }

   public Integer getMemorySizeMB() {
      return this.memorySizeMB;
   }

   public void setMemorySizeMB(Integer var1) {
      this.memorySizeMB = var1;
   }

   public Integer getCpuReservation() {
      return this.cpuReservation;
   }

   public void setCpuReservation(Integer var1) {
      this.cpuReservation = var1;
   }

   public Integer getMemoryReservation() {
      return this.memoryReservation;
   }

   public void setMemoryReservation(Integer var1) {
      this.memoryReservation = var1;
   }

   public Integer getNumCpu() {
      return this.numCpu;
   }

   public void setNumCpu(Integer var1) {
      this.numCpu = var1;
   }

   public Integer getNumEthernetCards() {
      return this.numEthernetCards;
   }

   public void setNumEthernetCards(Integer var1) {
      this.numEthernetCards = var1;
   }

   public Integer getNumVirtualDisks() {
      return this.numVirtualDisks;
   }

   public void setNumVirtualDisks(Integer var1) {
      this.numVirtualDisks = var1;
   }

   public String getUuid() {
      return this.uuid;
   }

   public void setUuid(String var1) {
      this.uuid = var1;
   }

   public String getInstanceUuid() {
      return this.instanceUuid;
   }

   public void setInstanceUuid(String var1) {
      this.instanceUuid = var1;
   }

   public String getGuestId() {
      return this.guestId;
   }

   public void setGuestId(String var1) {
      this.guestId = var1;
   }

   public String getGuestFullName() {
      return this.guestFullName;
   }

   public void setGuestFullName(String var1) {
      this.guestFullName = var1;
   }

   public String getAnnotation() {
      return this.annotation;
   }

   public void setAnnotation(String var1) {
      this.annotation = var1;
   }

   public VAppProductInfo getProduct() {
      return this.product;
   }

   public void setProduct(VAppProductInfo var1) {
      this.product = var1;
   }

   public Boolean isInstallBootRequired() {
      return this.installBootRequired;
   }

   public void setInstallBootRequired(Boolean var1) {
      this.installBootRequired = var1;
   }

   public FaultToleranceConfigInfo getFtInfo() {
      return this.ftInfo;
   }

   public void setFtInfo(FaultToleranceConfigInfo var1) {
      this.ftInfo = var1;
   }

   public ManagedByInfo getManagedBy() {
      return this.managedBy;
   }

   public void setManagedBy(ManagedByInfo var1) {
      this.managedBy = var1;
   }

   public Boolean isTpmPresent() {
      return this.tpmPresent;
   }

   public void setTpmPresent(Boolean var1) {
      this.tpmPresent = var1;
   }

   public Integer getNumVmiopBackings() {
      return this.numVmiopBackings;
   }

   public void setNumVmiopBackings(Integer var1) {
      this.numVmiopBackings = var1;
   }
}
