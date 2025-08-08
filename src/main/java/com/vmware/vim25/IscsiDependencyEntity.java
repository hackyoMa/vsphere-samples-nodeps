package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "IscsiDependencyEntity",
   propOrder = {"pnicDevice", "vnicDevice", "vmhbaName"}
)
public class IscsiDependencyEntity extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String pnicDevice;
   @XmlElement(
      required = true
   )
   protected String vnicDevice;
   @XmlElement(
      required = true
   )
   protected String vmhbaName;

   public String getPnicDevice() {
      return this.pnicDevice;
   }

   public void setPnicDevice(String var1) {
      this.pnicDevice = var1;
   }

   public String getVnicDevice() {
      return this.vnicDevice;
   }

   public void setVnicDevice(String var1) {
      this.vnicDevice = var1;
   }

   public String getVmhbaName() {
      return this.vmhbaName;
   }

   public void setVmhbaName(String var1) {
      this.vmhbaName = var1;
   }
}
