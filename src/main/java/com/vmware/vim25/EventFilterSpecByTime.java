package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "EventFilterSpecByTime",
   propOrder = {"beginTime", "endTime"}
)
public class EventFilterSpecByTime extends DynamicData {
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar beginTime;
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar endTime;

   public XMLGregorianCalendar getBeginTime() {
      return this.beginTime;
   }

   public void setBeginTime(XMLGregorianCalendar var1) {
      this.beginTime = var1;
   }

   public XMLGregorianCalendar getEndTime() {
      return this.endTime;
   }

   public void setEndTime(XMLGregorianCalendar var1) {
      this.endTime = var1;
   }
}
