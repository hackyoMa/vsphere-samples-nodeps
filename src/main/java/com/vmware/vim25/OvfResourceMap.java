package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "OvfResourceMap",
   propOrder = {"source", "parent", "resourceSpec", "datastore"}
)
public class OvfResourceMap extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String source;
   protected ManagedObjectReference parent;
   protected ResourceConfigSpec resourceSpec;
   protected ManagedObjectReference datastore;

   public String getSource() {
      return this.source;
   }

   public void setSource(String var1) {
      this.source = var1;
   }

   public ManagedObjectReference getParent() {
      return this.parent;
   }

   public void setParent(ManagedObjectReference var1) {
      this.parent = var1;
   }

   public ResourceConfigSpec getResourceSpec() {
      return this.resourceSpec;
   }

   public void setResourceSpec(ResourceConfigSpec var1) {
      this.resourceSpec = var1;
   }

   public ManagedObjectReference getDatastore() {
      return this.datastore;
   }

   public void setDatastore(ManagedObjectReference var1) {
      this.datastore = var1;
   }
}
