package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "MissingObject",
   propOrder = {"obj", "fault"}
)
public class MissingObject extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference obj;
   @XmlElement(
      required = true
   )
   protected LocalizedMethodFault fault;

   public ManagedObjectReference getObj() {
      return this.obj;
   }

   public void setObj(ManagedObjectReference var1) {
      this.obj = var1;
   }

   public LocalizedMethodFault getFault() {
      return this.fault;
   }

   public void setFault(LocalizedMethodFault var1) {
      this.fault = var1;
   }
}
