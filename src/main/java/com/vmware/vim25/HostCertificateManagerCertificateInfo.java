package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostCertificateManagerCertificateInfo",
   propOrder = {"issuer", "notBefore", "notAfter", "subject", "status"}
)
public class HostCertificateManagerCertificateInfo extends DynamicData {
   protected String issuer;
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar notBefore;
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar notAfter;
   protected String subject;
   @XmlElement(
      required = true
   )
   protected String status;

   public String getIssuer() {
      return this.issuer;
   }

   public void setIssuer(String var1) {
      this.issuer = var1;
   }

   public XMLGregorianCalendar getNotBefore() {
      return this.notBefore;
   }

   public void setNotBefore(XMLGregorianCalendar var1) {
      this.notBefore = var1;
   }

   public XMLGregorianCalendar getNotAfter() {
      return this.notAfter;
   }

   public void setNotAfter(XMLGregorianCalendar var1) {
      this.notAfter = var1;
   }

   public String getSubject() {
      return this.subject;
   }

   public void setSubject(String var1) {
      this.subject = var1;
   }

   public String getStatus() {
      return this.status;
   }

   public void setStatus(String var1) {
      this.status = var1;
   }
}
