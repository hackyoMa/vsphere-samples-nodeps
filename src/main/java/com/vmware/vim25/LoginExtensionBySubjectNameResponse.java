package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "",
   propOrder = {"returnval"}
)
@XmlRootElement(
   name = "LoginExtensionBySubjectNameResponse"
)
public class LoginExtensionBySubjectNameResponse {
   @XmlElement(
      required = true
   )
   protected UserSession returnval;

   public UserSession getReturnval() {
      return this.returnval;
   }

   public void setReturnval(UserSession var1) {
      this.returnval = var1;
   }
}
