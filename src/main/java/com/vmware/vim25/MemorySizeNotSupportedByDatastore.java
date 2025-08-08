package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "MemorySizeNotSupportedByDatastore",
   propOrder = {"datastore", "memorySizeMB", "maxMemorySizeMB"}
)
public class MemorySizeNotSupportedByDatastore extends VirtualHardwareCompatibilityIssue {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference datastore;
   protected int memorySizeMB;
   protected int maxMemorySizeMB;

   public ManagedObjectReference getDatastore() {
      return this.datastore;
   }

   public void setDatastore(ManagedObjectReference var1) {
      this.datastore = var1;
   }

   public int getMemorySizeMB() {
      return this.memorySizeMB;
   }

   public void setMemorySizeMB(int var1) {
      this.memorySizeMB = var1;
   }

   public int getMaxMemorySizeMB() {
      return this.maxMemorySizeMB;
   }

   public void setMaxMemorySizeMB(int var1) {
      this.maxMemorySizeMB = var1;
   }
}
