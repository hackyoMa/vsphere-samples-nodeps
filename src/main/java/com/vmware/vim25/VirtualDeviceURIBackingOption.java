package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualDeviceURIBackingOption",
   propOrder = {"directions"}
)
@XmlSeeAlso({VirtualSerialPortURIBackingOption.class})
public class VirtualDeviceURIBackingOption extends VirtualDeviceBackingOption {
   @XmlElement(
      required = true
   )
   protected ChoiceOption directions;

   public ChoiceOption getDirections() {
      return this.directions;
   }

   public void setDirections(ChoiceOption var1) {
      this.directions = var1;
   }
}
