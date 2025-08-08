package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ServiceConsolePortGroupProfile",
   propOrder = {"ipConfig"}
)
public class ServiceConsolePortGroupProfile extends PortGroupProfile {
   @XmlElement(
      required = true
   )
   protected IpAddressProfile ipConfig;

   public IpAddressProfile getIpConfig() {
      return this.ipConfig;
   }

   public void setIpConfig(IpAddressProfile var1) {
      this.ipConfig = var1;
   }
}
