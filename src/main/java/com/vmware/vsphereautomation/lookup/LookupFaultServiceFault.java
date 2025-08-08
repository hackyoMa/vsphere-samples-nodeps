package com.vmware.vsphereautomation.lookup;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "LookupFaultServiceFault",
   propOrder = {"errorMessage"}
)
@XmlSeeAlso({LookupFaultEntryExistsFault.class, LookupFaultUnsupportedSiteFault.class, LookupFaultEntryNotFoundFault.class})
public class LookupFaultServiceFault extends MethodFault {
   protected String errorMessage;

   public String getErrorMessage() {
      return this.errorMessage;
   }

   public void setErrorMessage(String var1) {
      this.errorMessage = var1;
   }
}
