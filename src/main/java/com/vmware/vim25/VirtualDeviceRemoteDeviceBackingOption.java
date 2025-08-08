package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualDeviceRemoteDeviceBackingOption",
   propOrder = {"autoDetectAvailable"}
)
@XmlSeeAlso({VirtualCdromRemotePassthroughBackingOption.class, VirtualFloppyRemoteDeviceBackingOption.class, VirtualUSBRemoteClientBackingOption.class})
public class VirtualDeviceRemoteDeviceBackingOption extends VirtualDeviceBackingOption {
   @XmlElement(
      required = true
   )
   protected BoolOption autoDetectAvailable;

   public BoolOption getAutoDetectAvailable() {
      return this.autoDetectAvailable;
   }

   public void setAutoDetectAvailable(BoolOption var1) {
      this.autoDetectAvailable = var1;
   }
}
