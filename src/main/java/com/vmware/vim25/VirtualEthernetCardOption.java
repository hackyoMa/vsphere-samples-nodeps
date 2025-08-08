package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualEthernetCardOption",
   propOrder = {"supportedOUI", "macType", "wakeOnLanEnabled", "vmDirectPathGen2Supported", "uptCompatibilityEnabled"}
)
@XmlSeeAlso({VirtualPCNet32Option.class, VirtualE1000EOption.class, VirtualE1000Option.class, VirtualSriovEthernetCardOption.class, VirtualVmxnetOption.class})
public class VirtualEthernetCardOption extends VirtualDeviceOption {
   @XmlElement(
      required = true
   )
   protected ChoiceOption supportedOUI;
   @XmlElement(
      required = true
   )
   protected ChoiceOption macType;
   @XmlElement(
      required = true
   )
   protected BoolOption wakeOnLanEnabled;
   protected Boolean vmDirectPathGen2Supported;
   protected BoolOption uptCompatibilityEnabled;

   public ChoiceOption getSupportedOUI() {
      return this.supportedOUI;
   }

   public void setSupportedOUI(ChoiceOption var1) {
      this.supportedOUI = var1;
   }

   public ChoiceOption getMacType() {
      return this.macType;
   }

   public void setMacType(ChoiceOption var1) {
      this.macType = var1;
   }

   public BoolOption getWakeOnLanEnabled() {
      return this.wakeOnLanEnabled;
   }

   public void setWakeOnLanEnabled(BoolOption var1) {
      this.wakeOnLanEnabled = var1;
   }

   public Boolean isVmDirectPathGen2Supported() {
      return this.vmDirectPathGen2Supported;
   }

   public void setVmDirectPathGen2Supported(Boolean var1) {
      this.vmDirectPathGen2Supported = var1;
   }

   public BoolOption getUptCompatibilityEnabled() {
      return this.uptCompatibilityEnabled;
   }

   public void setUptCompatibilityEnabled(BoolOption var1) {
      this.uptCompatibilityEnabled = var1;
   }
}
