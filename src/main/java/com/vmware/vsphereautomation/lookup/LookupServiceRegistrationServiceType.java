package com.vmware.vsphereautomation.lookup;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "LookupServiceRegistrationServiceType",
   propOrder = {"product", "type"}
)
public class LookupServiceRegistrationServiceType extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String product;
   @XmlElement(
      required = true
   )
   protected String type;

   public String getProduct() {
      return this.product;
   }

   public void setProduct(String var1) {
      this.product = var1;
   }

   public String getType() {
      return this.type;
   }

   public void setType(String var1) {
      this.type = var1;
   }
}
