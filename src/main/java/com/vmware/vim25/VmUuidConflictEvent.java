package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VmUuidConflictEvent",
   propOrder = {"conflictedVm", "uuid"}
)
public class VmUuidConflictEvent extends VmEvent {
   @XmlElement(
      required = true
   )
   protected VmEventArgument conflictedVm;
   @XmlElement(
      required = true
   )
   protected String uuid;

   public VmEventArgument getConflictedVm() {
      return this.conflictedVm;
   }

   public void setConflictedVm(VmEventArgument var1) {
      this.conflictedVm = var1;
   }

   public String getUuid() {
      return this.uuid;
   }

   public void setUuid(String var1) {
      this.uuid = var1;
   }
}
