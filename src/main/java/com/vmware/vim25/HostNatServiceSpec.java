package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostNatServiceSpec",
   propOrder = {"virtualSwitch", "activeFtp", "allowAnyOui", "configPort", "ipGatewayAddress", "udpTimeout", "portForward", "nameService"}
)
public class HostNatServiceSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String virtualSwitch;
   protected boolean activeFtp;
   protected boolean allowAnyOui;
   protected boolean configPort;
   @XmlElement(
      required = true
   )
   protected String ipGatewayAddress;
   protected int udpTimeout;
   protected List<HostNatServicePortForwardSpec> portForward;
   protected HostNatServiceNameServiceSpec nameService;

   public String getVirtualSwitch() {
      return this.virtualSwitch;
   }

   public void setVirtualSwitch(String var1) {
      this.virtualSwitch = var1;
   }

   public boolean isActiveFtp() {
      return this.activeFtp;
   }

   public void setActiveFtp(boolean var1) {
      this.activeFtp = var1;
   }

   public boolean isAllowAnyOui() {
      return this.allowAnyOui;
   }

   public void setAllowAnyOui(boolean var1) {
      this.allowAnyOui = var1;
   }

   public boolean isConfigPort() {
      return this.configPort;
   }

   public void setConfigPort(boolean var1) {
      this.configPort = var1;
   }

   public String getIpGatewayAddress() {
      return this.ipGatewayAddress;
   }

   public void setIpGatewayAddress(String var1) {
      this.ipGatewayAddress = var1;
   }

   public int getUdpTimeout() {
      return this.udpTimeout;
   }

   public void setUdpTimeout(int var1) {
      this.udpTimeout = var1;
   }

   public List<HostNatServicePortForwardSpec> getPortForward() {
      if (this.portForward == null) {
         this.portForward = new ArrayList();
      }

      return this.portForward;
   }

   public HostNatServiceNameServiceSpec getNameService() {
      return this.nameService;
   }

   public void setNameService(HostNatServiceNameServiceSpec var1) {
      this.nameService = var1;
   }
}
