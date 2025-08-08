package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostDnsConfigSpec",
   propOrder = {"virtualNicConnection", "virtualNicConnectionV6"}
)
public class HostDnsConfigSpec extends HostDnsConfig {
   protected HostVirtualNicConnection virtualNicConnection;
   protected HostVirtualNicConnection virtualNicConnectionV6;

   public HostVirtualNicConnection getVirtualNicConnection() {
      return this.virtualNicConnection;
   }

   public void setVirtualNicConnection(HostVirtualNicConnection var1) {
      this.virtualNicConnection = var1;
   }

   public HostVirtualNicConnection getVirtualNicConnectionV6() {
      return this.virtualNicConnectionV6;
   }

   public void setVirtualNicConnectionV6(HostVirtualNicConnection var1) {
      this.virtualNicConnectionV6 = var1;
   }
}
