package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineForkConfigInfo",
   propOrder = {"parentEnabled", "childForkGroupId", "parentForkGroupId", "childType"}
)
public class VirtualMachineForkConfigInfo extends DynamicData {
   protected Boolean parentEnabled;
   protected String childForkGroupId;
   protected String parentForkGroupId;
   protected String childType;

   public Boolean isParentEnabled() {
      return this.parentEnabled;
   }

   public void setParentEnabled(Boolean var1) {
      this.parentEnabled = var1;
   }

   public String getChildForkGroupId() {
      return this.childForkGroupId;
   }

   public void setChildForkGroupId(String var1) {
      this.childForkGroupId = var1;
   }

   public String getParentForkGroupId() {
      return this.parentForkGroupId;
   }

   public void setParentForkGroupId(String var1) {
      this.parentForkGroupId = var1;
   }

   public String getChildType() {
      return this.childType;
   }

   public void setChildType(String var1) {
      this.childType = var1;
   }
}
