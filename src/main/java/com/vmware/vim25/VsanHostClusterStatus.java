package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VsanHostClusterStatus",
   propOrder = {"uuid", "nodeUuid", "health", "nodeState", "memberUuid"}
)
public class VsanHostClusterStatus extends DynamicData {
   protected String uuid;
   protected String nodeUuid;
   @XmlElement(
      required = true
   )
   protected String health;
   @XmlElement(
      required = true
   )
   protected VsanHostClusterStatusState nodeState;
   protected List<String> memberUuid;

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

   public String getHealth() {
      return this.health;
   }

   public void setHealth(String var1) {
      this.health = var1;
   }

   public VsanHostClusterStatusState getNodeState() {
      return this.nodeState;
   }

   public void setNodeState(VsanHostClusterStatusState var1) {
      this.nodeState = var1;
   }

   public List<String> getMemberUuid() {
      if (this.memberUuid == null) {
         this.memberUuid = new ArrayList();
      }

      return this.memberUuid;
   }
}
