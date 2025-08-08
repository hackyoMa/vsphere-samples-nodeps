package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VMwareDVSFeatureCapability",
   propOrder = {"vspanSupported", "lldpSupported", "ipfixSupported", "ipfixCapability", "multicastSnoopingSupported", "vspanCapability", "lacpCapability"}
)
public class VMwareDVSFeatureCapability extends DVSFeatureCapability {
   protected Boolean vspanSupported;
   protected Boolean lldpSupported;
   protected Boolean ipfixSupported;
   protected VMwareDvsIpfixCapability ipfixCapability;
   protected Boolean multicastSnoopingSupported;
   protected VMwareDVSVspanCapability vspanCapability;
   protected VMwareDvsLacpCapability lacpCapability;

   public Boolean isVspanSupported() {
      return this.vspanSupported;
   }

   public void setVspanSupported(Boolean var1) {
      this.vspanSupported = var1;
   }

   public Boolean isLldpSupported() {
      return this.lldpSupported;
   }

   public void setLldpSupported(Boolean var1) {
      this.lldpSupported = var1;
   }

   public Boolean isIpfixSupported() {
      return this.ipfixSupported;
   }

   public void setIpfixSupported(Boolean var1) {
      this.ipfixSupported = var1;
   }

   public VMwareDvsIpfixCapability getIpfixCapability() {
      return this.ipfixCapability;
   }

   public void setIpfixCapability(VMwareDvsIpfixCapability var1) {
      this.ipfixCapability = var1;
   }

   public Boolean isMulticastSnoopingSupported() {
      return this.multicastSnoopingSupported;
   }

   public void setMulticastSnoopingSupported(Boolean var1) {
      this.multicastSnoopingSupported = var1;
   }

   public VMwareDVSVspanCapability getVspanCapability() {
      return this.vspanCapability;
   }

   public void setVspanCapability(VMwareDVSVspanCapability var1) {
      this.vspanCapability = var1;
   }

   public VMwareDvsLacpCapability getLacpCapability() {
      return this.lacpCapability;
   }

   public void setLacpCapability(VMwareDvsLacpCapability var1) {
      this.lacpCapability = var1;
   }
}
