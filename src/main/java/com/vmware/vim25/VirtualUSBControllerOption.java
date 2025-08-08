package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualUSBControllerOption",
   propOrder = {"autoConnectDevices", "ehciSupported", "supportedSpeeds"}
)
public class VirtualUSBControllerOption extends VirtualControllerOption {
   @XmlElement(
      required = true
   )
   protected BoolOption autoConnectDevices;
   @XmlElement(
      required = true
   )
   protected BoolOption ehciSupported;
   protected List<String> supportedSpeeds;

   public BoolOption getAutoConnectDevices() {
      return this.autoConnectDevices;
   }

   public void setAutoConnectDevices(BoolOption var1) {
      this.autoConnectDevices = var1;
   }

   public BoolOption getEhciSupported() {
      return this.ehciSupported;
   }

   public void setEhciSupported(BoolOption var1) {
      this.ehciSupported = var1;
   }

   public List<String> getSupportedSpeeds() {
      if (this.supportedSpeeds == null) {
         this.supportedSpeeds = new ArrayList();
      }

      return this.supportedSpeeds;
   }
}
