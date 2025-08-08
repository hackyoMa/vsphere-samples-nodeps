package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "InvalidArgument",
   propOrder = {"invalidProperty"}
)
@XmlSeeAlso({InvalidIndexArgument.class, InvalidDasConfigArgument.class, InvalidDrsBehaviorForFtVm.class, IncompatibleSetting.class, InvalidDasRestartPriorityForFtVm.class})
public class InvalidArgument extends RuntimeFault {
   protected String invalidProperty;

   public String getInvalidProperty() {
      return this.invalidProperty;
   }

   public void setInvalidProperty(String var1) {
      this.invalidProperty = var1;
   }
}
