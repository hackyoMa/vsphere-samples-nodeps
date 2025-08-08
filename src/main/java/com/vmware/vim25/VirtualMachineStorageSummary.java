package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineStorageSummary",
   propOrder = {"committed", "uncommitted", "unshared", "timestamp"}
)
public class VirtualMachineStorageSummary extends DynamicData {
   protected long committed;
   protected long uncommitted;
   protected long unshared;
   @XmlElement(
      required = true
   )
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar timestamp;

   public long getCommitted() {
      return this.committed;
   }

   public void setCommitted(long var1) {
      this.committed = var1;
   }

   public long getUncommitted() {
      return this.uncommitted;
   }

   public void setUncommitted(long var1) {
      this.uncommitted = var1;
   }

   public long getUnshared() {
      return this.unshared;
   }

   public void setUnshared(long var1) {
      this.unshared = var1;
   }

   public XMLGregorianCalendar getTimestamp() {
      return this.timestamp;
   }

   public void setTimestamp(XMLGregorianCalendar var1) {
      this.timestamp = var1;
   }
}
