package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VspanPortMoveFault",
   propOrder = {"srcPortgroupName", "destPortgroupName", "portKey"}
)
public class VspanPortMoveFault extends DvsFault {
   @XmlElement(
      required = true
   )
   protected String srcPortgroupName;
   @XmlElement(
      required = true
   )
   protected String destPortgroupName;
   @XmlElement(
      required = true
   )
   protected String portKey;

   public String getSrcPortgroupName() {
      return this.srcPortgroupName;
   }

   public void setSrcPortgroupName(String var1) {
      this.srcPortgroupName = var1;
   }

   public String getDestPortgroupName() {
      return this.destPortgroupName;
   }

   public void setDestPortgroupName(String var1) {
      this.destPortgroupName = var1;
   }

   public String getPortKey() {
      return this.portKey;
   }

   public void setPortKey(String var1) {
      this.portKey = var1;
   }
}
