package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "NetIpStackInfoDefaultRouter",
   propOrder = {"ipAddress", "device", "lifetime", "preference"}
)
public class NetIpStackInfoDefaultRouter extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String ipAddress;
   @XmlElement(
      required = true
   )
   protected String device;
   @XmlElement(
      required = true
   )
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar lifetime;
   @XmlElement(
      required = true
   )
   protected String preference;

   public String getIpAddress() {
      return this.ipAddress;
   }

   public void setIpAddress(String var1) {
      this.ipAddress = var1;
   }

   public String getDevice() {
      return this.device;
   }

   public void setDevice(String var1) {
      this.device = var1;
   }

   public XMLGregorianCalendar getLifetime() {
      return this.lifetime;
   }

   public void setLifetime(XMLGregorianCalendar var1) {
      this.lifetime = var1;
   }

   public String getPreference() {
      return this.preference;
   }

   public void setPreference(String var1) {
      this.preference = var1;
   }
}
