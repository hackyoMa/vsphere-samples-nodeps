package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CryptoManagerKmipCertificateInfo",
   propOrder = {"subject", "issuer", "serialNumber", "notBefore", "notAfter", "fingerprint", "checkTime", "secondsSinceValid", "secondsBeforeExpire"}
)
public class CryptoManagerKmipCertificateInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String subject;
   @XmlElement(
      required = true
   )
   protected String issuer;
   @XmlElement(
      required = true
   )
   protected String serialNumber;
   @XmlElement(
      required = true
   )
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar notBefore;
   @XmlElement(
      required = true
   )
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar notAfter;
   @XmlElement(
      required = true
   )
   protected String fingerprint;
   @XmlElement(
      required = true
   )
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar checkTime;
   protected Integer secondsSinceValid;
   protected Integer secondsBeforeExpire;

   public String getSubject() {
      return this.subject;
   }

   public void setSubject(String var1) {
      this.subject = var1;
   }

   public String getIssuer() {
      return this.issuer;
   }

   public void setIssuer(String var1) {
      this.issuer = var1;
   }

   public String getSerialNumber() {
      return this.serialNumber;
   }

   public void setSerialNumber(String var1) {
      this.serialNumber = var1;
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

   public String getFingerprint() {
      return this.fingerprint;
   }

   public void setFingerprint(String var1) {
      this.fingerprint = var1;
   }

   public XMLGregorianCalendar getCheckTime() {
      return this.checkTime;
   }

   public void setCheckTime(XMLGregorianCalendar var1) {
      this.checkTime = var1;
   }

   public Integer getSecondsSinceValid() {
      return this.secondsSinceValid;
   }

   public void setSecondsSinceValid(Integer var1) {
      this.secondsSinceValid = var1;
   }

   public Integer getSecondsBeforeExpire() {
      return this.secondsBeforeExpire;
   }

   public void setSecondsBeforeExpire(Integer var1) {
      this.secondsBeforeExpire = var1;
   }
}
