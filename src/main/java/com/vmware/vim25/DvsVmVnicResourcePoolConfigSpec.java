package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DvsVmVnicResourcePoolConfigSpec",
   propOrder = {"operation", "key", "configVersion", "allocationInfo", "name", "description"}
)
public class DvsVmVnicResourcePoolConfigSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String operation;
   protected String key;
   protected String configVersion;
   protected DvsVmVnicResourceAllocation allocationInfo;
   protected String name;
   protected String description;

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

   public String getConfigVersion() {
      return this.configVersion;
   }

   public void setConfigVersion(String var1) {
      this.configVersion = var1;
   }

   public DvsVmVnicResourceAllocation getAllocationInfo() {
      return this.allocationInfo;
   }

   public void setAllocationInfo(DvsVmVnicResourceAllocation var1) {
      this.allocationInfo = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public String getDescription() {
      return this.description;
   }

   public void setDescription(String var1) {
      this.description = var1;
   }
}
