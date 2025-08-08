package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "InsufficientStandbyMemoryResource",
   propOrder = {"available", "requested"}
)
public class InsufficientStandbyMemoryResource extends InsufficientStandbyResource {
   protected long available;
   protected long requested;

   public long getAvailable() {
      return this.available;
   }

   public void setAvailable(long var1) {
      this.available = var1;
   }

   public long getRequested() {
      return this.requested;
   }

   public void setRequested(long var1) {
      this.requested = var1;
   }
}
