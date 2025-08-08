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
   name = "DatastoreInfo",
   propOrder = {"name", "url", "freeSpace", "maxFileSize", "maxVirtualDiskCapacity", "maxMemoryFileSize", "timestamp", "containerId"}
)
@XmlSeeAlso({PMemDatastoreInfo.class, VmfsDatastoreInfo.class, VvolDatastoreInfo.class, LocalDatastoreInfo.class, NasDatastoreInfo.class})
public class DatastoreInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String name;
   @XmlElement(
      required = true
   )
   protected String url;
   protected long freeSpace;
   protected long maxFileSize;
   protected Long maxVirtualDiskCapacity;
   protected Long maxMemoryFileSize;
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar timestamp;
   protected String containerId;

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public String getUrl() {
      return this.url;
   }

   public void setUrl(String var1) {
      this.url = var1;
   }

   public long getFreeSpace() {
      return this.freeSpace;
   }

   public void setFreeSpace(long var1) {
      this.freeSpace = var1;
   }

   public long getMaxFileSize() {
      return this.maxFileSize;
   }

   public void setMaxFileSize(long var1) {
      this.maxFileSize = var1;
   }

   public Long getMaxVirtualDiskCapacity() {
      return this.maxVirtualDiskCapacity;
   }

   public void setMaxVirtualDiskCapacity(Long var1) {
      this.maxVirtualDiskCapacity = var1;
   }

   public Long getMaxMemoryFileSize() {
      return this.maxMemoryFileSize;
   }

   public void setMaxMemoryFileSize(Long var1) {
      this.maxMemoryFileSize = var1;
   }

   public XMLGregorianCalendar getTimestamp() {
      return this.timestamp;
   }

   public void setTimestamp(XMLGregorianCalendar var1) {
      this.timestamp = var1;
   }

   public String getContainerId() {
      return this.containerId;
   }

   public void setContainerId(String var1) {
      this.containerId = var1;
   }
}
