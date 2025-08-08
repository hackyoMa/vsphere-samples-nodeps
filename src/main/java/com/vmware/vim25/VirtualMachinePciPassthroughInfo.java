package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachinePciPassthroughInfo",
   propOrder = {"pciDevice", "systemId"}
)
@XmlSeeAlso({VirtualMachineSriovInfo.class})
public class VirtualMachinePciPassthroughInfo extends VirtualMachineTargetInfo {
   @XmlElement(
      required = true
   )
   protected HostPciDevice pciDevice;
   @XmlElement(
      required = true
   )
   protected String systemId;

   public HostPciDevice getPciDevice() {
      return this.pciDevice;
   }

   public void setPciDevice(HostPciDevice var1) {
      this.pciDevice = var1;
   }

   public String getSystemId() {
      return this.systemId;
   }

   public void setSystemId(String var1) {
      this.systemId = var1;
   }
}
