package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualPS2ControllerOption",
   propOrder = {"numKeyboards", "numPointingDevices"}
)
public class VirtualPS2ControllerOption extends VirtualControllerOption {
   @XmlElement(
      required = true
   )
   protected IntOption numKeyboards;
   @XmlElement(
      required = true
   )
   protected IntOption numPointingDevices;

   public IntOption getNumKeyboards() {
      return this.numKeyboards;
   }

   public void setNumKeyboards(IntOption var1) {
      this.numKeyboards = var1;
   }

   public IntOption getNumPointingDevices() {
      return this.numPointingDevices;
   }

   public void setNumPointingDevices(IntOption var1) {
      this.numPointingDevices = var1;
   }
}
