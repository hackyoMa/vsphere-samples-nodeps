package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "SessionManagerLocalTicket",
   propOrder = {"userName", "passwordFilePath"}
)
public class SessionManagerLocalTicket extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String userName;
   @XmlElement(
      required = true
   )
   protected String passwordFilePath;

   public String getUserName() {
      return this.userName;
   }

   public void setUserName(String var1) {
      this.userName = var1;
   }

   public String getPasswordFilePath() {
      return this.passwordFilePath;
   }

   public void setPasswordFilePath(String var1) {
      this.passwordFilePath = var1;
   }
}
