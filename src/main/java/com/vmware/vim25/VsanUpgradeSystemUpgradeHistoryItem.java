package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VsanUpgradeSystemUpgradeHistoryItem",
   propOrder = {"timestamp", "host", "message", "task"}
)
@XmlSeeAlso({VsanUpgradeSystemUpgradeHistoryDiskGroupOp.class, VsanUpgradeSystemUpgradeHistoryPreflightFail.class})
public class VsanUpgradeSystemUpgradeHistoryItem extends DynamicData {
   @XmlElement(
      required = true
   )
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar timestamp;
   protected ManagedObjectReference host;
   @XmlElement(
      required = true
   )
   protected String message;
   protected ManagedObjectReference task;

   public XMLGregorianCalendar getTimestamp() {
      return this.timestamp;
   }

   public void setTimestamp(XMLGregorianCalendar var1) {
      this.timestamp = var1;
   }

   public ManagedObjectReference getHost() {
      return this.host;
   }

   public void setHost(ManagedObjectReference var1) {
      this.host = var1;
   }

   public String getMessage() {
      return this.message;
   }

   public void setMessage(String var1) {
      this.message = var1;
   }

   public ManagedObjectReference getTask() {
      return this.task;
   }

   public void setTask(ManagedObjectReference var1) {
      this.task = var1;
   }
}
