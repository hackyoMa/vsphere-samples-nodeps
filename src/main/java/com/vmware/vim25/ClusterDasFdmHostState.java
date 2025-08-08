package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClusterDasFdmHostState",
   propOrder = {"state", "stateReporter"}
)
public class ClusterDasFdmHostState extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String state;
   protected ManagedObjectReference stateReporter;

   public String getState() {
      return this.state;
   }

   public void setState(String var1) {
      this.state = var1;
   }

   public ManagedObjectReference getStateReporter() {
      return this.stateReporter;
   }

   public void setStateReporter(ManagedObjectReference var1) {
      this.stateReporter = var1;
   }
}
