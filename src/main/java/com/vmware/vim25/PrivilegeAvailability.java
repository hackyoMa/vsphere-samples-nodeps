package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "PrivilegeAvailability",
   propOrder = {"privId", "isGranted"}
)
public class PrivilegeAvailability extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String privId;
   protected boolean isGranted;

   public String getPrivId() {
      return this.privId;
   }

   public void setPrivId(String var1) {
      this.privId = var1;
   }

   public boolean isIsGranted() {
      return this.isGranted;
   }

   public void setIsGranted(boolean var1) {
      this.isGranted = var1;
   }
}
