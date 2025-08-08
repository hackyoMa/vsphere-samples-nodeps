package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostPortGroup",
   propOrder = {"key", "port", "vswitch", "computedPolicy", "spec"}
)
public class HostPortGroup extends DynamicData {
   protected String key;
   protected List<HostPortGroupPort> port;
   protected String vswitch;
   @XmlElement(
      required = true
   )
   protected HostNetworkPolicy computedPolicy;
   @XmlElement(
      required = true
   )
   protected HostPortGroupSpec spec;

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public List<HostPortGroupPort> getPort() {
      if (this.port == null) {
         this.port = new ArrayList();
      }

      return this.port;
   }

   public String getVswitch() {
      return this.vswitch;
   }

   public void setVswitch(String var1) {
      this.vswitch = var1;
   }

   public HostNetworkPolicy getComputedPolicy() {
      return this.computedPolicy;
   }

   public void setComputedPolicy(HostNetworkPolicy var1) {
      this.computedPolicy = var1;
   }

   public HostPortGroupSpec getSpec() {
      return this.spec;
   }

   public void setSpec(HostPortGroupSpec var1) {
      this.spec = var1;
   }
}
