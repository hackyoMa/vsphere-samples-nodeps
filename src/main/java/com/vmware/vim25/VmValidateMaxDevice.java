package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VmValidateMaxDevice",
   propOrder = {"device", "max", "count"}
)
public class VmValidateMaxDevice extends VimFault {
   @XmlElement(
      required = true
   )
   protected String device;
   protected int max;
   protected int count;

   public String getDevice() {
      return this.device;
   }

   public void setDevice(String var1) {
      this.device = var1;
   }

   public int getMax() {
      return this.max;
   }

   public void setMax(int var1) {
      this.max = var1;
   }

   public int getCount() {
      return this.count;
   }

   public void setCount(int var1) {
      this.count = var1;
   }
}
