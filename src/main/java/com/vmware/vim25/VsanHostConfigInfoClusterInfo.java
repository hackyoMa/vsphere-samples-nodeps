package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VsanHostConfigInfoClusterInfo",
   propOrder = {"uuid", "nodeUuid"}
)
public class VsanHostConfigInfoClusterInfo extends DynamicData {
   protected String uuid;
   protected String nodeUuid;

   public String getUuid() {
      return this.uuid;
   }

   public void setUuid(String var1) {
      this.uuid = var1;
   }

   public String getNodeUuid() {
      return this.nodeUuid;
   }

   public void setNodeUuid(String var1) {
      this.nodeUuid = var1;
   }
}
