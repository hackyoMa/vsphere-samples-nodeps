package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ReconnectHostRequestType",
   propOrder = {"_this", "cnxSpec", "reconnectSpec"}
)
public class ReconnectHostRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   protected HostConnectSpec cnxSpec;
   protected HostSystemReconnectSpec reconnectSpec;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public HostConnectSpec getCnxSpec() {
      return this.cnxSpec;
   }

   public void setCnxSpec(HostConnectSpec var1) {
      this.cnxSpec = var1;
   }

   public HostSystemReconnectSpec getReconnectSpec() {
      return this.reconnectSpec;
   }

   public void setReconnectSpec(HostSystemReconnectSpec var1) {
      this.reconnectSpec = var1;
   }
}
