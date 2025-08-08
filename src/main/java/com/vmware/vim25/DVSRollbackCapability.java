package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DVSRollbackCapability",
   propOrder = {"rollbackSupported"}
)
public class DVSRollbackCapability extends DynamicData {
   protected boolean rollbackSupported;

   public boolean isRollbackSupported() {
      return this.rollbackSupported;
   }

   public void setRollbackSupported(boolean var1) {
      this.rollbackSupported = var1;
   }
}
