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
   name = "VirtualControllerOption",
   propOrder = {"devices", "supportedDevice"}
)
@XmlSeeAlso({VirtualNVDIMMControllerOption.class, VirtualUSBControllerOption.class, VirtualSATAControllerOption.class, VirtualPS2ControllerOption.class, VirtualPCIControllerOption.class, VirtualSIOControllerOption.class, VirtualIDEControllerOption.class, VirtualNVMEControllerOption.class, VirtualSCSIControllerOption.class, VirtualUSBXHCIControllerOption.class})
public class VirtualControllerOption extends VirtualDeviceOption {
   @XmlElement(
      required = true
   )
   protected IntOption devices;
   protected List<String> supportedDevice;

   public IntOption getDevices() {
      return this.devices;
   }

   public void setDevices(IntOption var1) {
      this.devices = var1;
   }

   public List<String> getSupportedDevice() {
      if (this.supportedDevice == null) {
         this.supportedDevice = new ArrayList();
      }

      return this.supportedDevice;
   }
}
