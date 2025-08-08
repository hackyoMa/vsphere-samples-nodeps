package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostDatastoreSystemDatastoreResult",
   propOrder = {"key", "fault"}
)
public class HostDatastoreSystemDatastoreResult extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference key;
   protected LocalizedMethodFault fault;

   public ManagedObjectReference getKey() {
      return this.key;
   }

   public void setKey(ManagedObjectReference var1) {
      this.key = var1;
   }

   public LocalizedMethodFault getFault() {
      return this.fault;
   }

   public void setFault(LocalizedMethodFault var1) {
      this.fault = var1;
   }
}
