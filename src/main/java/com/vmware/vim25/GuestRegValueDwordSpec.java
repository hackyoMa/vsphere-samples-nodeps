package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "GuestRegValueDwordSpec",
   propOrder = {"value"}
)
public class GuestRegValueDwordSpec extends GuestRegValueDataSpec {
   protected int value;

   public int getValue() {
      return this.value;
   }

   public void setValue(int var1) {
      this.value = var1;
   }
}
