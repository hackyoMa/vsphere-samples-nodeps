package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VmInstanceUuidChangedEvent",
   propOrder = {"oldInstanceUuid", "newInstanceUuid"}
)
public class VmInstanceUuidChangedEvent extends VmEvent {
   @XmlElement(
      required = true
   )
   protected String oldInstanceUuid;
   @XmlElement(
      required = true
   )
   protected String newInstanceUuid;

   public String getOldInstanceUuid() {
      return this.oldInstanceUuid;
   }

   public void setOldInstanceUuid(String var1) {
      this.oldInstanceUuid = var1;
   }

   public String getNewInstanceUuid() {
      return this.newInstanceUuid;
   }

   public void setNewInstanceUuid(String var1) {
      this.newInstanceUuid = var1;
   }
}
