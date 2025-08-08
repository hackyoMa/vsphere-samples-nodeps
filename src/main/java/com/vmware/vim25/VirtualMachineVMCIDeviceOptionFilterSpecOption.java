package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineVMCIDeviceOptionFilterSpecOption",
   propOrder = {"action", "protocol", "direction", "lowerDstPortBoundary", "upperDstPortBoundary"}
)
public class VirtualMachineVMCIDeviceOptionFilterSpecOption extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ChoiceOption action;
   @XmlElement(
      required = true
   )
   protected ChoiceOption protocol;
   @XmlElement(
      required = true
   )
   protected ChoiceOption direction;
   @XmlElement(
      required = true
   )
   protected LongOption lowerDstPortBoundary;
   @XmlElement(
      required = true
   )
   protected LongOption upperDstPortBoundary;

   public ChoiceOption getAction() {
      return this.action;
   }

   public void setAction(ChoiceOption var1) {
      this.action = var1;
   }

   public ChoiceOption getProtocol() {
      return this.protocol;
   }

   public void setProtocol(ChoiceOption var1) {
      this.protocol = var1;
   }

   public ChoiceOption getDirection() {
      return this.direction;
   }

   public void setDirection(ChoiceOption var1) {
      this.direction = var1;
   }

   public LongOption getLowerDstPortBoundary() {
      return this.lowerDstPortBoundary;
   }

   public void setLowerDstPortBoundary(LongOption var1) {
      this.lowerDstPortBoundary = var1;
   }

   public LongOption getUpperDstPortBoundary() {
      return this.upperDstPortBoundary;
   }

   public void setUpperDstPortBoundary(LongOption var1) {
      this.upperDstPortBoundary = var1;
   }
}
