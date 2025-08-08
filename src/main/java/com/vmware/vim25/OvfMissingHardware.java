package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "OvfMissingHardware",
   propOrder = {"name", "resourceType"}
)
public class OvfMissingHardware extends OvfImport {
   @XmlElement(
      required = true
   )
   protected String name;
   protected int resourceType;

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public int getResourceType() {
      return this.resourceType;
   }

   public void setResourceType(int var1) {
      this.resourceType = var1;
   }
}
