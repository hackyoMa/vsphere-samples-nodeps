package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VMwareVspanSession",
   propOrder = {"key", "name", "description", "enabled", "sourcePortTransmitted", "sourcePortReceived", "destinationPort", "encapsulationVlanId", "stripOriginalVlan", "mirroredPacketLength", "normalTrafficAllowed", "sessionType", "samplingRate", "encapType", "erspanId", "erspanCOS", "erspanGraNanosec", "netstack"}
)
public class VMwareVspanSession extends DynamicData {
   protected String key;
   protected String name;
   protected String description;
   protected boolean enabled;
   protected VMwareVspanPort sourcePortTransmitted;
   protected VMwareVspanPort sourcePortReceived;
   protected VMwareVspanPort destinationPort;
   protected Integer encapsulationVlanId;
   protected boolean stripOriginalVlan;
   protected Integer mirroredPacketLength;
   protected boolean normalTrafficAllowed;
   protected String sessionType;
   protected Integer samplingRate;
   protected String encapType;
   protected Integer erspanId;
   protected Integer erspanCOS;
   protected Boolean erspanGraNanosec;
   protected String netstack;

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public String getDescription() {
      return this.description;
   }

   public void setDescription(String var1) {
      this.description = var1;
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public void setEnabled(boolean var1) {
      this.enabled = var1;
   }

   public VMwareVspanPort getSourcePortTransmitted() {
      return this.sourcePortTransmitted;
   }

   public void setSourcePortTransmitted(VMwareVspanPort var1) {
      this.sourcePortTransmitted = var1;
   }

   public VMwareVspanPort getSourcePortReceived() {
      return this.sourcePortReceived;
   }

   public void setSourcePortReceived(VMwareVspanPort var1) {
      this.sourcePortReceived = var1;
   }

   public VMwareVspanPort getDestinationPort() {
      return this.destinationPort;
   }

   public void setDestinationPort(VMwareVspanPort var1) {
      this.destinationPort = var1;
   }

   public Integer getEncapsulationVlanId() {
      return this.encapsulationVlanId;
   }

   public void setEncapsulationVlanId(Integer var1) {
      this.encapsulationVlanId = var1;
   }

   public boolean isStripOriginalVlan() {
      return this.stripOriginalVlan;
   }

   public void setStripOriginalVlan(boolean var1) {
      this.stripOriginalVlan = var1;
   }

   public Integer getMirroredPacketLength() {
      return this.mirroredPacketLength;
   }

   public void setMirroredPacketLength(Integer var1) {
      this.mirroredPacketLength = var1;
   }

   public boolean isNormalTrafficAllowed() {
      return this.normalTrafficAllowed;
   }

   public void setNormalTrafficAllowed(boolean var1) {
      this.normalTrafficAllowed = var1;
   }

   public String getSessionType() {
      return this.sessionType;
   }

   public void setSessionType(String var1) {
      this.sessionType = var1;
   }

   public Integer getSamplingRate() {
      return this.samplingRate;
   }

   public void setSamplingRate(Integer var1) {
      this.samplingRate = var1;
   }

   public String getEncapType() {
      return this.encapType;
   }

   public void setEncapType(String var1) {
      this.encapType = var1;
   }

   public Integer getErspanId() {
      return this.erspanId;
   }

   public void setErspanId(Integer var1) {
      this.erspanId = var1;
   }

   public Integer getErspanCOS() {
      return this.erspanCOS;
   }

   public void setErspanCOS(Integer var1) {
      this.erspanCOS = var1;
   }

   public Boolean isErspanGraNanosec() {
      return this.erspanGraNanosec;
   }

   public void setErspanGraNanosec(Boolean var1) {
      this.erspanGraNanosec = var1;
   }

   public String getNetstack() {
      return this.netstack;
   }

   public void setNetstack(String var1) {
      this.netstack = var1;
   }
}
