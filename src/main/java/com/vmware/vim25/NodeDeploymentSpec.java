package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "NodeDeploymentSpec",
   propOrder = {"esxHost", "datastore", "publicNetworkPortGroup", "clusterNetworkPortGroup", "folder", "resourcePool", "managementVc", "nodeName", "ipSettings"}
)
@XmlSeeAlso({PassiveNodeDeploymentSpec.class})
public class NodeDeploymentSpec extends DynamicData {
   protected ManagedObjectReference esxHost;
   protected ManagedObjectReference datastore;
   protected ManagedObjectReference publicNetworkPortGroup;
   protected ManagedObjectReference clusterNetworkPortGroup;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference folder;
   protected ManagedObjectReference resourcePool;
   protected ServiceLocator managementVc;
   @XmlElement(
      required = true
   )
   protected String nodeName;
   @XmlElement(
      required = true
   )
   protected CustomizationIPSettings ipSettings;

   public ManagedObjectReference getEsxHost() {
      return this.esxHost;
   }

   public void setEsxHost(ManagedObjectReference var1) {
      this.esxHost = var1;
   }

   public ManagedObjectReference getDatastore() {
      return this.datastore;
   }

   public void setDatastore(ManagedObjectReference var1) {
      this.datastore = var1;
   }

   public ManagedObjectReference getPublicNetworkPortGroup() {
      return this.publicNetworkPortGroup;
   }

   public void setPublicNetworkPortGroup(ManagedObjectReference var1) {
      this.publicNetworkPortGroup = var1;
   }

   public ManagedObjectReference getClusterNetworkPortGroup() {
      return this.clusterNetworkPortGroup;
   }

   public void setClusterNetworkPortGroup(ManagedObjectReference var1) {
      this.clusterNetworkPortGroup = var1;
   }

   public ManagedObjectReference getFolder() {
      return this.folder;
   }

   public void setFolder(ManagedObjectReference var1) {
      this.folder = var1;
   }

   public ManagedObjectReference getResourcePool() {
      return this.resourcePool;
   }

   public void setResourcePool(ManagedObjectReference var1) {
      this.resourcePool = var1;
   }

   public ServiceLocator getManagementVc() {
      return this.managementVc;
   }

   public void setManagementVc(ServiceLocator var1) {
      this.managementVc = var1;
   }

   public String getNodeName() {
      return this.nodeName;
   }

   public void setNodeName(String var1) {
      this.nodeName = var1;
   }

   public CustomizationIPSettings getIpSettings() {
      return this.ipSettings;
   }

   public void setIpSettings(CustomizationIPSettings var1) {
      this.ipSettings = var1;
   }
}
