package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VmLimitLicense",
   propOrder = {"limit"}
)
public class VmLimitLicense extends NotEnoughLicenses {
   protected int limit;

   public int getLimit() {
      return this.limit;
   }

   public void setLimit(int var1) {
      this.limit = var1;
   }
}
