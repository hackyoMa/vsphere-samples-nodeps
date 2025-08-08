package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostMountInfo",
   propOrder = {"path", "accessMode", "mounted", "accessible", "inaccessibleReason"}
)
public class HostMountInfo extends DynamicData {
   protected String path;
   @XmlElement(
      required = true
   )
   protected String accessMode;
   protected Boolean mounted;
   protected Boolean accessible;
   protected String inaccessibleReason;

   public String getPath() {
      return this.path;
   }

   public void setPath(String var1) {
      this.path = var1;
   }

   public String getAccessMode() {
      return this.accessMode;
   }

   public void setAccessMode(String var1) {
      this.accessMode = var1;
   }

   public Boolean isMounted() {
      return this.mounted;
   }

   public void setMounted(Boolean var1) {
      this.mounted = var1;
   }

   public Boolean isAccessible() {
      return this.accessible;
   }

   public void setAccessible(Boolean var1) {
      this.accessible = var1;
   }

   public String getInaccessibleReason() {
      return this.inaccessibleReason;
   }

   public void setInaccessibleReason(String var1) {
      this.inaccessibleReason = var1;
   }
}
