package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DatastoreSummary",
   propOrder = {"datastore", "name", "url", "capacity", "freeSpace", "uncommitted", "accessible", "multipleHostAccess", "type", "maintenanceMode"}
)
public class DatastoreSummary extends DynamicData {
   protected ManagedObjectReference datastore;
   @XmlElement(
      required = true
   )
   protected String name;
   @XmlElement(
      required = true
   )
   protected String url;
   protected long capacity;
   protected long freeSpace;
   protected Long uncommitted;
   protected boolean accessible;
   protected Boolean multipleHostAccess;
   @XmlElement(
      required = true
   )
   protected String type;
   protected String maintenanceMode;

   public ManagedObjectReference getDatastore() {
      return this.datastore;
   }

   public void setDatastore(ManagedObjectReference var1) {
      this.datastore = var1;
   }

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

   public long getCapacity() {
      return this.capacity;
   }

   public void setCapacity(long var1) {
      this.capacity = var1;
   }

   public long getFreeSpace() {
      return this.freeSpace;
   }

   public void setFreeSpace(long var1) {
      this.freeSpace = var1;
   }

   public Long getUncommitted() {
      return this.uncommitted;
   }

   public void setUncommitted(Long var1) {
      this.uncommitted = var1;
   }

   public boolean isAccessible() {
      return this.accessible;
   }

   public void setAccessible(boolean var1) {
      this.accessible = var1;
   }

   public Boolean isMultipleHostAccess() {
      return this.multipleHostAccess;
   }

   public void setMultipleHostAccess(Boolean var1) {
      this.multipleHostAccess = var1;
   }

   public String getType() {
      return this.type;
   }

   public void setType(String var1) {
      this.type = var1;
   }

   public String getMaintenanceMode() {
      return this.maintenanceMode;
   }

   public void setMaintenanceMode(String var1) {
      this.maintenanceMode = var1;
   }
}
