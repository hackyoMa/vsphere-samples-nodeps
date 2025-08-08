package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "UpdateLicenseLabelRequestType",
   propOrder = {"_this", "licenseKey", "labelKey", "labelValue"}
)
public class UpdateLicenseLabelRequestType {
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
   @XmlElement(
      required = true
   )
   protected String labelValue;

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

   public String getLabelValue() {
      return this.labelValue;
   }

   public void setLabelValue(String var1) {
      this.labelValue = var1;
   }
}
