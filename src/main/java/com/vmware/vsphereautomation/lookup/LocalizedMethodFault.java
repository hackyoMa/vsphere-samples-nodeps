package com.vmware.vsphereautomation.lookup;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "LocalizedMethodFault",
   propOrder = {"fault", "localizedMessage"}
)
public class LocalizedMethodFault extends DynamicData {
   @XmlElement(
      required = true
   )
   protected MethodFault fault;
   protected String localizedMessage;

   public MethodFault getFault() {
      return this.fault;
   }

   public void setFault(MethodFault var1) {
      this.fault = var1;
   }

   public String getLocalizedMessage() {
      return this.localizedMessage;
   }

   public void setLocalizedMessage(String var1) {
      this.localizedMessage = var1;
   }
}
