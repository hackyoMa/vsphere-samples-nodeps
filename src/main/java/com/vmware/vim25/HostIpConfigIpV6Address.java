package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostIpConfigIpV6Address",
   propOrder = {"ipAddress", "prefixLength", "origin", "dadState", "lifetime", "operation"}
)
public class HostIpConfigIpV6Address extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String ipAddress;
   protected int prefixLength;
   protected String origin;
   protected String dadState;
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar lifetime;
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

   public String getOrigin() {
      return this.origin;
   }

   public void setOrigin(String var1) {
      this.origin = var1;
   }

   public String getDadState() {
      return this.dadState;
   }

   public void setDadState(String var1) {
      this.dadState = var1;
   }

   public XMLGregorianCalendar getLifetime() {
      return this.lifetime;
   }

   public void setLifetime(XMLGregorianCalendar var1) {
      this.lifetime = var1;
   }

   public String getOperation() {
      return this.operation;
   }

   public void setOperation(String var1) {
      this.operation = var1;
   }
}
