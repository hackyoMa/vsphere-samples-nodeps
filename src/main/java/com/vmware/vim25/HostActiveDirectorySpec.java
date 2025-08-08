package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostActiveDirectorySpec",
   propOrder = {"domainName", "userName", "password", "camServer", "thumbprint", "smartCardAuthenticationEnabled", "smartCardTrustAnchors"}
)
public class HostActiveDirectorySpec extends DynamicData {
   protected String domainName;
   protected String userName;
   protected String password;
   protected String camServer;
   protected String thumbprint;
   protected Boolean smartCardAuthenticationEnabled;
   protected List<String> smartCardTrustAnchors;

   public String getDomainName() {
      return this.domainName;
   }

   public void setDomainName(String var1) {
      this.domainName = var1;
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

   public String getCamServer() {
      return this.camServer;
   }

   public void setCamServer(String var1) {
      this.camServer = var1;
   }

   public String getThumbprint() {
      return this.thumbprint;
   }

   public void setThumbprint(String var1) {
      this.thumbprint = var1;
   }

   public Boolean isSmartCardAuthenticationEnabled() {
      return this.smartCardAuthenticationEnabled;
   }

   public void setSmartCardAuthenticationEnabled(Boolean var1) {
      this.smartCardAuthenticationEnabled = var1;
   }

   public List<String> getSmartCardTrustAnchors() {
      if (this.smartCardTrustAnchors == null) {
         this.smartCardTrustAnchors = new ArrayList();
      }

      return this.smartCardTrustAnchors;
   }
}
