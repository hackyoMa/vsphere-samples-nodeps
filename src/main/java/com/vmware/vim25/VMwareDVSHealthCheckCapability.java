package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VMwareDVSHealthCheckCapability",
   propOrder = {"vlanMtuSupported", "teamingSupported"}
)
public class VMwareDVSHealthCheckCapability extends DVSHealthCheckCapability {
   protected boolean vlanMtuSupported;
   protected boolean teamingSupported;

   public boolean isVlanMtuSupported() {
      return this.vlanMtuSupported;
   }

   public void setVlanMtuSupported(boolean var1) {
      this.vlanMtuSupported = var1;
   }

   public boolean isTeamingSupported() {
      return this.teamingSupported;
   }

   public void setTeamingSupported(boolean var1) {
      this.teamingSupported = var1;
   }
}
