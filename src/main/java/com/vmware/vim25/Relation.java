package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "Relation",
   propOrder = {"constraint", "name", "version"}
)
public class Relation extends DynamicData {
   protected String constraint;
   @XmlElement(
      required = true
   )
   protected String name;
   protected String version;

   public String getConstraint() {
      return this.constraint;
   }

   public void setConstraint(String var1) {
      this.constraint = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public String getVersion() {
      return this.version;
   }

   public void setVersion(String var1) {
      this.version = var1;
   }
}
