package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualPointingDeviceBackingOption",
   propOrder = {"hostPointingDevice"}
)
public class VirtualPointingDeviceBackingOption extends VirtualDeviceDeviceBackingOption {
   @XmlElement(
      required = true
   )
   protected ChoiceOption hostPointingDevice;

   public ChoiceOption getHostPointingDevice() {
      return this.hostPointingDevice;
   }

   public void setHostPointingDevice(ChoiceOption var1) {
      this.hostPointingDevice = var1;
   }
}
