package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "FcoeConfigFcoeCapabilities",
   propOrder = {"priorityClass", "sourceMacAddress", "vlanRange"}
)
public class FcoeConfigFcoeCapabilities extends DynamicData {
   protected boolean priorityClass;
   protected boolean sourceMacAddress;
   protected boolean vlanRange;

   public boolean isPriorityClass() {
      return this.priorityClass;
   }

   public void setPriorityClass(boolean var1) {
      this.priorityClass = var1;
   }

   public boolean isSourceMacAddress() {
      return this.sourceMacAddress;
   }

   public void setSourceMacAddress(boolean var1) {
      this.sourceMacAddress = var1;
   }

   public boolean isVlanRange() {
      return this.vlanRange;
   }

   public void setVlanRange(boolean var1) {
      this.vlanRange = var1;
   }
}
