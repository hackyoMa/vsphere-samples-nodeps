package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostNasVolumeSpec",
   propOrder = {"remoteHost", "remotePath", "localPath", "accessMode", "type", "userName", "password", "remoteHostNames", "securityType"}
)
public class HostNasVolumeSpec extends DynamicData {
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
   protected String localPath;
   @XmlElement(
      required = true
   )
   protected String accessMode;
   protected String type;
   protected String userName;
   protected String password;
   protected List<String> remoteHostNames;
   protected String securityType;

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

   public String getLocalPath() {
      return this.localPath;
   }

   public void setLocalPath(String var1) {
      this.localPath = var1;
   }

   public String getAccessMode() {
      return this.accessMode;
   }

   public void setAccessMode(String var1) {
      this.accessMode = var1;
   }

   public String getType() {
      return this.type;
   }

   public void setType(String var1) {
      this.type = var1;
   }

   public String getUserName() {
      return this.userName;
   }

   public void setUserName(String var1) {
      this.userName = var1;
   }

   public String getPassword() {
      return this.password;
   }

   public void setPassword(String var1) {
      this.password = var1;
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
}
