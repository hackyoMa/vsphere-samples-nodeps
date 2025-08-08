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
   name = "GetResponse"
)
public class GetResponse {
   @XmlElement(
      required = true
   )
   protected LookupServiceRegistrationInfo returnval;

   public LookupServiceRegistrationInfo getReturnval() {
      return this.returnval;
   }

   public void setReturnval(LookupServiceRegistrationInfo var1) {
      this.returnval = var1;
   }
}
