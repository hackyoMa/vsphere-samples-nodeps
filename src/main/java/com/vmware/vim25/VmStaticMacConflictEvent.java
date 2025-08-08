package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VmStaticMacConflictEvent",
   propOrder = {"conflictedVm", "mac"}
)
public class VmStaticMacConflictEvent extends VmEvent {
   @XmlElement(
      required = true
   )
   protected VmEventArgument conflictedVm;
   @XmlElement(
      required = true
   )
   protected String mac;

   public VmEventArgument getConflictedVm() {
      return this.conflictedVm;
   }

   public void setConflictedVm(VmEventArgument var1) {
      this.conflictedVm = var1;
   }

   public String getMac() {
      return this.mac;
   }

   public void setMac(String var1) {
      this.mac = var1;
   }
}
