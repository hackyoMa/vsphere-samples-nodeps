package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostStorageDeviceInfo",
   propOrder = {"hostBusAdapter", "scsiLun", "scsiTopology", "multipathInfo", "plugStoreTopology", "softwareInternetScsiEnabled"}
)
public class HostStorageDeviceInfo extends DynamicData {
   protected List<HostHostBusAdapter> hostBusAdapter;
   protected List<ScsiLun> scsiLun;
   protected HostScsiTopology scsiTopology;
   protected HostMultipathInfo multipathInfo;
   protected HostPlugStoreTopology plugStoreTopology;
   protected boolean softwareInternetScsiEnabled;

   public List<HostHostBusAdapter> getHostBusAdapter() {
      if (this.hostBusAdapter == null) {
         this.hostBusAdapter = new ArrayList();
      }

      return this.hostBusAdapter;
   }

   public List<ScsiLun> getScsiLun() {
      if (this.scsiLun == null) {
         this.scsiLun = new ArrayList();
      }

      return this.scsiLun;
   }

   public HostScsiTopology getScsiTopology() {
      return this.scsiTopology;
   }

   public void setScsiTopology(HostScsiTopology var1) {
      this.scsiTopology = var1;
   }

   public HostMultipathInfo getMultipathInfo() {
      return this.multipathInfo;
   }

   public void setMultipathInfo(HostMultipathInfo var1) {
      this.multipathInfo = var1;
   }

   public HostPlugStoreTopology getPlugStoreTopology() {
      return this.plugStoreTopology;
   }

   public void setPlugStoreTopology(HostPlugStoreTopology var1) {
      this.plugStoreTopology = var1;
   }

   public boolean isSoftwareInternetScsiEnabled() {
      return this.softwareInternetScsiEnabled;
   }

   public void setSoftwareInternetScsiEnabled(boolean var1) {
      this.softwareInternetScsiEnabled = var1;
   }
}
