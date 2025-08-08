package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "GuestProcessInfo",
   propOrder = {"name", "pid", "owner", "cmdLine", "startTime", "endTime", "exitCode"}
)
public class GuestProcessInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String name;
   protected long pid;
   @XmlElement(
      required = true
   )
   protected String owner;
   @XmlElement(
      required = true
   )
   protected String cmdLine;
   @XmlElement(
      required = true
   )
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar startTime;
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar endTime;
   protected Integer exitCode;

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public long getPid() {
      return this.pid;
   }

   public void setPid(long var1) {
      this.pid = var1;
   }

   public String getOwner() {
      return this.owner;
   }

   public void setOwner(String var1) {
      this.owner = var1;
   }

   public String getCmdLine() {
      return this.cmdLine;
   }

   public void setCmdLine(String var1) {
      this.cmdLine = var1;
   }

   public XMLGregorianCalendar getStartTime() {
      return this.startTime;
   }

   public void setStartTime(XMLGregorianCalendar var1) {
      this.startTime = var1;
   }

   public XMLGregorianCalendar getEndTime() {
      return this.endTime;
   }

   public void setEndTime(XMLGregorianCalendar var1) {
      this.endTime = var1;
   }

   public Integer getExitCode() {
      return this.exitCode;
   }

   public void setExitCode(Integer var1) {
      this.exitCode = var1;
   }
}
