package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "",
   propOrder = {"returnval"}
)
@XmlRootElement(
   name = "RetrieveHardwareUptimeResponse"
)
public class RetrieveHardwareUptimeResponse {
   protected long returnval;

   public long getReturnval() {
      return this.returnval;
   }

   public void setReturnval(long var1) {
      this.returnval = var1;
   }
}
