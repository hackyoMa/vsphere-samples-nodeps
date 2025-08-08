package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "AlarmInfo",
   propOrder = {"key", "alarm", "entity", "lastModifiedTime", "lastModifiedUser", "creationEventId"}
)
public class AlarmInfo extends AlarmSpec {
   @XmlElement(
      required = true
   )
   protected String key;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference alarm;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference entity;
   @XmlElement(
      required = true
   )
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar lastModifiedTime;
   @XmlElement(
      required = true
   )
   protected String lastModifiedUser;
   protected int creationEventId;

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public ManagedObjectReference getAlarm() {
      return this.alarm;
   }

   public void setAlarm(ManagedObjectReference var1) {
      this.alarm = var1;
   }

   public ManagedObjectReference getEntity() {
      return this.entity;
   }

   public void setEntity(ManagedObjectReference var1) {
      this.entity = var1;
   }

   public XMLGregorianCalendar getLastModifiedTime() {
      return this.lastModifiedTime;
   }

   public void setLastModifiedTime(XMLGregorianCalendar var1) {
      this.lastModifiedTime = var1;
   }

   public String getLastModifiedUser() {
      return this.lastModifiedUser;
   }

   public void setLastModifiedUser(String var1) {
      this.lastModifiedUser = var1;
   }

   public int getCreationEventId() {
      return this.creationEventId;
   }

   public void setCreationEventId(int var1) {
      this.creationEventId = var1;
   }
}
