package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VsanHostDecommissionMode",
   propOrder = {"objectAction"}
)
public class VsanHostDecommissionMode extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String objectAction;

   public String getObjectAction() {
      return this.objectAction;
   }

   public void setObjectAction(String var1) {
      this.objectAction = var1;
   }
}
