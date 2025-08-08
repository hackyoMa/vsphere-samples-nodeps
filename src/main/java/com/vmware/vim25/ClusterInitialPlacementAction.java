package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClusterInitialPlacementAction",
   propOrder = {"targetHost", "pool"}
)
public class ClusterInitialPlacementAction extends ClusterAction {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference targetHost;
   protected ManagedObjectReference pool;

   public ManagedObjectReference getTargetHost() {
      return this.targetHost;
   }

   public void setTargetHost(ManagedObjectReference var1) {
      this.targetHost = var1;
   }

   public ManagedObjectReference getPool() {
      return this.pool;
   }

   public void setPool(ManagedObjectReference var1) {
      this.pool = var1;
   }
}
