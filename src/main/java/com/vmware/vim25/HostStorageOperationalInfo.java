package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostStorageOperationalInfo",
   propOrder = {"property", "value"}
)
public class HostStorageOperationalInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String property;
   @XmlElement(
      required = true
   )
   protected String value;

   public String getProperty() {
      return this.property;
   }

   public void setProperty(String var1) {
      this.property = var1;
   }

   public String getValue() {
      return this.value;
   }

   public void setValue(String var1) {
      this.value = var1;
   }
}
