package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "PhysicalNic",
   propOrder = {"key", "device", "pci", "driver", "linkSpeed", "validLinkSpecification", "spec", "wakeOnLanSupported", "mac", "fcoeConfiguration", "vmDirectPathGen2Supported", "vmDirectPathGen2SupportedMode", "resourcePoolSchedulerAllowed", "resourcePoolSchedulerDisallowedReason", "autoNegotiateSupported", "enhancedNetworkingStackSupported"}
)
public class PhysicalNic extends DynamicData {
   protected String key;
   @XmlElement(
      required = true
   )
   protected String device;
   @XmlElement(
      required = true
   )
   protected String pci;
   protected String driver;
   protected PhysicalNicLinkInfo linkSpeed;
   protected List<PhysicalNicLinkInfo> validLinkSpecification;
   @XmlElement(
      required = true
   )
   protected PhysicalNicSpec spec;
   protected boolean wakeOnLanSupported;
   @XmlElement(
      required = true
   )
   protected String mac;
   protected FcoeConfig fcoeConfiguration;
   protected Boolean vmDirectPathGen2Supported;
   protected String vmDirectPathGen2SupportedMode;
   protected Boolean resourcePoolSchedulerAllowed;
   protected List<String> resourcePoolSchedulerDisallowedReason;
   protected Boolean autoNegotiateSupported;
   protected Boolean enhancedNetworkingStackSupported;

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public String getDevice() {
      return this.device;
   }

   public void setDevice(String var1) {
      this.device = var1;
   }

   public String getPci() {
      return this.pci;
   }

   public void setPci(String var1) {
      this.pci = var1;
   }

   public String getDriver() {
      return this.driver;
   }

   public void setDriver(String var1) {
      this.driver = var1;
   }

   public PhysicalNicLinkInfo getLinkSpeed() {
      return this.linkSpeed;
   }

   public void setLinkSpeed(PhysicalNicLinkInfo var1) {
      this.linkSpeed = var1;
   }

   public List<PhysicalNicLinkInfo> getValidLinkSpecification() {
      if (this.validLinkSpecification == null) {
         this.validLinkSpecification = new ArrayList();
      }

      return this.validLinkSpecification;
   }

   public PhysicalNicSpec getSpec() {
      return this.spec;
   }

   public void setSpec(PhysicalNicSpec var1) {
      this.spec = var1;
   }

   public boolean isWakeOnLanSupported() {
      return this.wakeOnLanSupported;
   }

   public void setWakeOnLanSupported(boolean var1) {
      this.wakeOnLanSupported = var1;
   }

   public String getMac() {
      return this.mac;
   }

   public void setMac(String var1) {
      this.mac = var1;
   }

   public FcoeConfig getFcoeConfiguration() {
      return this.fcoeConfiguration;
   }

   public void setFcoeConfiguration(FcoeConfig var1) {
      this.fcoeConfiguration = var1;
   }

   public Boolean isVmDirectPathGen2Supported() {
      return this.vmDirectPathGen2Supported;
   }

   public void setVmDirectPathGen2Supported(Boolean var1) {
      this.vmDirectPathGen2Supported = var1;
   }

   public String getVmDirectPathGen2SupportedMode() {
      return this.vmDirectPathGen2SupportedMode;
   }

   public void setVmDirectPathGen2SupportedMode(String var1) {
      this.vmDirectPathGen2SupportedMode = var1;
   }

   public Boolean isResourcePoolSchedulerAllowed() {
      return this.resourcePoolSchedulerAllowed;
   }

   public void setResourcePoolSchedulerAllowed(Boolean var1) {
      this.resourcePoolSchedulerAllowed = var1;
   }

   public List<String> getResourcePoolSchedulerDisallowedReason() {
      if (this.resourcePoolSchedulerDisallowedReason == null) {
         this.resourcePoolSchedulerDisallowedReason = new ArrayList();
      }

      return this.resourcePoolSchedulerDisallowedReason;
   }

   public Boolean isAutoNegotiateSupported() {
      return this.autoNegotiateSupported;
   }

   public void setAutoNegotiateSupported(Boolean var1) {
      this.autoNegotiateSupported = var1;
   }

   public Boolean isEnhancedNetworkingStackSupported() {
      return this.enhancedNetworkingStackSupported;
   }

   public void setEnhancedNetworkingStackSupported(Boolean var1) {
      this.enhancedNetworkingStackSupported = var1;
   }
}
