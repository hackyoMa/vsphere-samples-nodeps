package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualNVDIMMControllerOption",
   propOrder = {"numNVDIMMControllers"}
)
public class VirtualNVDIMMControllerOption extends VirtualControllerOption {
   @XmlElement(
      required = true
   )
   protected IntOption numNVDIMMControllers;

   public IntOption getNumNVDIMMControllers() {
      return this.numNVDIMMControllers;
   }

   public void setNumNVDIMMControllers(IntOption var1) {
      this.numNVDIMMControllers = var1;
   }
}
