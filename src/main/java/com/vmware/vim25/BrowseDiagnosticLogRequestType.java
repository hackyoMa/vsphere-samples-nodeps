package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "BrowseDiagnosticLogRequestType",
   propOrder = {"_this", "host", "key", "start", "lines"}
)
public class BrowseDiagnosticLogRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   protected ManagedObjectReference host;
   @XmlElement(
      required = true
   )
   protected String key;
   protected Integer start;
   protected Integer lines;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public ManagedObjectReference getHost() {
      return this.host;
   }

   public void setHost(ManagedObjectReference var1) {
      this.host = var1;
   }

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public Integer getStart() {
      return this.start;
   }

   public void setStart(Integer var1) {
      this.start = var1;
   }

   public Integer getLines() {
      return this.lines;
   }

   public void setLines(Integer var1) {
      this.lines = var1;
   }
}
