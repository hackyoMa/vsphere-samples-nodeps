package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "OvfCreateImportSpecParams",
   propOrder = {"entityName", "hostSystem", "networkMapping", "ipAllocationPolicy", "ipProtocol", "propertyMapping", "resourceMapping", "diskProvisioning", "instantiationOst"}
)
public class OvfCreateImportSpecParams extends OvfManagerCommonParams {
   @XmlElement(
      required = true
   )
   protected String entityName;
   protected ManagedObjectReference hostSystem;
   protected List<OvfNetworkMapping> networkMapping;
   protected String ipAllocationPolicy;
   protected String ipProtocol;
   protected List<KeyValue> propertyMapping;
   protected List<OvfResourceMap> resourceMapping;
   protected String diskProvisioning;
   protected OvfConsumerOstNode instantiationOst;

   public String getEntityName() {
      return this.entityName;
   }

   public void setEntityName(String var1) {
      this.entityName = var1;
   }

   public ManagedObjectReference getHostSystem() {
      return this.hostSystem;
   }

   public void setHostSystem(ManagedObjectReference var1) {
      this.hostSystem = var1;
   }

   public List<OvfNetworkMapping> getNetworkMapping() {
      if (this.networkMapping == null) {
         this.networkMapping = new ArrayList();
      }

      return this.networkMapping;
   }

   public String getIpAllocationPolicy() {
      return this.ipAllocationPolicy;
   }

   public void setIpAllocationPolicy(String var1) {
      this.ipAllocationPolicy = var1;
   }

   public String getIpProtocol() {
      return this.ipProtocol;
   }

   public void setIpProtocol(String var1) {
      this.ipProtocol = var1;
   }

   public List<KeyValue> getPropertyMapping() {
      if (this.propertyMapping == null) {
         this.propertyMapping = new ArrayList();
      }

      return this.propertyMapping;
   }

   public List<OvfResourceMap> getResourceMapping() {
      if (this.resourceMapping == null) {
         this.resourceMapping = new ArrayList();
      }

      return this.resourceMapping;
   }

   public String getDiskProvisioning() {
      return this.diskProvisioning;
   }

   public void setDiskProvisioning(String var1) {
      this.diskProvisioning = var1;
   }

   public OvfConsumerOstNode getInstantiationOst() {
      return this.instantiationOst;
   }

   public void setInstantiationOst(OvfConsumerOstNode var1) {
      this.instantiationOst = var1;
   }
}
