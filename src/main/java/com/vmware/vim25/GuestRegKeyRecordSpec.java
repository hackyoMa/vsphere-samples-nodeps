package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "GuestRegKeyRecordSpec",
   propOrder = {"key", "fault"}
)
public class GuestRegKeyRecordSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected GuestRegKeySpec key;
   protected LocalizedMethodFault fault;

   public GuestRegKeySpec getKey() {
      return this.key;
   }

   public void setKey(GuestRegKeySpec var1) {
      this.key = var1;
   }

   public LocalizedMethodFault getFault() {
      return this.fault;
   }

   public void setFault(LocalizedMethodFault var1) {
      this.fault = var1;
   }
}
