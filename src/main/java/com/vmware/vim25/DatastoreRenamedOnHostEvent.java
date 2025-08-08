package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DatastoreRenamedOnHostEvent",
   propOrder = {"oldName", "newName"}
)
public class DatastoreRenamedOnHostEvent extends HostEvent {
   @XmlElement(
      required = true
   )
   protected String oldName;
   @XmlElement(
      required = true
   )
   protected String newName;

   public String getOldName() {
      return this.oldName;
   }

   public void setOldName(String var1) {
      this.oldName = var1;
   }

   public String getNewName() {
      return this.newName;
   }

   public void setNewName(String var1) {
      this.newName = var1;
   }
}
