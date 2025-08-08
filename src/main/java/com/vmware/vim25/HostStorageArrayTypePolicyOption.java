package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostStorageArrayTypePolicyOption",
   propOrder = {"policy"}
)
public class HostStorageArrayTypePolicyOption extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ElementDescription policy;

   public ElementDescription getPolicy() {
      return this.policy;
   }

   public void setPolicy(ElementDescription var1) {
      this.policy = var1;
   }
}
