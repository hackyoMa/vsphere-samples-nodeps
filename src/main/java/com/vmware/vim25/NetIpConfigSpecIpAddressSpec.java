package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "NetIpConfigSpecIpAddressSpec",
   propOrder = {"ipAddress", "prefixLength", "operation"}
)
public class NetIpConfigSpecIpAddressSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String ipAddress;
   protected int prefixLength;
   @XmlElement(
      required = true
   )
   protected String operation;

   public String getIpAddress() {
      return this.ipAddress;
   }

   public void setIpAddress(String var1) {
      this.ipAddress = var1;
   }

   public int getPrefixLength() {
      return this.prefixLength;
   }

   public void setPrefixLength(int var1) {
      this.prefixLength = var1;
   }

   public String getOperation() {
      return this.operation;
   }

   public void setOperation(String var1) {
      this.operation = var1;
   }
}
