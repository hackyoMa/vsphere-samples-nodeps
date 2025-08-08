package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VmBeingDeployedEvent",
   propOrder = {"srcTemplate"}
)
public class VmBeingDeployedEvent extends VmEvent {
   @XmlElement(
      required = true
   )
   protected VmEventArgument srcTemplate;

   public VmEventArgument getSrcTemplate() {
      return this.srcTemplate;
   }

   public void setSrcTemplate(VmEventArgument var1) {
      this.srcTemplate = var1;
   }
}
