package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostVirtualSwitchConfig",
   propOrder = {"changeOperation", "name", "spec"}
)
public class HostVirtualSwitchConfig extends DynamicData {
   protected String changeOperation;
   @XmlElement(
      required = true
   )
   protected String name;
   protected HostVirtualSwitchSpec spec;

   public String getChangeOperation() {
      return this.changeOperation;
   }

   public void setChangeOperation(String var1) {
      this.changeOperation = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public HostVirtualSwitchSpec getSpec() {
      return this.spec;
   }

   public void setSpec(HostVirtualSwitchSpec var1) {
      this.spec = var1;
   }
}
