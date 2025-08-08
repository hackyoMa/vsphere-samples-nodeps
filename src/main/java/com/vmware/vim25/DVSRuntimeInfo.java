package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DVSRuntimeInfo",
   propOrder = {"hostMemberRuntime", "resourceRuntimeInfo"}
)
public class DVSRuntimeInfo extends DynamicData {
   protected List<HostMemberRuntimeInfo> hostMemberRuntime;
   protected DvsResourceRuntimeInfo resourceRuntimeInfo;

   public List<HostMemberRuntimeInfo> getHostMemberRuntime() {
      if (this.hostMemberRuntime == null) {
         this.hostMemberRuntime = new ArrayList();
      }

      return this.hostMemberRuntime;
   }

   public DvsResourceRuntimeInfo getResourceRuntimeInfo() {
      return this.resourceRuntimeInfo;
   }

   public void setResourceRuntimeInfo(DvsResourceRuntimeInfo var1) {
      this.resourceRuntimeInfo = var1;
   }
}
