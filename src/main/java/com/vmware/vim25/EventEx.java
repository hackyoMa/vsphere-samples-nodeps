package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "EventEx",
   propOrder = {"eventTypeId", "severity", "message", "arguments", "objectId", "objectType", "objectName", "fault"}
)
public class EventEx extends Event {
   @XmlElement(
      required = true
   )
   protected String eventTypeId;
   protected String severity;
   protected String message;
   protected List<KeyAnyValue> arguments;
   protected String objectId;
   protected String objectType;
   protected String objectName;
   protected LocalizedMethodFault fault;

   public String getEventTypeId() {
      return this.eventTypeId;
   }

   public void setEventTypeId(String var1) {
      this.eventTypeId = var1;
   }

   public String getSeverity() {
      return this.severity;
   }

   public void setSeverity(String var1) {
      this.severity = var1;
   }

   public String getMessage() {
      return this.message;
   }

   public void setMessage(String var1) {
      this.message = var1;
   }

   public List<KeyAnyValue> getArguments() {
      if (this.arguments == null) {
         this.arguments = new ArrayList();
      }

      return this.arguments;
   }

   public String getObjectId() {
      return this.objectId;
   }

   public void setObjectId(String var1) {
      this.objectId = var1;
   }

   public String getObjectType() {
      return this.objectType;
   }

   public void setObjectType(String var1) {
      this.objectType = var1;
   }

   public String getObjectName() {
      return this.objectName;
   }

   public void setObjectName(String var1) {
      this.objectName = var1;
   }

   public LocalizedMethodFault getFault() {
      return this.fault;
   }

   public void setFault(LocalizedMethodFault var1) {
      this.fault = var1;
   }
}
