package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostMultipathInfoLogicalUnit",
   propOrder = {"key", "id", "lun", "path", "policy", "storageArrayTypePolicy"}
)
public class HostMultipathInfoLogicalUnit extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String key;
   @XmlElement(
      required = true
   )
   protected String id;
   @XmlElement(
      required = true
   )
   protected String lun;
   @XmlElement(
      required = true
   )
   protected List<HostMultipathInfoPath> path;
   @XmlElement(
      required = true
   )
   protected HostMultipathInfoLogicalUnitPolicy policy;
   protected HostMultipathInfoLogicalUnitStorageArrayTypePolicy storageArrayTypePolicy;

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public String getId() {
      return this.id;
   }

   public void setId(String var1) {
      this.id = var1;
   }

   public String getLun() {
      return this.lun;
   }

   public void setLun(String var1) {
      this.lun = var1;
   }

   public List<HostMultipathInfoPath> getPath() {
      if (this.path == null) {
         this.path = new ArrayList();
      }

      return this.path;
   }

   public HostMultipathInfoLogicalUnitPolicy getPolicy() {
      return this.policy;
   }

   public void setPolicy(HostMultipathInfoLogicalUnitPolicy var1) {
      this.policy = var1;
   }

   public HostMultipathInfoLogicalUnitStorageArrayTypePolicy getStorageArrayTypePolicy() {
      return this.storageArrayTypePolicy;
   }

   public void setStorageArrayTypePolicy(HostMultipathInfoLogicalUnitStorageArrayTypePolicy var1) {
      this.storageArrayTypePolicy = var1;
   }
}
