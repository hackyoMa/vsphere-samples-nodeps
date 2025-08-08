package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VAppConfigInfo",
   propOrder = {"entityConfig", "annotation", "instanceUuid", "managedBy"}
)
public class VAppConfigInfo extends VmConfigInfo {
   protected List<VAppEntityConfigInfo> entityConfig;
   @XmlElement(
      required = true
   )
   protected String annotation;
   protected String instanceUuid;
   protected ManagedByInfo managedBy;

   public List<VAppEntityConfigInfo> getEntityConfig() {
      if (this.entityConfig == null) {
         this.entityConfig = new ArrayList();
      }

      return this.entityConfig;
   }

   public String getAnnotation() {
      return this.annotation;
   }

   public void setAnnotation(String var1) {
      this.annotation = var1;
   }

   public String getInstanceUuid() {
      return this.instanceUuid;
   }

   public void setInstanceUuid(String var1) {
      this.instanceUuid = var1;
   }

   public ManagedByInfo getManagedBy() {
      return this.managedBy;
   }

   public void setManagedBy(ManagedByInfo var1) {
      this.managedBy = var1;
   }
}
