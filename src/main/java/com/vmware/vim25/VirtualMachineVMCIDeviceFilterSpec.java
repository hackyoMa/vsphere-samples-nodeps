package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineVMCIDeviceFilterSpec",
   propOrder = {"rank", "action", "protocol", "direction", "lowerDstPortBoundary", "upperDstPortBoundary"}
)
public class VirtualMachineVMCIDeviceFilterSpec extends DynamicData {
   protected long rank;
   @XmlElement(
      required = true
   )
   protected String action;
   @XmlElement(
      required = true
   )
   protected String protocol;
   @XmlElement(
      required = true
   )
   protected String direction;
   protected Long lowerDstPortBoundary;
   protected Long upperDstPortBoundary;

   public long getRank() {
      return this.rank;
   }

   public void setRank(long var1) {
      this.rank = var1;
   }

   public String getAction() {
      return this.action;
   }

   public void setAction(String var1) {
      this.action = var1;
   }

   public String getProtocol() {
      return this.protocol;
   }

   public void setProtocol(String var1) {
      this.protocol = var1;
   }

   public String getDirection() {
      return this.direction;
   }

   public void setDirection(String var1) {
      this.direction = var1;
   }

   public Long getLowerDstPortBoundary() {
      return this.lowerDstPortBoundary;
   }

   public void setLowerDstPortBoundary(Long var1) {
      this.lowerDstPortBoundary = var1;
   }

   public Long getUpperDstPortBoundary() {
      return this.upperDstPortBoundary;
   }

   public void setUpperDstPortBoundary(Long var1) {
      this.upperDstPortBoundary = var1;
   }
}
