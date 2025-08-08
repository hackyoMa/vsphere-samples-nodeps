package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "AgentInstallFailed",
   propOrder = {"reason", "statusCode", "installerOutput"}
)
public class AgentInstallFailed extends HostConnectFault {
   protected String reason;
   protected Integer statusCode;
   protected String installerOutput;

   public String getReason() {
      return this.reason;
   }

   public void setReason(String var1) {
      this.reason = var1;
   }

   public Integer getStatusCode() {
      return this.statusCode;
   }

   public void setStatusCode(Integer var1) {
      this.statusCode = var1;
   }

   public String getInstallerOutput() {
      return this.installerOutput;
   }

   public void setInstallerOutput(String var1) {
      this.installerOutput = var1;
   }
}
