package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ScsiLun",
   propOrder = {"key", "uuid", "descriptor", "canonicalName", "displayName", "lunType", "vendor", "model", "revision", "scsiLevel", "serialNumber", "durableName", "alternateName", "standardInquiry", "queueDepth", "operationalState", "capabilities", "vStorageSupport", "protocolEndpoint"}
)
@XmlSeeAlso({HostScsiDisk.class})
public class ScsiLun extends HostDevice {
   protected String key;
   @XmlElement(
      required = true
   )
   protected String uuid;
   protected List<ScsiLunDescriptor> descriptor;
   protected String canonicalName;
   protected String displayName;
   @XmlElement(
      required = true
   )
   protected String lunType;
   protected String vendor;
   protected String model;
   protected String revision;
   protected Integer scsiLevel;
   protected String serialNumber;
   protected ScsiLunDurableName durableName;
   protected List<ScsiLunDurableName> alternateName;
   @XmlElement(
      type = Byte.class
   )
   protected List<Byte> standardInquiry;
   protected Integer queueDepth;
   @XmlElement(
      required = true
   )
   protected List<String> operationalState;
   protected ScsiLunCapabilities capabilities;
   protected String vStorageSupport;
   protected Boolean protocolEndpoint;

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public String getUuid() {
      return this.uuid;
   }

   public void setUuid(String var1) {
      this.uuid = var1;
   }

   public List<ScsiLunDescriptor> getDescriptor() {
      if (this.descriptor == null) {
         this.descriptor = new ArrayList();
      }

      return this.descriptor;
   }

   public String getCanonicalName() {
      return this.canonicalName;
   }

   public void setCanonicalName(String var1) {
      this.canonicalName = var1;
   }

   public String getDisplayName() {
      return this.displayName;
   }

   public void setDisplayName(String var1) {
      this.displayName = var1;
   }

   public String getLunType() {
      return this.lunType;
   }

   public void setLunType(String var1) {
      this.lunType = var1;
   }

   public String getVendor() {
      return this.vendor;
   }

   public void setVendor(String var1) {
      this.vendor = var1;
   }

   public String getModel() {
      return this.model;
   }

   public void setModel(String var1) {
      this.model = var1;
   }

   public String getRevision() {
      return this.revision;
   }

   public void setRevision(String var1) {
      this.revision = var1;
   }

   public Integer getScsiLevel() {
      return this.scsiLevel;
   }

   public void setScsiLevel(Integer var1) {
      this.scsiLevel = var1;
   }

   public String getSerialNumber() {
      return this.serialNumber;
   }

   public void setSerialNumber(String var1) {
      this.serialNumber = var1;
   }

   public ScsiLunDurableName getDurableName() {
      return this.durableName;
   }

   public void setDurableName(ScsiLunDurableName var1) {
      this.durableName = var1;
   }

   public List<ScsiLunDurableName> getAlternateName() {
      if (this.alternateName == null) {
         this.alternateName = new ArrayList();
      }

      return this.alternateName;
   }

   public List<Byte> getStandardInquiry() {
      if (this.standardInquiry == null) {
         this.standardInquiry = new ArrayList();
      }

      return this.standardInquiry;
   }

   public Integer getQueueDepth() {
      return this.queueDepth;
   }

   public void setQueueDepth(Integer var1) {
      this.queueDepth = var1;
   }

   public List<String> getOperationalState() {
      if (this.operationalState == null) {
         this.operationalState = new ArrayList();
      }

      return this.operationalState;
   }

   public ScsiLunCapabilities getCapabilities() {
      return this.capabilities;
   }

   public void setCapabilities(ScsiLunCapabilities var1) {
      this.capabilities = var1;
   }

   public String getVStorageSupport() {
      return this.vStorageSupport;
   }

   public void setVStorageSupport(String var1) {
      this.vStorageSupport = var1;
   }

   public Boolean isProtocolEndpoint() {
      return this.protocolEndpoint;
   }

   public void setProtocolEndpoint(Boolean var1) {
      this.protocolEndpoint = var1;
   }
}
