package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostPatchManagerPatchManagerOperationSpec",
   propOrder = {"proxy", "port", "userName", "password", "cmdOption"}
)
public class HostPatchManagerPatchManagerOperationSpec extends DynamicData {
   protected String proxy;
   protected Integer port;
   protected String userName;
   protected String password;
   protected String cmdOption;

   public String getProxy() {
      return this.proxy;
   }

   public void setProxy(String var1) {
      this.proxy = var1;
   }

   public Integer getPort() {
      return this.port;
   }

   public void setPort(Integer var1) {
      this.port = var1;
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

   public String getCmdOption() {
      return this.cmdOption;
   }

   public void setCmdOption(String var1) {
      this.cmdOption = var1;
   }
}
