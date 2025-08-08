package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ReplicationVmConfigFault",
   propOrder = {"reason", "vmRef"}
)
public class ReplicationVmConfigFault extends ReplicationConfigFault {
   protected String reason;
   protected ManagedObjectReference vmRef;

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
}
