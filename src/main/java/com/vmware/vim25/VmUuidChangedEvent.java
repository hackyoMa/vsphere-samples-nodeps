package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VmUuidChangedEvent",
   propOrder = {"oldUuid", "newUuid"}
)
public class VmUuidChangedEvent extends VmEvent {
   @XmlElement(
      required = true
   )
   protected String oldUuid;
   @XmlElement(
      required = true
   )
   protected String newUuid;

   public String getOldUuid() {
      return this.oldUuid;
   }

   public void setOldUuid(String var1) {
      this.oldUuid = var1;
   }

   public String getNewUuid() {
      return this.newUuid;
   }

   public void setNewUuid(String var1) {
      this.newUuid = var1;
   }
}
