package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "OvfUnsupportedDiskProvisioning",
   propOrder = {"diskProvisioning", "supportedDiskProvisioning"}
)
public class OvfUnsupportedDiskProvisioning extends OvfImport {
   @XmlElement(
      required = true
   )
   protected String diskProvisioning;
   @XmlElement(
      required = true
   )
   protected String supportedDiskProvisioning;

   public String getDiskProvisioning() {
      return this.diskProvisioning;
   }

   public void setDiskProvisioning(String var1) {
      this.diskProvisioning = var1;
   }

   public String getSupportedDiskProvisioning() {
      return this.supportedDiskProvisioning;
   }

   public void setSupportedDiskProvisioning(String var1) {
      this.supportedDiskProvisioning = var1;
   }
}
