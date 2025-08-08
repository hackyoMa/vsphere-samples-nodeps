package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "EntityBackupConfig",
   propOrder = {"entityType", "configBlob", "key", "name", "container", "configVersion"}
)
public class EntityBackupConfig extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String entityType;
   @XmlElement(
      required = true
   )
   protected byte[] configBlob;
   protected String key;
   protected String name;
   protected ManagedObjectReference container;
   protected String configVersion;

   public String getEntityType() {
      return this.entityType;
   }

   public void setEntityType(String var1) {
      this.entityType = var1;
   }

   public byte[] getConfigBlob() {
      return this.configBlob;
   }

   public void setConfigBlob(byte[] var1) {
      this.configBlob = var1;
   }

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public ManagedObjectReference getContainer() {
      return this.container;
   }

   public void setContainer(ManagedObjectReference var1) {
      this.container = var1;
   }

   public String getConfigVersion() {
      return this.configVersion;
   }

   public void setConfigVersion(String var1) {
      this.configVersion = var1;
   }
}
