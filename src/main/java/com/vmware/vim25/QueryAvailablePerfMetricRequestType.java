package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "QueryAvailablePerfMetricRequestType",
   propOrder = {"_this", "entity", "beginTime", "endTime", "intervalId"}
)
public class QueryAvailablePerfMetricRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference entity;
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar beginTime;
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar endTime;
   protected Integer intervalId;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public ManagedObjectReference getEntity() {
      return this.entity;
   }

   public void setEntity(ManagedObjectReference var1) {
      this.entity = var1;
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

   public Integer getIntervalId() {
      return this.intervalId;
   }

   public void setIntervalId(Integer var1) {
      this.intervalId = var1;
   }
}
