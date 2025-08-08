package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VMwareDVSPvlanConfigSpec",
   propOrder = {"pvlanEntry", "operation"}
)
public class VMwareDVSPvlanConfigSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected VMwareDVSPvlanMapEntry pvlanEntry;
   @XmlElement(
      required = true
   )
   protected String operation;

   public VMwareDVSPvlanMapEntry getPvlanEntry() {
      return this.pvlanEntry;
   }

   public void setPvlanEntry(VMwareDVSPvlanMapEntry var1) {
      this.pvlanEntry = var1;
   }

   public String getOperation() {
      return this.operation;
   }

   public void setOperation(String var1) {
      this.operation = var1;
   }
}
