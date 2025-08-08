package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostConnectSpec",
   propOrder = {"hostName", "port", "sslThumbprint", "userName", "password", "vmFolder", "force", "vimAccountName", "vimAccountPassword", "managementIp", "lockdownMode", "hostGateway"}
)
public class HostConnectSpec extends DynamicData {
   protected String hostName;
   protected Integer port;
   protected String sslThumbprint;
   protected String userName;
   protected String password;
   protected ManagedObjectReference vmFolder;
   protected boolean force;
   protected String vimAccountName;
   protected String vimAccountPassword;
   protected String managementIp;
   protected HostLockdownMode lockdownMode;
   protected HostGatewaySpec hostGateway;

   public String getHostName() {
      return this.hostName;
   }

   public void setHostName(String var1) {
      this.hostName = var1;
   }

   public Integer getPort() {
      return this.port;
   }

   public void setPort(Integer var1) {
      this.port = var1;
   }

   public String getSslThumbprint() {
      return this.sslThumbprint;
   }

   public void setSslThumbprint(String var1) {
      this.sslThumbprint = var1;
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

   public ManagedObjectReference getVmFolder() {
      return this.vmFolder;
   }

   public void setVmFolder(ManagedObjectReference var1) {
      this.vmFolder = var1;
   }

   public boolean isForce() {
      return this.force;
   }

   public void setForce(boolean var1) {
      this.force = var1;
   }

   public String getVimAccountName() {
      return this.vimAccountName;
   }

   public void setVimAccountName(String var1) {
      this.vimAccountName = var1;
   }

   public String getVimAccountPassword() {
      return this.vimAccountPassword;
   }

   public void setVimAccountPassword(String var1) {
      this.vimAccountPassword = var1;
   }

   public String getManagementIp() {
      return this.managementIp;
   }

   public void setManagementIp(String var1) {
      this.managementIp = var1;
   }

   public HostLockdownMode getLockdownMode() {
      return this.lockdownMode;
   }

   public void setLockdownMode(HostLockdownMode var1) {
      this.lockdownMode = var1;
   }

   public HostGatewaySpec getHostGateway() {
      return this.hostGateway;
   }

   public void setHostGateway(HostGatewaySpec var1) {
      this.hostGateway = var1;
   }
}
