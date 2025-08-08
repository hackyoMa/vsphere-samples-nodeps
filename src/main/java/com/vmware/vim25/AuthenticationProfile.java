package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "AuthenticationProfile",
   propOrder = {"activeDirectory"}
)
public class AuthenticationProfile extends ApplyProfile {
   protected ActiveDirectoryProfile activeDirectory;

   public ActiveDirectoryProfile getActiveDirectory() {
      return this.activeDirectory;
   }

   public void setActiveDirectory(ActiveDirectoryProfile var1) {
      this.activeDirectory = var1;
   }
}
