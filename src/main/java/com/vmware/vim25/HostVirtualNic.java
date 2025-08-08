package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostVirtualNic",
   propOrder = {"device", "key", "portgroup", "spec", "port"}
)
public class HostVirtualNic extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String device;
   @XmlElement(
      required = true
   )
   protected String key;
   @XmlElement(
      required = true
   )
   protected String portgroup;
   @XmlElement(
      required = true
   )
   protected HostVirtualNicSpec spec;
   protected String port;

   public String getDevice() {
      return this.device;
   }

   public void setDevice(String var1) {
      this.device = var1;
   }

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public String getPortgroup() {
      return this.portgroup;
   }

   public void setPortgroup(String var1) {
      this.portgroup = var1;
   }

   public HostVirtualNicSpec getSpec() {
      return this.spec;
   }

   public void setSpec(HostVirtualNicSpec var1) {
      this.spec = var1;
   }

   public String getPort() {
      return this.port;
   }

   public void setPort(String var1) {
      this.port = var1;
   }
}
