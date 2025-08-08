package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualSerialPort",
   propOrder = {"yieldOnPoll"}
)
public class VirtualSerialPort extends VirtualDevice {
   protected boolean yieldOnPoll;

   public boolean isYieldOnPoll() {
      return this.yieldOnPoll;
   }

   public void setYieldOnPoll(boolean var1) {
      this.yieldOnPoll = var1;
   }
}
