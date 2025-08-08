package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostIpmiInfo",
   propOrder = {"bmcIpAddress", "bmcMacAddress", "login", "password"}
)
public class HostIpmiInfo extends DynamicData {
   protected String bmcIpAddress;
   protected String bmcMacAddress;
   protected String login;
   protected String password;

   public String getBmcIpAddress() {
      return this.bmcIpAddress;
   }

   public void setBmcIpAddress(String var1) {
      this.bmcIpAddress = var1;
   }

   public String getBmcMacAddress() {
      return this.bmcMacAddress;
   }

   public void setBmcMacAddress(String var1) {
      this.bmcMacAddress = var1;
   }

   public String getLogin() {
      return this.login;
   }

   public void setLogin(String var1) {
      this.login = var1;
   }

   public String getPassword() {
      return this.password;
   }

   public void setPassword(String var1) {
      this.password = var1;
   }
}
