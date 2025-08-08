package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostProxySwitch",
   propOrder = {"dvsUuid", "dvsName", "key", "numPorts", "configNumPorts", "numPortsAvailable", "uplinkPort", "mtu", "pnic", "spec", "hostLag", "networkReservationSupported"}
)
public class HostProxySwitch extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String dvsUuid;
   @XmlElement(
      required = true
   )
   protected String dvsName;
   @XmlElement(
      required = true
   )
   protected String key;
   protected int numPorts;
   protected Integer configNumPorts;
   protected int numPortsAvailable;
   protected List<KeyValue> uplinkPort;
   protected Integer mtu;
   protected List<String> pnic;
   @XmlElement(
      required = true
   )
   protected HostProxySwitchSpec spec;
   protected List<HostProxySwitchHostLagConfig> hostLag;
   protected Boolean networkReservationSupported;

   public String getDvsUuid() {
      return this.dvsUuid;
   }

   public void setDvsUuid(String var1) {
      this.dvsUuid = var1;
   }

   public String getDvsName() {
      return this.dvsName;
   }

   public void setDvsName(String var1) {
      this.dvsName = var1;
   }

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public int getNumPorts() {
      return this.numPorts;
   }

   public void setNumPorts(int var1) {
      this.numPorts = var1;
   }

   public Integer getConfigNumPorts() {
      return this.configNumPorts;
   }

   public void setConfigNumPorts(Integer var1) {
      this.configNumPorts = var1;
   }

   public int getNumPortsAvailable() {
      return this.numPortsAvailable;
   }

   public void setNumPortsAvailable(int var1) {
      this.numPortsAvailable = var1;
   }

   public List<KeyValue> getUplinkPort() {
      if (this.uplinkPort == null) {
         this.uplinkPort = new ArrayList();
      }

      return this.uplinkPort;
   }

   public Integer getMtu() {
      return this.mtu;
   }

   public void setMtu(Integer var1) {
      this.mtu = var1;
   }

   public List<String> getPnic() {
      if (this.pnic == null) {
         this.pnic = new ArrayList();
      }

      return this.pnic;
   }

   public HostProxySwitchSpec getSpec() {
      return this.spec;
   }

   public void setSpec(HostProxySwitchSpec var1) {
      this.spec = var1;
   }

   public List<HostProxySwitchHostLagConfig> getHostLag() {
      if (this.hostLag == null) {
         this.hostLag = new ArrayList();
      }

      return this.hostLag;
   }

   public Boolean isNetworkReservationSupported() {
      return this.networkReservationSupported;
   }

   public void setNetworkReservationSupported(Boolean var1) {
      this.networkReservationSupported = var1;
   }
}
