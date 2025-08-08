package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualNVDIMMBackingInfo",
   propOrder = {"parent", "changeId"}
)
public class VirtualNVDIMMBackingInfo extends VirtualDeviceFileBackingInfo {
   protected VirtualNVDIMMBackingInfo parent;
   protected String changeId;

   public VirtualNVDIMMBackingInfo getParent() {
      return this.parent;
   }

   public void setParent(VirtualNVDIMMBackingInfo var1) {
      this.parent = var1;
   }

   public String getChangeId() {
      return this.changeId;
   }

   public void setChangeId(String var1) {
      this.changeId = var1;
   }
}
