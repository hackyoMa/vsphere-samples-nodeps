package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CustomizationIdentification",
   propOrder = {"joinWorkgroup", "joinDomain", "domainAdmin", "domainAdminPassword"}
)
public class CustomizationIdentification extends DynamicData {
   protected String joinWorkgroup;
   protected String joinDomain;
   protected String domainAdmin;
   protected CustomizationPassword domainAdminPassword;

   public String getJoinWorkgroup() {
      return this.joinWorkgroup;
   }

   public void setJoinWorkgroup(String var1) {
      this.joinWorkgroup = var1;
   }

   public String getJoinDomain() {
      return this.joinDomain;
   }

   public void setJoinDomain(String var1) {
      this.joinDomain = var1;
   }

   public String getDomainAdmin() {
      return this.domainAdmin;
   }

   public void setDomainAdmin(String var1) {
      this.domainAdmin = var1;
   }

   public CustomizationPassword getDomainAdminPassword() {
      return this.domainAdminPassword;
   }

   public void setDomainAdminPassword(CustomizationPassword var1) {
      this.domainAdminPassword = var1;
   }
}
