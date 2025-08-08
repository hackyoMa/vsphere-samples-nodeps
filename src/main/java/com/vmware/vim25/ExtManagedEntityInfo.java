package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ExtManagedEntityInfo",
   propOrder = {"type", "smallIconUrl", "iconUrl", "description"}
)
public class ExtManagedEntityInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String type;
   protected String smallIconUrl;
   protected String iconUrl;
   protected String description;

   public String getType() {
      return this.type;
   }

   public void setType(String var1) {
      this.type = var1;
   }

   public String getSmallIconUrl() {
      return this.smallIconUrl;
   }

   public void setSmallIconUrl(String var1) {
      this.smallIconUrl = var1;
   }

   public String getIconUrl() {
      return this.iconUrl;
   }

   public void setIconUrl(String var1) {
      this.iconUrl = var1;
   }

   public String getDescription() {
      return this.description;
   }

   public void setDescription(String var1) {
      this.description = var1;
   }
}
