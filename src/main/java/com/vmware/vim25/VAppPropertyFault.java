package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VAppPropertyFault",
   propOrder = {"id", "category", "label", "type", "value"}
)
@XmlSeeAlso({InvalidNetworkInType.class, MissingNetworkIpConfig.class, NoVcManagedIpConfigured.class, MissingIpPool.class, InvalidPropertyValue.class, NotUserConfigurableProperty.class, NoAvailableIp.class, InvalidPropertyType.class})
public class VAppPropertyFault extends VmConfigFault {
   @XmlElement(
      required = true
   )
   protected String id;
   @XmlElement(
      required = true
   )
   protected String category;
   @XmlElement(
      required = true
   )
   protected String label;
   @XmlElement(
      required = true
   )
   protected String type;
   @XmlElement(
      required = true
   )
   protected String value;

   public String getId() {
      return this.id;
   }

   public void setId(String var1) {
      this.id = var1;
   }

   public String getCategory() {
      return this.category;
   }

   public void setCategory(String var1) {
      this.category = var1;
   }

   public String getLabel() {
      return this.label;
   }

   public void setLabel(String var1) {
      this.label = var1;
   }

   public String getType() {
      return this.type;
   }

   public void setType(String var1) {
      this.type = var1;
   }

   public String getValue() {
      return this.value;
   }

   public void setValue(String var1) {
      this.value = var1;
   }
}
