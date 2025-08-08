package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "OvfMappedOsId",
   propOrder = {"ovfId", "ovfDescription", "targetDescription"}
)
public class OvfMappedOsId extends OvfImport {
   protected int ovfId;
   @XmlElement(
      required = true
   )
   protected String ovfDescription;
   @XmlElement(
      required = true
   )
   protected String targetDescription;

   public int getOvfId() {
      return this.ovfId;
   }

   public void setOvfId(int var1) {
      this.ovfId = var1;
   }

   public String getOvfDescription() {
      return this.ovfDescription;
   }

   public void setOvfDescription(String var1) {
      this.ovfDescription = var1;
   }

   public String getTargetDescription() {
      return this.targetDescription;
   }

   public void setTargetDescription(String var1) {
      this.targetDescription = var1;
   }
}
