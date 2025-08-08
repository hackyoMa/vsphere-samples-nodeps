package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostNatServiceConfig",
   propOrder = {"changeOperation", "key", "spec"}
)
public class HostNatServiceConfig extends DynamicData {
   protected String changeOperation;
   @XmlElement(
      required = true
   )
   protected String key;
   @XmlElement(
      required = true
   )
   protected HostNatServiceSpec spec;

   public String getChangeOperation() {
      return this.changeOperation;
   }

   public void setChangeOperation(String var1) {
      this.changeOperation = var1;
   }

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public HostNatServiceSpec getSpec() {
      return this.spec;
   }

   public void setSpec(HostNatServiceSpec var1) {
      this.spec = var1;
   }
}
