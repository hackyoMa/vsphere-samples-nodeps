package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DVSContactInfo",
   propOrder = {"name", "contact"}
)
public class DVSContactInfo extends DynamicData {
   protected String name;
   protected String contact;

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public String getContact() {
      return this.contact;
   }

   public void setContact(String var1) {
      this.contact = var1;
   }
}
