package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClusterDasFailoverLevelAdvancedRuntimeInfoHostSlots",
   propOrder = {"host", "slots"}
)
public class ClusterDasFailoverLevelAdvancedRuntimeInfoHostSlots extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference host;
   protected int slots;

   public ManagedObjectReference getHost() {
      return this.host;
   }

   public void setHost(ManagedObjectReference var1) {
      this.host = var1;
   }

   public int getSlots() {
      return this.slots;
   }

   public void setSlots(int var1) {
      this.slots = var1;
   }
}
