package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "UserNotFound",
   propOrder = {"principal", "unresolved"}
)
public class UserNotFound extends VimFault {
   @XmlElement(
      required = true
   )
   protected String principal;
   protected boolean unresolved;

   public String getPrincipal() {
      return this.principal;
   }

   public void setPrincipal(String var1) {
      this.principal = var1;
   }

   public boolean isUnresolved() {
      return this.unresolved;
   }

   public void setUnresolved(boolean var1) {
      this.unresolved = var1;
   }
}
