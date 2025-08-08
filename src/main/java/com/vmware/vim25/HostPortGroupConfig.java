package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostPortGroupConfig",
   propOrder = {"changeOperation", "spec"}
)
public class HostPortGroupConfig extends DynamicData {
   protected String changeOperation;
   protected HostPortGroupSpec spec;

   public String getChangeOperation() {
      return this.changeOperation;
   }

   public void setChangeOperation(String var1) {
      this.changeOperation = var1;
   }

   public HostPortGroupSpec getSpec() {
      return this.spec;
   }

   public void setSpec(HostPortGroupSpec var1) {
      this.spec = var1;
   }
}
