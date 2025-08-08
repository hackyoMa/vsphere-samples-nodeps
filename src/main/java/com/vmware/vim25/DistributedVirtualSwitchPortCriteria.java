package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DistributedVirtualSwitchPortCriteria",
   propOrder = {"connected", "active", "uplinkPort", "scope", "portgroupKey", "inside", "portKey", "host"}
)
public class DistributedVirtualSwitchPortCriteria extends DynamicData {
   protected Boolean connected;
   protected Boolean active;
   protected Boolean uplinkPort;
   protected ManagedObjectReference scope;
   protected List<String> portgroupKey;
   protected Boolean inside;
   protected List<String> portKey;
   protected List<ManagedObjectReference> host;

   public Boolean isConnected() {
      return this.connected;
   }

   public void setConnected(Boolean var1) {
      this.connected = var1;
   }

   public Boolean isActive() {
      return this.active;
   }

   public void setActive(Boolean var1) {
      this.active = var1;
   }

   public Boolean isUplinkPort() {
      return this.uplinkPort;
   }

   public void setUplinkPort(Boolean var1) {
      this.uplinkPort = var1;
   }

   public ManagedObjectReference getScope() {
      return this.scope;
   }

   public void setScope(ManagedObjectReference var1) {
      this.scope = var1;
   }

   public List<String> getPortgroupKey() {
      if (this.portgroupKey == null) {
         this.portgroupKey = new ArrayList();
      }

      return this.portgroupKey;
   }

   public Boolean isInside() {
      return this.inside;
   }

   public void setInside(Boolean var1) {
      this.inside = var1;
   }

   public List<String> getPortKey() {
      if (this.portKey == null) {
         this.portKey = new ArrayList();
      }

      return this.portKey;
   }

   public List<ManagedObjectReference> getHost() {
      if (this.host == null) {
         this.host = new ArrayList();
      }

      return this.host;
   }
}
