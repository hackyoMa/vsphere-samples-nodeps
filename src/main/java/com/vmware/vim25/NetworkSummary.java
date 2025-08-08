package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "NetworkSummary",
   propOrder = {"network", "name", "accessible", "ipPoolName", "ipPoolId"}
)
@XmlSeeAlso({OpaqueNetworkSummary.class})
public class NetworkSummary extends DynamicData {
   protected ManagedObjectReference network;
   @XmlElement(
      required = true
   )
   protected String name;
   protected boolean accessible;
   protected String ipPoolName;
   protected Integer ipPoolId;

   public ManagedObjectReference getNetwork() {
      return this.network;
   }

   public void setNetwork(ManagedObjectReference var1) {
      this.network = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public boolean isAccessible() {
      return this.accessible;
   }

   public void setAccessible(boolean var1) {
      this.accessible = var1;
   }

   public String getIpPoolName() {
      return this.ipPoolName;
   }

   public void setIpPoolName(String var1) {
      this.ipPoolName = var1;
   }

   public Integer getIpPoolId() {
      return this.ipPoolId;
   }

   public void setIpPoolId(Integer var1) {
      this.ipPoolId = var1;
   }
}
