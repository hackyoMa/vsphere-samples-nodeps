package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostTpmAttestationInfo",
   propOrder = {"time", "status", "message"}
)
public class HostTpmAttestationInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar time;
   @XmlElement(
      required = true
   )
   protected HostTpmAttestationInfoAcceptanceStatus status;
   protected LocalizableMessage message;

   public XMLGregorianCalendar getTime() {
      return this.time;
   }

   public void setTime(XMLGregorianCalendar var1) {
      this.time = var1;
   }

   public HostTpmAttestationInfoAcceptanceStatus getStatus() {
      return this.status;
   }

   public void setStatus(HostTpmAttestationInfoAcceptanceStatus var1) {
      this.status = var1;
   }

   public LocalizableMessage getMessage() {
      return this.message;
   }

   public void setMessage(LocalizableMessage var1) {
      this.message = var1;
   }
}
