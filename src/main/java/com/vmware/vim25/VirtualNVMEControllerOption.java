package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualNVMEControllerOption",
   propOrder = {"numNVMEDisks"}
)
public class VirtualNVMEControllerOption extends VirtualControllerOption {
   @XmlElement(
      required = true
   )
   protected IntOption numNVMEDisks;

   public IntOption getNumNVMEDisks() {
      return this.numNVMEDisks;
   }

   public void setNumNVMEDisks(IntOption var1) {
      this.numNVMEDisks = var1;
   }
}
