package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ResourceConfigSpec",
   propOrder = {"entity", "changeVersion", "lastModified", "cpuAllocation", "memoryAllocation"}
)
public class ResourceConfigSpec extends DynamicData {
   protected ManagedObjectReference entity;
   protected String changeVersion;
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar lastModified;
   @XmlElement(
      required = true
   )
   protected ResourceAllocationInfo cpuAllocation;
   @XmlElement(
      required = true
   )
   protected ResourceAllocationInfo memoryAllocation;

   public ManagedObjectReference getEntity() {
      return this.entity;
   }

   public void setEntity(ManagedObjectReference var1) {
      this.entity = var1;
   }

   public String getChangeVersion() {
      return this.changeVersion;
   }

   public void setChangeVersion(String var1) {
      this.changeVersion = var1;
   }

   public XMLGregorianCalendar getLastModified() {
      return this.lastModified;
   }

   public void setLastModified(XMLGregorianCalendar var1) {
      this.lastModified = var1;
   }

   public ResourceAllocationInfo getCpuAllocation() {
      return this.cpuAllocation;
   }

   public void setCpuAllocation(ResourceAllocationInfo var1) {
      this.cpuAllocation = var1;
   }

   public ResourceAllocationInfo getMemoryAllocation() {
      return this.memoryAllocation;
   }

   public void setMemoryAllocation(ResourceAllocationInfo var1) {
      this.memoryAllocation = var1;
   }
}
