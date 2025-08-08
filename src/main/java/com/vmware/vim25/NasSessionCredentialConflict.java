package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "NasSessionCredentialConflict",
   propOrder = {"remoteHost", "remotePath", "userName"}
)
public class NasSessionCredentialConflict extends NasConfigFault {
   @XmlElement(
      required = true
   )
   protected String remoteHost;
   @XmlElement(
      required = true
   )
   protected String remotePath;
   @XmlElement(
      required = true
   )
   protected String userName;

   public String getRemoteHost() {
      return this.remoteHost;
   }

   public void setRemoteHost(String var1) {
      this.remoteHost = var1;
   }

   public String getRemotePath() {
      return this.remotePath;
   }

   public void setRemotePath(String var1) {
      this.remotePath = var1;
   }

   public String getUserName() {
      return this.userName;
   }

   public void setUserName(String var1) {
      this.userName = var1;
   }
}
