package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "SystemEventInfo",
   propOrder = {"recordId", "when", "selType", "message", "sensorNumber"}
)
public class SystemEventInfo extends DynamicData {
   protected long recordId;
   @XmlElement(
      required = true
   )
   protected String when;
   protected long selType;
   @XmlElement(
      required = true
   )
   protected String message;
   protected long sensorNumber;

   public long getRecordId() {
      return this.recordId;
   }

   public void setRecordId(long var1) {
      this.recordId = var1;
   }

   public String getWhen() {
      return this.when;
   }

   public void setWhen(String var1) {
      this.when = var1;
   }

   public long getSelType() {
      return this.selType;
   }

   public void setSelType(long var1) {
      this.selType = var1;
   }

   public String getMessage() {
      return this.message;
   }

   public void setMessage(String var1) {
      this.message = var1;
   }

   public long getSensorNumber() {
      return this.sensorNumber;
   }

   public void setSensorNumber(long var1) {
      this.sensorNumber = var1;
   }
}
