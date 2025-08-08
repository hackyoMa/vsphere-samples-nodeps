package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VAppCloneSpec",
   propOrder = {"location", "host", "resourceSpec", "vmFolder", "networkMapping", "property", "resourceMapping", "provisioning"}
)
public class VAppCloneSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference location;
   protected ManagedObjectReference host;
   protected ResourceConfigSpec resourceSpec;
   protected ManagedObjectReference vmFolder;
   protected List<VAppCloneSpecNetworkMappingPair> networkMapping;
   protected List<KeyValue> property;
   protected List<VAppCloneSpecResourceMap> resourceMapping;
   protected String provisioning;

   public ManagedObjectReference getLocation() {
      return this.location;
   }

   public void setLocation(ManagedObjectReference var1) {
      this.location = var1;
   }

   public ManagedObjectReference getHost() {
      return this.host;
   }

   public void setHost(ManagedObjectReference var1) {
      this.host = var1;
   }

   public ResourceConfigSpec getResourceSpec() {
      return this.resourceSpec;
   }

   public void setResourceSpec(ResourceConfigSpec var1) {
      this.resourceSpec = var1;
   }

   public ManagedObjectReference getVmFolder() {
      return this.vmFolder;
   }

   public void setVmFolder(ManagedObjectReference var1) {
      this.vmFolder = var1;
   }

   public List<VAppCloneSpecNetworkMappingPair> getNetworkMapping() {
      if (this.networkMapping == null) {
         this.networkMapping = new ArrayList();
      }

      return this.networkMapping;
   }

   public List<KeyValue> getProperty() {
      if (this.property == null) {
         this.property = new ArrayList();
      }

      return this.property;
   }

   public List<VAppCloneSpecResourceMap> getResourceMapping() {
      if (this.resourceMapping == null) {
         this.resourceMapping = new ArrayList();
      }

      return this.resourceMapping;
   }

   public String getProvisioning() {
      return this.provisioning;
   }

   public void setProvisioning(String var1) {
      this.provisioning = var1;
   }
}
