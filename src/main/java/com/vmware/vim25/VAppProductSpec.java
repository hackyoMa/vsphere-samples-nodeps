package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VAppProductSpec",
   propOrder = {"info"}
)
public class VAppProductSpec extends ArrayUpdateSpec {
   protected VAppProductInfo info;

   public VAppProductInfo getInfo() {
      return this.info;
   }

   public void setInfo(VAppProductInfo var1) {
      this.info = var1;
   }
}
