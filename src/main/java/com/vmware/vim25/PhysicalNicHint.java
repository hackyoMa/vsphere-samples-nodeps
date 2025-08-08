package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "PhysicalNicHint",
   propOrder = {"vlanId"}
)
@XmlSeeAlso({PhysicalNicIpHint.class, PhysicalNicNameHint.class})
public class PhysicalNicHint extends DynamicData {
   protected Integer vlanId;

   public Integer getVlanId() {
      return this.vlanId;
   }

   public void setVlanId(Integer var1) {
      this.vlanId = var1;
   }
}
