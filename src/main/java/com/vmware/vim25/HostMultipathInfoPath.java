package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostMultipathInfoPath",
   propOrder = {"key", "name", "pathState", "state", "isWorkingPath", "adapter", "lun", "transport"}
)
public class HostMultipathInfoPath extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String key;
   @XmlElement(
      required = true
   )
   protected String name;
   @XmlElement(
      required = true
   )
   protected String pathState;
   protected String state;
   protected Boolean isWorkingPath;
   @XmlElement(
      required = true
   )
   protected String adapter;
   @XmlElement(
      required = true
   )
   protected String lun;
   protected HostTargetTransport transport;

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public String getPathState() {
      return this.pathState;
   }

   public void setPathState(String var1) {
      this.pathState = var1;
   }

   public String getState() {
      return this.state;
   }

   public void setState(String var1) {
      this.state = var1;
   }

   public Boolean isIsWorkingPath() {
      return this.isWorkingPath;
   }

   public void setIsWorkingPath(Boolean var1) {
      this.isWorkingPath = var1;
   }

   public String getAdapter() {
      return this.adapter;
   }

   public void setAdapter(String var1) {
      this.adapter = var1;
   }

   public String getLun() {
      return this.lun;
   }

   public void setLun(String var1) {
      this.lun = var1;
   }

   public HostTargetTransport getTransport() {
      return this.transport;
   }

   public void setTransport(HostTargetTransport var1) {
      this.transport = var1;
   }
}
