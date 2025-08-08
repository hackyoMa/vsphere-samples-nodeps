package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostNetworkConfigNetStackSpec",
   propOrder = {"netStackInstance", "operation"}
)
public class HostNetworkConfigNetStackSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected HostNetStackInstance netStackInstance;
   protected String operation;

   public HostNetStackInstance getNetStackInstance() {
      return this.netStackInstance;
   }

   public void setNetStackInstance(HostNetStackInstance var1) {
      this.netStackInstance = var1;
   }

   public String getOperation() {
      return this.operation;
   }

   public void setOperation(String var1) {
      this.operation = var1;
   }
}
