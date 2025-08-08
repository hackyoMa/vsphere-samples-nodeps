package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineWindowsQuiesceSpec",
   propOrder = {"vssBackupType", "vssBootableSystemState", "vssPartialFileSupport", "vssBackupContext"}
)
public class VirtualMachineWindowsQuiesceSpec extends VirtualMachineGuestQuiesceSpec {
   protected Integer vssBackupType;
   protected Boolean vssBootableSystemState;
   protected Boolean vssPartialFileSupport;
   protected String vssBackupContext;

   public Integer getVssBackupType() {
      return this.vssBackupType;
   }

   public void setVssBackupType(Integer var1) {
      this.vssBackupType = var1;
   }

   public Boolean isVssBootableSystemState() {
      return this.vssBootableSystemState;
   }

   public void setVssBootableSystemState(Boolean var1) {
      this.vssBootableSystemState = var1;
   }

   public Boolean isVssPartialFileSupport() {
      return this.vssPartialFileSupport;
   }

   public void setVssPartialFileSupport(Boolean var1) {
      this.vssPartialFileSupport = var1;
   }

   public String getVssBackupContext() {
      return this.vssBackupContext;
   }

   public void setVssBackupContext(String var1) {
      this.vssBackupContext = var1;
   }
}
