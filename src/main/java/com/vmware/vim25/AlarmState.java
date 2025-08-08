package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "AlarmState",
   propOrder = {"key", "entity", "alarm", "overallStatus", "time", "acknowledged", "acknowledgedByUser", "acknowledgedTime", "eventKey"}
)
public class AlarmState extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String key;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference entity;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference alarm;
   @XmlElement(
      required = true
   )
   protected ManagedEntityStatus overallStatus;
   @XmlElement(
      required = true
   )
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar time;
   protected Boolean acknowledged;
   protected String acknowledgedByUser;
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar acknowledgedTime;
   protected Integer eventKey;

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public ManagedObjectReference getEntity() {
      return this.entity;
   }

   public void setEntity(ManagedObjectReference var1) {
      this.entity = var1;
   }

   public ManagedObjectReference getAlarm() {
      return this.alarm;
   }

   public void setAlarm(ManagedObjectReference var1) {
      this.alarm = var1;
   }

   public ManagedEntityStatus getOverallStatus() {
      return this.overallStatus;
   }

   public void setOverallStatus(ManagedEntityStatus var1) {
      this.overallStatus = var1;
   }

   public XMLGregorianCalendar getTime() {
      return this.time;
   }

   public void setTime(XMLGregorianCalendar var1) {
      this.time = var1;
   }

   public Boolean isAcknowledged() {
      return this.acknowledged;
   }

   public void setAcknowledged(Boolean var1) {
      this.acknowledged = var1;
   }

   public String getAcknowledgedByUser() {
      return this.acknowledgedByUser;
   }

   public void setAcknowledgedByUser(String var1) {
      this.acknowledgedByUser = var1;
   }

   public XMLGregorianCalendar getAcknowledgedTime() {
      return this.acknowledgedTime;
   }

   public void setAcknowledgedTime(XMLGregorianCalendar var1) {
      this.acknowledgedTime = var1;
   }

   public Integer getEventKey() {
      return this.eventKey;
   }

   public void setEventKey(Integer var1) {
      this.eventKey = var1;
   }
}
