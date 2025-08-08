package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostServiceSourcePackage",
   propOrder = {"sourcePackageName", "description"}
)
public class HostServiceSourcePackage extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String sourcePackageName;
   @XmlElement(
      required = true
   )
   protected String description;

   public String getSourcePackageName() {
      return this.sourcePackageName;
   }

   public void setSourcePackageName(String var1) {
      this.sourcePackageName = var1;
   }

   public String getDescription() {
      return this.description;
   }

   public void setDescription(String var1) {
      this.description = var1;
   }
}
