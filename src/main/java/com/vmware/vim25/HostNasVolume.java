package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostNasVolume",
   propOrder = {"remoteHost", "remotePath", "userName", "remoteHostNames", "securityType", "protocolEndpoint"}
)
public class HostNasVolume extends HostFileSystemVolume {
   @XmlElement(
      required = true
   )
   protected String remoteHost;
   @XmlElement(
      required = true
   )
   protected String remotePath;
   protected String userName;
   protected List<String> remoteHostNames;
   protected String securityType;
   protected Boolean protocolEndpoint;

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

   public List<String> getRemoteHostNames() {
      if (this.remoteHostNames == null) {
         this.remoteHostNames = new ArrayList();
      }

      return this.remoteHostNames;
   }

   public String getSecurityType() {
      return this.securityType;
   }

   public void setSecurityType(String var1) {
      this.securityType = var1;
   }

   public Boolean isProtocolEndpoint() {
      return this.protocolEndpoint;
   }

   public void setProtocolEndpoint(Boolean var1) {
      this.protocolEndpoint = var1;
   }
}
