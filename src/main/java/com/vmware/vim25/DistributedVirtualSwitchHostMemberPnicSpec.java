package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DistributedVirtualSwitchHostMemberPnicSpec",
   propOrder = {"pnicDevice", "uplinkPortKey", "uplinkPortgroupKey", "connectionCookie"}
)
public class DistributedVirtualSwitchHostMemberPnicSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String pnicDevice;
   protected String uplinkPortKey;
   protected String uplinkPortgroupKey;
   protected Integer connectionCookie;

   public String getPnicDevice() {
      return this.pnicDevice;
   }

   public void setPnicDevice(String var1) {
      this.pnicDevice = var1;
   }

   public String getUplinkPortKey() {
      return this.uplinkPortKey;
   }

   public void setUplinkPortKey(String var1) {
      this.uplinkPortKey = var1;
   }

   public String getUplinkPortgroupKey() {
      return this.uplinkPortgroupKey;
   }

   public void setUplinkPortgroupKey(String var1) {
      this.uplinkPortgroupKey = var1;
   }

   public Integer getConnectionCookie() {
      return this.connectionCookie;
   }

   public void setConnectionCookie(Integer var1) {
      this.connectionCookie = var1;
   }
}
