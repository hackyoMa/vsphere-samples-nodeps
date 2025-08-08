package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostConfigSummary",
   propOrder = {"name", "port", "sslThumbprint", "product", "vmotionEnabled", "faultToleranceEnabled", "featureVersion", "agentVmDatastore", "agentVmNetwork"}
)
public class HostConfigSummary extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String name;
   protected int port;
   protected String sslThumbprint;
   protected AboutInfo product;
   protected boolean vmotionEnabled;
   protected Boolean faultToleranceEnabled;
   protected List<HostFeatureVersionInfo> featureVersion;
   protected ManagedObjectReference agentVmDatastore;
   protected ManagedObjectReference agentVmNetwork;

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public int getPort() {
      return this.port;
   }

   public void setPort(int var1) {
      this.port = var1;
   }

   public String getSslThumbprint() {
      return this.sslThumbprint;
   }

   public void setSslThumbprint(String var1) {
      this.sslThumbprint = var1;
   }

   public AboutInfo getProduct() {
      return this.product;
   }

   public void setProduct(AboutInfo var1) {
      this.product = var1;
   }

   public boolean isVmotionEnabled() {
      return this.vmotionEnabled;
   }

   public void setVmotionEnabled(boolean var1) {
      this.vmotionEnabled = var1;
   }

   public Boolean isFaultToleranceEnabled() {
      return this.faultToleranceEnabled;
   }

   public void setFaultToleranceEnabled(Boolean var1) {
      this.faultToleranceEnabled = var1;
   }

   public List<HostFeatureVersionInfo> getFeatureVersion() {
      if (this.featureVersion == null) {
         this.featureVersion = new ArrayList();
      }

      return this.featureVersion;
   }

   public ManagedObjectReference getAgentVmDatastore() {
      return this.agentVmDatastore;
   }

   public void setAgentVmDatastore(ManagedObjectReference var1) {
      this.agentVmDatastore = var1;
   }

   public ManagedObjectReference getAgentVmNetwork() {
      return this.agentVmNetwork;
   }

   public void setAgentVmNetwork(ManagedObjectReference var1) {
      this.agentVmNetwork = var1;
   }
}
