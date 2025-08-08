package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualUSBXHCIControllerOption",
   propOrder = {"autoConnectDevices", "supportedSpeeds"}
)
public class VirtualUSBXHCIControllerOption extends VirtualControllerOption {
   @XmlElement(
      required = true
   )
   protected BoolOption autoConnectDevices;
   @XmlElement(
      required = true
   )
   protected List<String> supportedSpeeds;

   public BoolOption getAutoConnectDevices() {
      return this.autoConnectDevices;
   }

   public void setAutoConnectDevices(BoolOption var1) {
      this.autoConnectDevices = var1;
   }

   public List<String> getSupportedSpeeds() {
      if (this.supportedSpeeds == null) {
         this.supportedSpeeds = new ArrayList();
      }

      return this.supportedSpeeds;
   }
}
