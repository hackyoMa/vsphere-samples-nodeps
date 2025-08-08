package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DistributedVirtualSwitchPortConnection",
   propOrder = {"switchUuid", "portgroupKey", "portKey", "connectionCookie"}
)
public class DistributedVirtualSwitchPortConnection extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String switchUuid;
   protected String portgroupKey;
   protected String portKey;
   protected Integer connectionCookie;

   public String getSwitchUuid() {
      return this.switchUuid;
   }

   public void setSwitchUuid(String var1) {
      this.switchUuid = var1;
   }

   public String getPortgroupKey() {
      return this.portgroupKey;
   }

   public void setPortgroupKey(String var1) {
      this.portgroupKey = var1;
   }

   public String getPortKey() {
      return this.portKey;
   }

   public void setPortKey(String var1) {
      this.portKey = var1;
   }

   public Integer getConnectionCookie() {
      return this.connectionCookie;
   }

   public void setConnectionCookie(Integer var1) {
      this.connectionCookie = var1;
   }
}
