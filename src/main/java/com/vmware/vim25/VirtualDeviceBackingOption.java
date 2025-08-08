package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualDeviceBackingOption",
   propOrder = {"type"}
)
@XmlSeeAlso({VirtualEthernetCardDVPortBackingOption.class, VirtualSerialPortThinPrintBackingOption.class, VirtualDeviceURIBackingOption.class, VirtualSriovEthernetCardSriovBackingOption.class, VirtualEthernetCardOpaqueNetworkBackingOption.class, VirtualDevicePipeBackingOption.class, VirtualDeviceRemoteDeviceBackingOption.class, VirtualDeviceDeviceBackingOption.class, VirtualDeviceFileBackingOption.class, VirtualPCIPassthroughPluginBackingOption.class})
public class VirtualDeviceBackingOption extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String type;

   public String getType() {
      return this.type;
   }

   public void setType(String var1) {
      this.type = var1;
   }
}
