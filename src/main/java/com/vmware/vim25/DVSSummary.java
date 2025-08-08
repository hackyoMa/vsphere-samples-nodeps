package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DVSSummary",
   propOrder = {"name", "uuid", "numPorts", "productInfo", "hostMember", "vm", "host", "portgroupName", "description", "contact", "numHosts"}
)
public class DVSSummary extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String name;
   @XmlElement(
      required = true
   )
   protected String uuid;
   protected int numPorts;
   protected DistributedVirtualSwitchProductSpec productInfo;
   protected List<ManagedObjectReference> hostMember;
   protected List<ManagedObjectReference> vm;
   protected List<ManagedObjectReference> host;
   protected List<String> portgroupName;
   protected String description;
   protected DVSContactInfo contact;
   protected Integer numHosts;

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public String getUuid() {
      return this.uuid;
   }

   public void setUuid(String var1) {
      this.uuid = var1;
   }

   public int getNumPorts() {
      return this.numPorts;
   }

   public void setNumPorts(int var1) {
      this.numPorts = var1;
   }

   public DistributedVirtualSwitchProductSpec getProductInfo() {
      return this.productInfo;
   }

   public void setProductInfo(DistributedVirtualSwitchProductSpec var1) {
      this.productInfo = var1;
   }

   public List<ManagedObjectReference> getHostMember() {
      if (this.hostMember == null) {
         this.hostMember = new ArrayList();
      }

      return this.hostMember;
   }

   public List<ManagedObjectReference> getVm() {
      if (this.vm == null) {
         this.vm = new ArrayList();
      }

      return this.vm;
   }

   public List<ManagedObjectReference> getHost() {
      if (this.host == null) {
         this.host = new ArrayList();
      }

      return this.host;
   }

   public List<String> getPortgroupName() {
      if (this.portgroupName == null) {
         this.portgroupName = new ArrayList();
      }

      return this.portgroupName;
   }

   public String getDescription() {
      return this.description;
   }

   public void setDescription(String var1) {
      this.description = var1;
   }

   public DVSContactInfo getContact() {
      return this.contact;
   }

   public void setContact(DVSContactInfo var1) {
      this.contact = var1;
   }

   public Integer getNumHosts() {
      return this.numHosts;
   }

   public void setNumHosts(Integer var1) {
      this.numHosts = var1;
   }
}
