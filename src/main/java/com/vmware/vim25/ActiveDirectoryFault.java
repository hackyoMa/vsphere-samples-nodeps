package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ActiveDirectoryFault",
   propOrder = {"errorCode"}
)
@XmlSeeAlso({DomainNotFound.class, InvalidCAMServer.class, NoPermissionOnAD.class, NonADUserRequired.class})
public class ActiveDirectoryFault extends VimFault {
   protected Integer errorCode;

   public Integer getErrorCode() {
      return this.errorCode;
   }

   public void setErrorCode(Integer var1) {
      this.errorCode = var1;
   }
}
