package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostProxySwitchConfig",
   propOrder = {"changeOperation", "uuid", "spec"}
)
public class HostProxySwitchConfig extends DynamicData {
   protected String changeOperation;
   @XmlElement(
      required = true
   )
   protected String uuid;
   protected HostProxySwitchSpec spec;

   public String getChangeOperation() {
      return this.changeOperation;
   }

   public void setChangeOperation(String var1) {
      this.changeOperation = var1;
   }

   public String getUuid() {
      return this.uuid;
   }

   public void setUuid(String var1) {
      this.uuid = var1;
   }

   public HostProxySwitchSpec getSpec() {
      return this.spec;
   }

   public void setSpec(HostProxySwitchSpec var1) {
      this.spec = var1;
   }
}
