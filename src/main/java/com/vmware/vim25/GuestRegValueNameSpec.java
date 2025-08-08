package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "GuestRegValueNameSpec",
   propOrder = {"keyName", "name"}
)
public class GuestRegValueNameSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected GuestRegKeyNameSpec keyName;
   @XmlElement(
      required = true
   )
   protected String name;

   public GuestRegKeyNameSpec getKeyName() {
      return this.keyName;
   }

   public void setKeyName(GuestRegKeyNameSpec var1) {
      this.keyName = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }
}
