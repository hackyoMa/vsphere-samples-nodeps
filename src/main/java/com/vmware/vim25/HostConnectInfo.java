package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostConnectInfo",
   propOrder = {"serverIp", "inDasCluster", "host", "vm", "vimAccountNameRequired", "clusterSupported", "network", "datastore", "license", "capability"}
)
public class HostConnectInfo extends DynamicData {
   protected String serverIp;
   protected Boolean inDasCluster;
   @XmlElement(
      required = true
   )
   protected HostListSummary host;
   protected List<VirtualMachineSummary> vm;
   protected Boolean vimAccountNameRequired;
   protected Boolean clusterSupported;
   protected List<HostConnectInfoNetworkInfo> network;
   protected List<HostDatastoreConnectInfo> datastore;
   protected HostLicenseConnectInfo license;
   protected HostCapability capability;

   public String getServerIp() {
      return this.serverIp;
   }

   public void setServerIp(String var1) {
      this.serverIp = var1;
   }

   public Boolean isInDasCluster() {
      return this.inDasCluster;
   }

   public void setInDasCluster(Boolean var1) {
      this.inDasCluster = var1;
   }

   public HostListSummary getHost() {
      return this.host;
   }

   public void setHost(HostListSummary var1) {
      this.host = var1;
   }

   public List<VirtualMachineSummary> getVm() {
      if (this.vm == null) {
         this.vm = new ArrayList();
      }

      return this.vm;
   }

   public Boolean isVimAccountNameRequired() {
      return this.vimAccountNameRequired;
   }

   public void setVimAccountNameRequired(Boolean var1) {
      this.vimAccountNameRequired = var1;
   }

   public Boolean isClusterSupported() {
      return this.clusterSupported;
   }

   public void setClusterSupported(Boolean var1) {
      this.clusterSupported = var1;
   }

   public List<HostConnectInfoNetworkInfo> getNetwork() {
      if (this.network == null) {
         this.network = new ArrayList();
      }

      return this.network;
   }

   public List<HostDatastoreConnectInfo> getDatastore() {
      if (this.datastore == null) {
         this.datastore = new ArrayList();
      }

      return this.datastore;
   }

   public HostLicenseConnectInfo getLicense() {
      return this.license;
   }

   public void setLicense(HostLicenseConnectInfo var1) {
      this.license = var1;
   }

   public HostCapability getCapability() {
      return this.capability;
   }

   public void setCapability(HostCapability var1) {
      this.capability = var1;
   }
}
