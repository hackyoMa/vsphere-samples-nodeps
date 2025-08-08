package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VchaClusterConfigInfo",
   propOrder = {"failoverNodeInfo1", "failoverNodeInfo2", "witnessNodeInfo", "state"}
)
public class VchaClusterConfigInfo extends DynamicData {
   protected FailoverNodeInfo failoverNodeInfo1;
   protected FailoverNodeInfo failoverNodeInfo2;
   protected WitnessNodeInfo witnessNodeInfo;
   @XmlElement(
      required = true
   )
   protected String state;

   public FailoverNodeInfo getFailoverNodeInfo1() {
      return this.failoverNodeInfo1;
   }

   public void setFailoverNodeInfo1(FailoverNodeInfo var1) {
      this.failoverNodeInfo1 = var1;
   }

   public FailoverNodeInfo getFailoverNodeInfo2() {
      return this.failoverNodeInfo2;
   }

   public void setFailoverNodeInfo2(FailoverNodeInfo var1) {
      this.failoverNodeInfo2 = var1;
   }

   public WitnessNodeInfo getWitnessNodeInfo() {
      return this.witnessNodeInfo;
   }

   public void setWitnessNodeInfo(WitnessNodeInfo var1) {
      this.witnessNodeInfo = var1;
   }

   public String getState() {
      return this.state;
   }

   public void setState(String var1) {
      this.state = var1;
   }
}
