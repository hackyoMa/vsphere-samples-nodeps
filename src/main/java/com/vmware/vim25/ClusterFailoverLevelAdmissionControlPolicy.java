package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClusterFailoverLevelAdmissionControlPolicy",
   propOrder = {"failoverLevel", "slotPolicy"}
)
public class ClusterFailoverLevelAdmissionControlPolicy extends ClusterDasAdmissionControlPolicy {
   protected int failoverLevel;
   protected ClusterSlotPolicy slotPolicy;

   public int getFailoverLevel() {
      return this.failoverLevel;
   }

   public void setFailoverLevel(int var1) {
      this.failoverLevel = var1;
   }

   public ClusterSlotPolicy getSlotPolicy() {
      return this.slotPolicy;
   }

   public void setSlotPolicy(ClusterSlotPolicy var1) {
      this.slotPolicy = var1;
   }
}
