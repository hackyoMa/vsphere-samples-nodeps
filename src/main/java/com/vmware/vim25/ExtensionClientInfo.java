package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ExtensionClientInfo",
   propOrder = {"version", "description", "company", "type", "url"}
)
public class ExtensionClientInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String version;
   @XmlElement(
      required = true
   )
   protected Description description;
   @XmlElement(
      required = true
   )
   protected String company;
   @XmlElement(
      required = true
   )
   protected String type;
   @XmlElement(
      required = true
   )
   protected String url;

   public String getVersion() {
      return this.version;
   }

   public void setVersion(String var1) {
      this.version = var1;
   }

   public Description getDescription() {
      return this.description;
   }

   public void setDescription(Description var1) {
      this.description = var1;
   }

   public String getCompany() {
      return this.company;
   }

   public void setCompany(String var1) {
      this.company = var1;
   }

   public String getType() {
      return this.type;
   }

   public void setType(String var1) {
      this.type = var1;
   }

   public String getUrl() {
      return this.url;
   }

   public void setUrl(String var1) {
      this.url = var1;
   }
}
