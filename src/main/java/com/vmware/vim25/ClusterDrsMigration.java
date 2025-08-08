package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClusterDrsMigration",
   propOrder = {"key", "time", "vm", "cpuLoad", "memoryLoad", "source", "sourceCpuLoad", "sourceMemoryLoad", "destination", "destinationCpuLoad", "destinationMemoryLoad"}
)
public class ClusterDrsMigration extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String key;
   @XmlElement(
      required = true
   )
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar time;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference vm;
   protected Integer cpuLoad;
   protected Long memoryLoad;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference source;
   protected Integer sourceCpuLoad;
   protected Long sourceMemoryLoad;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference destination;
   protected Integer destinationCpuLoad;
   protected Long destinationMemoryLoad;

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public XMLGregorianCalendar getTime() {
      return this.time;
   }

   public void setTime(XMLGregorianCalendar var1) {
      this.time = var1;
   }

   public ManagedObjectReference getVm() {
      return this.vm;
   }

   public void setVm(ManagedObjectReference var1) {
      this.vm = var1;
   }

   public Integer getCpuLoad() {
      return this.cpuLoad;
   }

   public void setCpuLoad(Integer var1) {
      this.cpuLoad = var1;
   }

   public Long getMemoryLoad() {
      return this.memoryLoad;
   }

   public void setMemoryLoad(Long var1) {
      this.memoryLoad = var1;
   }

   public ManagedObjectReference getSource() {
      return this.source;
   }

   public void setSource(ManagedObjectReference var1) {
      this.source = var1;
   }

   public Integer getSourceCpuLoad() {
      return this.sourceCpuLoad;
   }

   public void setSourceCpuLoad(Integer var1) {
      this.sourceCpuLoad = var1;
   }

   public Long getSourceMemoryLoad() {
      return this.sourceMemoryLoad;
   }

   public void setSourceMemoryLoad(Long var1) {
      this.sourceMemoryLoad = var1;
   }

   public ManagedObjectReference getDestination() {
      return this.destination;
   }

   public void setDestination(ManagedObjectReference var1) {
      this.destination = var1;
   }

   public Integer getDestinationCpuLoad() {
      return this.destinationCpuLoad;
   }

   public void setDestinationCpuLoad(Integer var1) {
      this.destinationCpuLoad = var1;
   }

   public Long getDestinationMemoryLoad() {
      return this.destinationMemoryLoad;
   }

   public void setDestinationMemoryLoad(Long var1) {
      this.destinationMemoryLoad = var1;
   }
}
