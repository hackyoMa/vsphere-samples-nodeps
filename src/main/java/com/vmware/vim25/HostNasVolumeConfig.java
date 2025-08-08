package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostNasVolumeConfig",
   propOrder = {"changeOperation", "spec"}
)
public class HostNasVolumeConfig extends DynamicData {
   protected String changeOperation;
   protected HostNasVolumeSpec spec;

   public String getChangeOperation() {
      return this.changeOperation;
   }

   public void setChangeOperation(String var1) {
      this.changeOperation = var1;
   }

   public HostNasVolumeSpec getSpec() {
      return this.spec;
   }

   public void setSpec(HostNasVolumeSpec var1) {
      this.spec = var1;
   }
}
