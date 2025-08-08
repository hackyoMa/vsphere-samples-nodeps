package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "GuestRegValueBinarySpec",
   propOrder = {"value"}
)
public class GuestRegValueBinarySpec extends GuestRegValueDataSpec {
   protected byte[] value;

   public byte[] getValue() {
      return this.value;
   }

   public void setValue(byte[] var1) {
      this.value = var1;
   }
}
