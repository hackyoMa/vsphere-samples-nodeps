package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CustomizationSpecInfo",
   propOrder = {"name", "description", "type", "changeVersion", "lastUpdateTime"}
)
public class CustomizationSpecInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String name;
   @XmlElement(
      required = true
   )
   protected String description;
   @XmlElement(
      required = true
   )
   protected String type;
   protected String changeVersion;
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar lastUpdateTime;

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public String getDescription() {
      return this.description;
   }

   public void setDescription(String var1) {
      this.description = var1;
   }

   public String getType() {
      return this.type;
   }

   public void setType(String var1) {
      this.type = var1;
   }

   public String getChangeVersion() {
      return this.changeVersion;
   }

   public void setChangeVersion(String var1) {
      this.changeVersion = var1;
   }

   public XMLGregorianCalendar getLastUpdateTime() {
      return this.lastUpdateTime;
   }

   public void setLastUpdateTime(XMLGregorianCalendar var1) {
      this.lastUpdateTime = var1;
   }
}
