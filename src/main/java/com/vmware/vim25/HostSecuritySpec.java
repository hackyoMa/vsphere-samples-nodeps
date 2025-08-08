package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostSecuritySpec",
   propOrder = {"adminPassword", "removePermission", "addPermission"}
)
public class HostSecuritySpec extends DynamicData {
   protected String adminPassword;
   protected List<Permission> removePermission;
   protected List<Permission> addPermission;

   public String getAdminPassword() {
      return this.adminPassword;
   }

   public void setAdminPassword(String var1) {
      this.adminPassword = var1;
   }

   public List<Permission> getRemovePermission() {
      if (this.removePermission == null) {
         this.removePermission = new ArrayList();
      }

      return this.removePermission;
   }

   public List<Permission> getAddPermission() {
      if (this.addPermission == null) {
         this.addPermission = new ArrayList();
      }

      return this.addPermission;
   }
}
