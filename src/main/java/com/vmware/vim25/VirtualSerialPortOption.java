package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualSerialPortOption",
   propOrder = {"yieldOnPoll"}
)
public class VirtualSerialPortOption extends VirtualDeviceOption {
   @XmlElement(
      required = true
   )
   protected BoolOption yieldOnPoll;

   public BoolOption getYieldOnPoll() {
      return this.yieldOnPoll;
   }

   public void setYieldOnPoll(BoolOption var1) {
      this.yieldOnPoll = var1;
   }
}
