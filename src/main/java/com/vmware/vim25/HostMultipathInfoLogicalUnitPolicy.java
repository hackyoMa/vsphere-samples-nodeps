package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostMultipathInfoLogicalUnitPolicy",
   propOrder = {"policy"}
)
@XmlSeeAlso({HostMultipathInfoFixedLogicalUnitPolicy.class})
public class HostMultipathInfoLogicalUnitPolicy extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String policy;

   public String getPolicy() {
      return this.policy;
   }

   public void setPolicy(String var1) {
      this.policy = var1;
   }
}
