package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "InsufficientStorageIops",
   propOrder = {"unreservedIops", "requestedIops", "datastoreName"}
)
public class InsufficientStorageIops extends VimFault {
   protected long unreservedIops;
   protected long requestedIops;
   @XmlElement(
      required = true
   )
   protected String datastoreName;

   public long getUnreservedIops() {
      return this.unreservedIops;
   }

   public void setUnreservedIops(long var1) {
      this.unreservedIops = var1;
   }

   public long getRequestedIops() {
      return this.requestedIops;
   }

   public void setRequestedIops(long var1) {
      this.requestedIops = var1;
   }

   public String getDatastoreName() {
      return this.datastoreName;
   }

   public void setDatastoreName(String var1) {
      this.datastoreName = var1;
   }
}
