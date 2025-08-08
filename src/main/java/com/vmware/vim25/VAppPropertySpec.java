package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VAppPropertySpec",
   propOrder = {"info"}
)
public class VAppPropertySpec extends ArrayUpdateSpec {
   protected VAppPropertyInfo info;

   public VAppPropertyInfo getInfo() {
      return this.info;
   }

   public void setInfo(VAppPropertyInfo var1) {
      this.info = var1;
   }
}
