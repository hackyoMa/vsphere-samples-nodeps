package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineConfigOptionDescriptor",
   propOrder = {"key", "description", "host", "createSupported", "defaultConfigOption", "runSupported", "upgradeSupported"}
)
public class VirtualMachineConfigOptionDescriptor extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String key;
   protected String description;
   protected List<ManagedObjectReference> host;
   protected Boolean createSupported;
   protected Boolean defaultConfigOption;
   protected Boolean runSupported;
   protected Boolean upgradeSupported;

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public String getDescription() {
      return this.description;
   }

   public void setDescription(String var1) {
      this.description = var1;
   }

   public List<ManagedObjectReference> getHost() {
      if (this.host == null) {
         this.host = new ArrayList();
      }

      return this.host;
   }

   public Boolean isCreateSupported() {
      return this.createSupported;
   }

   public void setCreateSupported(Boolean var1) {
      this.createSupported = var1;
   }

   public Boolean isDefaultConfigOption() {
      return this.defaultConfigOption;
   }

   public void setDefaultConfigOption(Boolean var1) {
      this.defaultConfigOption = var1;
   }

   public Boolean isRunSupported() {
      return this.runSupported;
   }

   public void setRunSupported(Boolean var1) {
      this.runSupported = var1;
   }

   public Boolean isUpgradeSupported() {
      return this.upgradeSupported;
   }

   public void setUpgradeSupported(Boolean var1) {
      this.upgradeSupported = var1;
   }
}
