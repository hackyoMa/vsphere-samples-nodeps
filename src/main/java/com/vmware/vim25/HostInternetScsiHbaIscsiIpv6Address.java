package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostInternetScsiHbaIscsiIpv6Address",
   propOrder = {"address", "prefixLength", "origin", "operation"}
)
public class HostInternetScsiHbaIscsiIpv6Address extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String address;
   protected int prefixLength;
   @XmlElement(
      required = true
   )
   protected String origin;
   protected String operation;

   public String getAddress() {
      return this.address;
   }

   public void setAddress(String var1) {
      this.address = var1;
   }

   public int getPrefixLength() {
      return this.prefixLength;
   }

   public void setPrefixLength(int var1) {
      this.prefixLength = var1;
   }

   public String getOrigin() {
      return this.origin;
   }

   public void setOrigin(String var1) {
      this.origin = var1;
   }

   public String getOperation() {
      return this.operation;
   }

   public void setOperation(String var1) {
      this.operation = var1;
   }
}
