package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CustomizationSysprep",
   propOrder = {"guiUnattended", "userData", "guiRunOnce", "identification", "licenseFilePrintData"}
)
public class CustomizationSysprep extends CustomizationIdentitySettings {
   @XmlElement(
      required = true
   )
   protected CustomizationGuiUnattended guiUnattended;
   @XmlElement(
      required = true
   )
   protected CustomizationUserData userData;
   protected CustomizationGuiRunOnce guiRunOnce;
   @XmlElement(
      required = true
   )
   protected CustomizationIdentification identification;
   protected CustomizationLicenseFilePrintData licenseFilePrintData;

   public CustomizationGuiUnattended getGuiUnattended() {
      return this.guiUnattended;
   }

   public void setGuiUnattended(CustomizationGuiUnattended var1) {
      this.guiUnattended = var1;
   }

   public CustomizationUserData getUserData() {
      return this.userData;
   }

   public void setUserData(CustomizationUserData var1) {
      this.userData = var1;
   }

   public CustomizationGuiRunOnce getGuiRunOnce() {
      return this.guiRunOnce;
   }

   public void setGuiRunOnce(CustomizationGuiRunOnce var1) {
      this.guiRunOnce = var1;
   }

   public CustomizationIdentification getIdentification() {
      return this.identification;
   }

   public void setIdentification(CustomizationIdentification var1) {
      this.identification = var1;
   }

   public CustomizationLicenseFilePrintData getLicenseFilePrintData() {
      return this.licenseFilePrintData;
   }

   public void setLicenseFilePrintData(CustomizationLicenseFilePrintData var1) {
      this.licenseFilePrintData = var1;
   }
}
