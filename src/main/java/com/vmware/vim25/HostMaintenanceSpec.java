package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostMaintenanceSpec",
   propOrder = {"vsanMode"}
)
public class HostMaintenanceSpec extends DynamicData {
   protected VsanHostDecommissionMode vsanMode;

   public VsanHostDecommissionMode getVsanMode() {
      return this.vsanMode;
   }

   public void setVsanMode(VsanHostDecommissionMode var1) {
      this.vsanMode = var1;
   }
}
