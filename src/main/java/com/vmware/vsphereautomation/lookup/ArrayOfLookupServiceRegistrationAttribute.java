package com.vmware.vsphereautomation.lookup;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ArrayOfLookupServiceRegistrationAttribute",
   propOrder = {"lookupServiceRegistrationAttribute"}
)
public class ArrayOfLookupServiceRegistrationAttribute {
   @XmlElement(
      name = "LookupServiceRegistrationAttribute"
   )
   protected List<LookupServiceRegistrationAttribute> lookupServiceRegistrationAttribute;

   public List<LookupServiceRegistrationAttribute> getLookupServiceRegistrationAttribute() {
      if (this.lookupServiceRegistrationAttribute == null) {
         this.lookupServiceRegistrationAttribute = new ArrayList();
      }

      return this.lookupServiceRegistrationAttribute;
   }
}
