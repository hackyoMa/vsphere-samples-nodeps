package com.vmware.vsphereautomation.lookup;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "LookupServiceRegistrationEndpointType",
   propOrder = {"protocol", "type"}
)
public class LookupServiceRegistrationEndpointType extends DynamicData {
   protected String protocol;
   protected String type;

   public String getProtocol() {
      return this.protocol;
   }

   public void setProtocol(String var1) {
      this.protocol = var1;
   }

   public String getType() {
      return this.type;
   }

   public void setType(String var1) {
      this.type = var1;
   }
}
