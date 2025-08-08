package com.vmware.vsphereautomation.lookup;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ArrayOfLookupServiceRegistrationEndpoint",
   propOrder = {"lookupServiceRegistrationEndpoint"}
)
public class ArrayOfLookupServiceRegistrationEndpoint {
   @XmlElement(
      name = "LookupServiceRegistrationEndpoint"
   )
   protected List<LookupServiceRegistrationEndpoint> lookupServiceRegistrationEndpoint;

   public List<LookupServiceRegistrationEndpoint> getLookupServiceRegistrationEndpoint() {
      if (this.lookupServiceRegistrationEndpoint == null) {
         this.lookupServiceRegistrationEndpoint = new ArrayList();
      }

      return this.lookupServiceRegistrationEndpoint;
   }
}
