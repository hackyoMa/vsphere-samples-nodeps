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
   name = "VirtualController",
   propOrder = {"busNumber", "device"}
)
@XmlSeeAlso({VirtualPS2Controller.class, VirtualNVDIMMController.class, VirtualPCIController.class, VirtualUSBXHCIController.class, VirtualUSBController.class, VirtualIDEController.class, VirtualSCSIController.class, VirtualSIOController.class, VirtualSATAController.class, VirtualNVMEController.class})
public class VirtualController extends VirtualDevice {
   protected int busNumber;
   @XmlElement(
      type = Integer.class
   )
   protected List<Integer> device;

   public int getBusNumber() {
      return this.busNumber;
   }

   public void setBusNumber(int var1) {
      this.busNumber = var1;
   }

   public List<Integer> getDevice() {
      if (this.device == null) {
         this.device = new ArrayList();
      }

      return this.device;
   }
}
