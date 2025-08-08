package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostProtocolEndpoint",
   propOrder = {"peType", "type", "uuid", "hostKey", "storageArray", "nfsServer", "nfsDir", "nfsServerScope", "nfsServerMajor", "nfsServerAuthType", "nfsServerUser", "deviceId"}
)
public class HostProtocolEndpoint extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String peType;
   protected String type;
   @XmlElement(
      required = true
   )
   protected String uuid;
   protected List<ManagedObjectReference> hostKey;
   protected String storageArray;
   protected String nfsServer;
   protected String nfsDir;
   protected String nfsServerScope;
   protected String nfsServerMajor;
   protected String nfsServerAuthType;
   protected String nfsServerUser;
   protected String deviceId;

   public String getPeType() {
      return this.peType;
   }

   public void setPeType(String var1) {
      this.peType = var1;
   }

   public String getType() {
      return this.type;
   }

   public void setType(String var1) {
      this.type = var1;
   }

   public String getUuid() {
      return this.uuid;
   }

   public void setUuid(String var1) {
      this.uuid = var1;
   }

   public List<ManagedObjectReference> getHostKey() {
      if (this.hostKey == null) {
         this.hostKey = new ArrayList();
      }

      return this.hostKey;
   }

   public String getStorageArray() {
      return this.storageArray;
   }

   public void setStorageArray(String var1) {
      this.storageArray = var1;
   }

   public String getNfsServer() {
      return this.nfsServer;
   }

   public void setNfsServer(String var1) {
      this.nfsServer = var1;
   }

   public String getNfsDir() {
      return this.nfsDir;
   }

   public void setNfsDir(String var1) {
      this.nfsDir = var1;
   }

   public String getNfsServerScope() {
      return this.nfsServerScope;
   }

   public void setNfsServerScope(String var1) {
      this.nfsServerScope = var1;
   }

   public String getNfsServerMajor() {
      return this.nfsServerMajor;
   }

   public void setNfsServerMajor(String var1) {
      this.nfsServerMajor = var1;
   }

   public String getNfsServerAuthType() {
      return this.nfsServerAuthType;
   }

   public void setNfsServerAuthType(String var1) {
      this.nfsServerAuthType = var1;
   }

   public String getNfsServerUser() {
      return this.nfsServerUser;
   }

   public void setNfsServerUser(String var1) {
      this.nfsServerUser = var1;
   }

   public String getDeviceId() {
      return this.deviceId;
   }

   public void setDeviceId(String var1) {
      this.deviceId = var1;
   }
}
