package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VAppCloneSpecResourceMap",
   propOrder = {"source", "parent", "resourceSpec", "location"}
)
public class VAppCloneSpecResourceMap extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference source;
   protected ManagedObjectReference parent;
   protected ResourceConfigSpec resourceSpec;
   protected ManagedObjectReference location;

   public ManagedObjectReference getSource() {
      return this.source;
   }

   public void setSource(ManagedObjectReference var1) {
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

   public ManagedObjectReference getLocation() {
      return this.location;
   }

   public void setLocation(ManagedObjectReference var1) {
      this.location = var1;
   }
}
