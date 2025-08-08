package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CustomizationAdapterMapping",
   propOrder = {"macAddress", "adapter"}
)
public class CustomizationAdapterMapping extends DynamicData {
   protected String macAddress;
   @XmlElement(
      required = true
   )
   protected CustomizationIPSettings adapter;

   public String getMacAddress() {
      return this.macAddress;
   }

   public void setMacAddress(String var1) {
      this.macAddress = var1;
   }

   public CustomizationIPSettings getAdapter() {
      return this.adapter;
   }

   public void setAdapter(CustomizationIPSettings var1) {
      this.adapter = var1;
   }
}
