package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DvsPortLeavePortgroupEvent",
   propOrder = {"portKey", "portgroupKey", "portgroupName"}
)
public class DvsPortLeavePortgroupEvent extends DvsEvent {
   @XmlElement(
      required = true
   )
   protected String portKey;
   @XmlElement(
      required = true
   )
   protected String portgroupKey;
   @XmlElement(
      required = true
   )
   protected String portgroupName;

   public String getPortKey() {
      return this.portKey;
   }

   public void setPortKey(String var1) {
      this.portKey = var1;
   }

   public String getPortgroupKey() {
      return this.portgroupKey;
   }

   public void setPortgroupKey(String var1) {
      this.portgroupKey = var1;
   }

   public String getPortgroupName() {
      return this.portgroupName;
   }

   public void setPortgroupName(String var1) {
      this.portgroupName = var1;
   }
}
