package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "SendEmailAction",
   propOrder = {"toList", "ccList", "subject", "body"}
)
public class SendEmailAction extends Action {
   @XmlElement(
      required = true
   )
   protected String toList;
   @XmlElement(
      required = true
   )
   protected String ccList;
   @XmlElement(
      required = true
   )
   protected String subject;
   @XmlElement(
      required = true
   )
   protected String body;

   public String getToList() {
      return this.toList;
   }

   public void setToList(String var1) {
      this.toList = var1;
   }

   public String getCcList() {
      return this.ccList;
   }

   public void setCcList(String var1) {
      this.ccList = var1;
   }

   public String getSubject() {
      return this.subject;
   }

   public void setSubject(String var1) {
      this.subject = var1;
   }

   public String getBody() {
      return this.body;
   }

   public void setBody(String var1) {
      this.body = var1;
   }
}
