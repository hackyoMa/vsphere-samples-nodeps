package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostInternetScsiHbaParamValue",
   propOrder = {"isInherited"}
)
public class HostInternetScsiHbaParamValue extends OptionValue {
   protected Boolean isInherited;

   public Boolean isIsInherited() {
      return this.isInherited;
   }

   public void setIsInherited(Boolean var1) {
      this.isInherited = var1;
   }
}
