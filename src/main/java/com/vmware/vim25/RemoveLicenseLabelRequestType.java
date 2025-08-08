package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "RemoveLicenseLabelRequestType",
   propOrder = {"_this", "licenseKey", "labelKey"}
)
public class RemoveLicenseLabelRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String licenseKey;
   @XmlElement(
      required = true
   )
   protected String labelKey;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getLicenseKey() {
      return this.licenseKey;
   }

   public void setLicenseKey(String var1) {
      this.licenseKey = var1;
   }

   public String getLabelKey() {
      return this.labelKey;
   }

   public void setLabelKey(String var1) {
      this.labelKey = var1;
   }
}
