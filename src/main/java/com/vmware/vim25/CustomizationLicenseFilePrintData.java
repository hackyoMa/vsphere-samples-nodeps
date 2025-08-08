package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CustomizationLicenseFilePrintData",
   propOrder = {"autoMode", "autoUsers"}
)
public class CustomizationLicenseFilePrintData extends DynamicData {
   @XmlElement(
      required = true
   )
   protected CustomizationLicenseDataMode autoMode;
   protected Integer autoUsers;

   public CustomizationLicenseDataMode getAutoMode() {
      return this.autoMode;
   }

   public void setAutoMode(CustomizationLicenseDataMode var1) {
      this.autoMode = var1;
   }

   public Integer getAutoUsers() {
      return this.autoUsers;
   }

   public void setAutoUsers(Integer var1) {
      this.autoUsers = var1;
   }
}
