package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DistributedVirtualSwitchPortConnectee",
   propOrder = {"connectedEntity", "nicKey", "type", "addressHint"}
)
public class DistributedVirtualSwitchPortConnectee extends DynamicData {
   protected ManagedObjectReference connectedEntity;
   protected String nicKey;
   protected String type;
   protected String addressHint;

   public ManagedObjectReference getConnectedEntity() {
      return this.connectedEntity;
   }

   public void setConnectedEntity(ManagedObjectReference var1) {
      this.connectedEntity = var1;
   }

   public String getNicKey() {
      return this.nicKey;
   }

   public void setNicKey(String var1) {
      this.nicKey = var1;
   }

   public String getType() {
      return this.type;
   }

   public void setType(String var1) {
      this.type = var1;
   }

   public String getAddressHint() {
      return this.addressHint;
   }

   public void setAddressHint(String var1) {
      this.addressHint = var1;
   }
}
