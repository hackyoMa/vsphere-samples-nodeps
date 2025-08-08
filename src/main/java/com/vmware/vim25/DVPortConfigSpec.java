package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DVPortConfigSpec",
   propOrder = {"operation", "key", "name", "scope", "description", "setting", "configVersion"}
)
public class DVPortConfigSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String operation;
   protected String key;
   protected String name;
   protected List<ManagedObjectReference> scope;
   protected String description;
   protected DVPortSetting setting;
   protected String configVersion;

   public String getOperation() {
      return this.operation;
   }

   public void setOperation(String var1) {
      this.operation = var1;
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

   public List<ManagedObjectReference> getScope() {
      if (this.scope == null) {
         this.scope = new ArrayList();
      }

      return this.scope;
   }

   public String getDescription() {
      return this.description;
   }

   public void setDescription(String var1) {
      this.description = var1;
   }

   public DVPortSetting getSetting() {
      return this.setting;
   }

   public void setSetting(DVPortSetting var1) {
      this.setting = var1;
   }

   public String getConfigVersion() {
      return this.configVersion;
   }

   public void setConfigVersion(String var1) {
      this.configVersion = var1;
   }
}
