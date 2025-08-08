package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostVirtualNicConfig",
   propOrder = {"changeOperation", "device", "portgroup", "spec"}
)
public class HostVirtualNicConfig extends DynamicData {
   protected String changeOperation;
   protected String device;
   @XmlElement(
      required = true
   )
   protected String portgroup;
   protected HostVirtualNicSpec spec;

   public String getChangeOperation() {
      return this.changeOperation;
   }

   public void setChangeOperation(String var1) {
      this.changeOperation = var1;
   }

   public String getDevice() {
      return this.device;
   }

   public void setDevice(String var1) {
      this.device = var1;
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
}
