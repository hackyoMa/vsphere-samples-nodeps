package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostSriovConfig",
   propOrder = {"sriovEnabled", "numVirtualFunction"}
)
public class HostSriovConfig extends HostPciPassthruConfig {
   protected boolean sriovEnabled;
   protected int numVirtualFunction;

   public boolean isSriovEnabled() {
      return this.sriovEnabled;
   }

   public void setSriovEnabled(boolean var1) {
      this.sriovEnabled = var1;
   }

   public int getNumVirtualFunction() {
      return this.numVirtualFunction;
   }

   public void setNumVirtualFunction(int var1) {
      this.numVirtualFunction = var1;
   }
}
