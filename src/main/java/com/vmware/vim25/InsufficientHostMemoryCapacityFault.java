package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "InsufficientHostMemoryCapacityFault",
   propOrder = {"unreserved", "requested"}
)
public class InsufficientHostMemoryCapacityFault extends InsufficientHostCapacityFault {
   protected long unreserved;
   protected long requested;

   public long getUnreserved() {
      return this.unreserved;
   }

   public void setUnreserved(long var1) {
      this.unreserved = var1;
   }

   public long getRequested() {
      return this.requested;
   }

   public void setRequested(long var1) {
      this.requested = var1;
   }
}
