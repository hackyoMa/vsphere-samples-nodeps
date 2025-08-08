package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClusterDasDataSummary",
   propOrder = {"hostListVersion", "clusterConfigVersion", "compatListVersion"}
)
public class ClusterDasDataSummary extends ClusterDasData {
   protected long hostListVersion;
   protected long clusterConfigVersion;
   protected long compatListVersion;

   public long getHostListVersion() {
      return this.hostListVersion;
   }

   public void setHostListVersion(long var1) {
      this.hostListVersion = var1;
   }

   public long getClusterConfigVersion() {
      return this.clusterConfigVersion;
   }

   public void setClusterConfigVersion(long var1) {
      this.clusterConfigVersion = var1;
   }

   public long getCompatListVersion() {
      return this.compatListVersion;
   }

   public void setCompatListVersion(long var1) {
      this.compatListVersion = var1;
   }
}
