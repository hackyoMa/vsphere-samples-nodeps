package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ReplicationDiskConfigFault",
   propOrder = {"reason", "vmRef", "key"}
)
public class ReplicationDiskConfigFault extends ReplicationConfigFault {
   protected String reason;
   protected ManagedObjectReference vmRef;
   protected Integer key;

   public String getReason() {
      return this.reason;
   }

   public void setReason(String var1) {
      this.reason = var1;
   }

   public ManagedObjectReference getVmRef() {
      return this.vmRef;
   }

   public void setVmRef(ManagedObjectReference var1) {
      this.vmRef = var1;
   }

   public Integer getKey() {
      return this.key;
   }

   public void setKey(Integer var1) {
      this.key = var1;
   }
}
