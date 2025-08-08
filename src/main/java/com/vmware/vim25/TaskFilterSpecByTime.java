package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "TaskFilterSpecByTime",
   propOrder = {"timeType", "beginTime", "endTime"}
)
public class TaskFilterSpecByTime extends DynamicData {
   @XmlElement(
      required = true
   )
   protected TaskFilterSpecTimeOption timeType;
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar beginTime;
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar endTime;

   public TaskFilterSpecTimeOption getTimeType() {
      return this.timeType;
   }

   public void setTimeType(TaskFilterSpecTimeOption var1) {
      this.timeType = var1;
   }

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
