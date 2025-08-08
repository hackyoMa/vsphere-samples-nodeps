package com.vmware.vsphereautomation.lookup;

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
   name = "RetrieveServiceContentResponse"
)
public class RetrieveServiceContentResponse {
   @XmlElement(
      required = true
   )
   protected LookupServiceContent returnval;

   public LookupServiceContent getReturnval() {
      return this.returnval;
   }

   public void setReturnval(LookupServiceContent var1) {
      this.returnval = var1;
   }
}
