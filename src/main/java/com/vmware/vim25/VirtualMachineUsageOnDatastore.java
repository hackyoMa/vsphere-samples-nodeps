package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineUsageOnDatastore",
   propOrder = {"datastore", "committed", "uncommitted", "unshared"}
)
public class VirtualMachineUsageOnDatastore extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference datastore;
   protected long committed;
   protected long uncommitted;
   protected long unshared;

   public ManagedObjectReference getDatastore() {
      return this.datastore;
   }

   public void setDatastore(ManagedObjectReference var1) {
      this.datastore = var1;
   }

   public long getCommitted() {
      return this.committed;
   }

   public void setCommitted(long var1) {
      this.committed = var1;
   }

   public long getUncommitted() {
      return this.uncommitted;
   }

   public void setUncommitted(long var1) {
      this.uncommitted = var1;
   }

   public long getUnshared() {
      return this.unshared;
   }

   public void setUnshared(long var1) {
      this.unshared = var1;
   }
}
