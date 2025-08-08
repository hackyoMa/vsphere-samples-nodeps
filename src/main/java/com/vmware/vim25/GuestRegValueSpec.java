package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "GuestRegValueSpec",
   propOrder = {"name", "data"}
)
public class GuestRegValueSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected GuestRegValueNameSpec name;
   @XmlElement(
      required = true
   )
   protected GuestRegValueDataSpec data;

   public GuestRegValueNameSpec getName() {
      return this.name;
   }

   public void setName(GuestRegValueNameSpec var1) {
      this.name = var1;
   }

   public GuestRegValueDataSpec getData() {
      return this.data;
   }

   public void setData(GuestRegValueDataSpec var1) {
      this.data = var1;
   }
}
