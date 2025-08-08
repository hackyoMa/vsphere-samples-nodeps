package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClusterDasAamNodeState",
   propOrder = {"host", "name", "configState", "runtimeState"}
)
public class ClusterDasAamNodeState extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference host;
   @XmlElement(
      required = true
   )
   protected String name;
   @XmlElement(
      required = true
   )
   protected String configState;
   @XmlElement(
      required = true
   )
   protected String runtimeState;

   public ManagedObjectReference getHost() {
      return this.host;
   }

   public void setHost(ManagedObjectReference var1) {
      this.host = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public String getConfigState() {
      return this.configState;
   }

   public void setConfigState(String var1) {
      this.configState = var1;
   }

   public String getRuntimeState() {
      return this.runtimeState;
   }

   public void setRuntimeState(String var1) {
      this.runtimeState = var1;
   }
}
