package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "NetIpConfigInfoIpAddress",
   propOrder = {"ipAddress", "prefixLength", "origin", "state", "lifetime"}
)
public class NetIpConfigInfoIpAddress extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String ipAddress;
   protected int prefixLength;
   protected String origin;
   protected String state;
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar lifetime;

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

   public String getOrigin() {
      return this.origin;
   }

   public void setOrigin(String var1) {
      this.origin = var1;
   }

   public String getState() {
      return this.state;
   }

   public void setState(String var1) {
      this.state = var1;
   }

   public XMLGregorianCalendar getLifetime() {
      return this.lifetime;
   }

   public void setLifetime(XMLGregorianCalendar var1) {
      this.lifetime = var1;
   }
}
