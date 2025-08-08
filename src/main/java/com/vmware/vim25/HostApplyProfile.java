package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostApplyProfile",
   propOrder = {"memory", "storage", "network", "datetime", "firewall", "security", "service", "option", "userAccount", "usergroupAccount", "authentication"}
)
public class HostApplyProfile extends ApplyProfile {
   protected HostMemoryProfile memory;
   protected StorageProfile storage;
   protected NetworkProfile network;
   protected DateTimeProfile datetime;
   protected FirewallProfile firewall;
   protected SecurityProfile security;
   protected List<ServiceProfile> service;
   protected List<OptionProfile> option;
   protected List<UserProfile> userAccount;
   protected List<UserGroupProfile> usergroupAccount;
   protected AuthenticationProfile authentication;

   public HostMemoryProfile getMemory() {
      return this.memory;
   }

   public void setMemory(HostMemoryProfile var1) {
      this.memory = var1;
   }

   public StorageProfile getStorage() {
      return this.storage;
   }

   public void setStorage(StorageProfile var1) {
      this.storage = var1;
   }

   public NetworkProfile getNetwork() {
      return this.network;
   }

   public void setNetwork(NetworkProfile var1) {
      this.network = var1;
   }

   public DateTimeProfile getDatetime() {
      return this.datetime;
   }

   public void setDatetime(DateTimeProfile var1) {
      this.datetime = var1;
   }

   public FirewallProfile getFirewall() {
      return this.firewall;
   }

   public void setFirewall(FirewallProfile var1) {
      this.firewall = var1;
   }

   public SecurityProfile getSecurity() {
      return this.security;
   }

   public void setSecurity(SecurityProfile var1) {
      this.security = var1;
   }

   public List<ServiceProfile> getService() {
      if (this.service == null) {
         this.service = new ArrayList();
      }

      return this.service;
   }

   public List<OptionProfile> getOption() {
      if (this.option == null) {
         this.option = new ArrayList();
      }

      return this.option;
   }

   public List<UserProfile> getUserAccount() {
      if (this.userAccount == null) {
         this.userAccount = new ArrayList();
      }

      return this.userAccount;
   }

   public List<UserGroupProfile> getUsergroupAccount() {
      if (this.usergroupAccount == null) {
         this.usergroupAccount = new ArrayList();
      }

      return this.usergroupAccount;
   }

   public AuthenticationProfile getAuthentication() {
      return this.authentication;
   }

   public void setAuthentication(AuthenticationProfile var1) {
      this.authentication = var1;
   }
}
