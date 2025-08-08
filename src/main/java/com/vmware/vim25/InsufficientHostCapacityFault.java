package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "InsufficientHostCapacityFault",
   propOrder = {"host"}
)
@XmlSeeAlso({InsufficientPerCpuCapacity.class, InsufficientHostCpuCapacityFault.class, InsufficientHostMemoryCapacityFault.class})
public class InsufficientHostCapacityFault extends InsufficientResourcesFault {
   protected ManagedObjectReference host;

   public ManagedObjectReference getHost() {
      return this.host;
   }

   public void setHost(ManagedObjectReference var1) {
      this.host = var1;
   }
}
