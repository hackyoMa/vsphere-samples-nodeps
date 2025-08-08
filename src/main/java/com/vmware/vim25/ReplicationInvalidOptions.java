package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ReplicationInvalidOptions",
   propOrder = {"options", "entity"}
)
public class ReplicationInvalidOptions extends ReplicationFault {
   @XmlElement(
      required = true
   )
   protected String options;
   protected ManagedObjectReference entity;

   public String getOptions() {
      return this.options;
   }

   public void setOptions(String var1) {
      this.options = var1;
   }

   public ManagedObjectReference getEntity() {
      return this.entity;
   }

   public void setEntity(ManagedObjectReference var1) {
      this.entity = var1;
   }
}
