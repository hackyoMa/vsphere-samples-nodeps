package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualDeviceConnectInfo",
   propOrder = {"migrateConnect", "startConnected", "allowGuestControl", "connected", "status"}
)
public class VirtualDeviceConnectInfo extends DynamicData {
   protected String migrateConnect;
   protected boolean startConnected;
   protected boolean allowGuestControl;
   protected boolean connected;
   protected String status;

   public String getMigrateConnect() {
      return this.migrateConnect;
   }

   public void setMigrateConnect(String var1) {
      this.migrateConnect = var1;
   }

   public boolean isStartConnected() {
      return this.startConnected;
   }

   public void setStartConnected(boolean var1) {
      this.startConnected = var1;
   }

   public boolean isAllowGuestControl() {
      return this.allowGuestControl;
   }

   public void setAllowGuestControl(boolean var1) {
      this.allowGuestControl = var1;
   }

   public boolean isConnected() {
      return this.connected;
   }

   public void setConnected(boolean var1) {
      this.connected = var1;
   }

   public String getStatus() {
      return this.status;
   }

   public void setStatus(String var1) {
      this.status = var1;
   }
}
