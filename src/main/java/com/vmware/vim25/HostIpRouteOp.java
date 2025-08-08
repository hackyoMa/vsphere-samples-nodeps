package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostIpRouteOp",
   propOrder = {"changeOperation", "route"}
)
public class HostIpRouteOp extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String changeOperation;
   @XmlElement(
      required = true
   )
   protected HostIpRouteEntry route;

   public String getChangeOperation() {
      return this.changeOperation;
   }

   public void setChangeOperation(String var1) {
      this.changeOperation = var1;
   }

   public HostIpRouteEntry getRoute() {
      return this.route;
   }

   public void setRoute(HostIpRouteEntry var1) {
      this.route = var1;
   }
}
