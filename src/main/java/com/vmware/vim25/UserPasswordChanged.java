package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "UserPasswordChanged",
   propOrder = {"userLogin"}
)
public class UserPasswordChanged extends HostEvent {
   @XmlElement(
      required = true
   )
   protected String userLogin;

   public String getUserLogin() {
      return this.userLogin;
   }

   public void setUserLogin(String var1) {
      this.userLogin = var1;
   }
}
