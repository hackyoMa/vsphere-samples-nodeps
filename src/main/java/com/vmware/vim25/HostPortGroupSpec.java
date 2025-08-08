package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostPortGroupSpec",
   propOrder = {"name", "vlanId", "vswitchName", "policy"}
)
public class HostPortGroupSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String name;
   protected int vlanId;
   @XmlElement(
      required = true
   )
   protected String vswitchName;
   @XmlElement(
      required = true
   )
   protected HostNetworkPolicy policy;

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public int getVlanId() {
      return this.vlanId;
   }

   public void setVlanId(int var1) {
      this.vlanId = var1;
   }

   public String getVswitchName() {
      return this.vswitchName;
   }

   public void setVswitchName(String var1) {
      this.vswitchName = var1;
   }

   public HostNetworkPolicy getPolicy() {
      return this.policy;
   }

   public void setPolicy(HostNetworkPolicy var1) {
      this.policy = var1;
   }
}
