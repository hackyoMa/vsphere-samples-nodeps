package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VmInstanceUuidConflictEvent",
   propOrder = {"conflictedVm", "instanceUuid"}
)
public class VmInstanceUuidConflictEvent extends VmEvent {
   @XmlElement(
      required = true
   )
   protected VmEventArgument conflictedVm;
   @XmlElement(
      required = true
   )
   protected String instanceUuid;

   public VmEventArgument getConflictedVm() {
      return this.conflictedVm;
   }

   public void setConflictedVm(VmEventArgument var1) {
      this.conflictedVm = var1;
   }

   public String getInstanceUuid() {
      return this.instanceUuid;
   }

   public void setInstanceUuid(String var1) {
      this.instanceUuid = var1;
   }
}
