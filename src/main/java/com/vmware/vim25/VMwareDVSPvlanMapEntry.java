package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VMwareDVSPvlanMapEntry",
   propOrder = {"primaryVlanId", "secondaryVlanId", "pvlanType"}
)
public class VMwareDVSPvlanMapEntry extends DynamicData {
   protected int primaryVlanId;
   protected int secondaryVlanId;
   @XmlElement(
      required = true
   )
   protected String pvlanType;

   public int getPrimaryVlanId() {
      return this.primaryVlanId;
   }

   public void setPrimaryVlanId(int var1) {
      this.primaryVlanId = var1;
   }

   public int getSecondaryVlanId() {
      return this.secondaryVlanId;
   }

   public void setSecondaryVlanId(int var1) {
      this.secondaryVlanId = var1;
   }

   public String getPvlanType() {
      return this.pvlanType;
   }

   public void setPvlanType(String var1) {
      this.pvlanType = var1;
   }
}
