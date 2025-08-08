package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostHasComponentFailure",
   propOrder = {"hostName", "componentType", "componentName"}
)
public class HostHasComponentFailure extends VimFault {
   @XmlElement(
      required = true
   )
   protected String hostName;
   @XmlElement(
      required = true
   )
   protected String componentType;
   @XmlElement(
      required = true
   )
   protected String componentName;

   public String getHostName() {
      return this.hostName;
   }

   public void setHostName(String var1) {
      this.hostName = var1;
   }

   public String getComponentType() {
      return this.componentType;
   }

   public void setComponentType(String var1) {
      this.componentType = var1;
   }

   public String getComponentName() {
      return this.componentName;
   }

   public void setComponentName(String var1) {
      this.componentName = var1;
   }
}
