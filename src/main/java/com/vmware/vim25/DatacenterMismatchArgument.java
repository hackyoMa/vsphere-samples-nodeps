package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DatacenterMismatchArgument",
   propOrder = {"entity", "inputDatacenter"}
)
public class DatacenterMismatchArgument extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference entity;
   protected ManagedObjectReference inputDatacenter;

   public ManagedObjectReference getEntity() {
      return this.entity;
   }

   public void setEntity(ManagedObjectReference var1) {
      this.entity = var1;
   }

   public ManagedObjectReference getInputDatacenter() {
      return this.inputDatacenter;
   }

   public void setInputDatacenter(ManagedObjectReference var1) {
      this.inputDatacenter = var1;
   }
}
