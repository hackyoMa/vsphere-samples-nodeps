package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "KmipClusterInfo",
   propOrder = {"clusterId", "servers", "useAsDefault"}
)
public class KmipClusterInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected KeyProviderId clusterId;
   protected List<KmipServerInfo> servers;
   protected boolean useAsDefault;

   public KeyProviderId getClusterId() {
      return this.clusterId;
   }

   public void setClusterId(KeyProviderId var1) {
      this.clusterId = var1;
   }

   public List<KmipServerInfo> getServers() {
      if (this.servers == null) {
         this.servers = new ArrayList();
      }

      return this.servers;
   }

   public boolean isUseAsDefault() {
      return this.useAsDefault;
   }

   public void setUseAsDefault(boolean var1) {
      this.useAsDefault = var1;
   }
}
