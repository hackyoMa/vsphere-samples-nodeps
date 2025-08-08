package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualDeviceOption",
   propOrder = {"type", "connectOption", "busSlotOption", "controllerType", "autoAssignController", "backingOption", "defaultBackingOptionIndex", "licensingLimit", "deprecated", "plugAndPlay", "hotRemoveSupported"}
)
@XmlSeeAlso({VirtualKeyboardOption.class, VirtualSerialPortOption.class, VirtualVMIROMOption.class, VirtualParallelPortOption.class, VirtualVideoCardOption.class, VirtualTPMOption.class, VirtualNVDIMMOption.class, VirtualFloppyOption.class, VirtualMachineVMCIDeviceOption.class, VirtualPointingDeviceOption.class, VirtualCdromOption.class, VirtualUSBOption.class, VirtualPCIPassthroughOption.class, VirtualEthernetCardOption.class, VirtualDiskOption.class, VirtualSCSIPassthroughOption.class, VirtualSoundCardOption.class, VirtualControllerOption.class})
public class VirtualDeviceOption extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String type;
   protected VirtualDeviceConnectOption connectOption;
   protected VirtualDeviceBusSlotOption busSlotOption;
   protected String controllerType;
   protected BoolOption autoAssignController;
   protected List<VirtualDeviceBackingOption> backingOption;
   protected Integer defaultBackingOptionIndex;
   protected List<String> licensingLimit;
   protected boolean deprecated;
   protected boolean plugAndPlay;
   protected Boolean hotRemoveSupported;

   public String getType() {
      return this.type;
   }

   public void setType(String var1) {
      this.type = var1;
   }

   public VirtualDeviceConnectOption getConnectOption() {
      return this.connectOption;
   }

   public void setConnectOption(VirtualDeviceConnectOption var1) {
      this.connectOption = var1;
   }

   public VirtualDeviceBusSlotOption getBusSlotOption() {
      return this.busSlotOption;
   }

   public void setBusSlotOption(VirtualDeviceBusSlotOption var1) {
      this.busSlotOption = var1;
   }

   public String getControllerType() {
      return this.controllerType;
   }

   public void setControllerType(String var1) {
      this.controllerType = var1;
   }

   public BoolOption getAutoAssignController() {
      return this.autoAssignController;
   }

   public void setAutoAssignController(BoolOption var1) {
      this.autoAssignController = var1;
   }

   public List<VirtualDeviceBackingOption> getBackingOption() {
      if (this.backingOption == null) {
         this.backingOption = new ArrayList();
      }

      return this.backingOption;
   }

   public Integer getDefaultBackingOptionIndex() {
      return this.defaultBackingOptionIndex;
   }

   public void setDefaultBackingOptionIndex(Integer var1) {
      this.defaultBackingOptionIndex = var1;
   }

   public List<String> getLicensingLimit() {
      if (this.licensingLimit == null) {
         this.licensingLimit = new ArrayList();
      }

      return this.licensingLimit;
   }

   public boolean isDeprecated() {
      return this.deprecated;
   }

   public void setDeprecated(boolean var1) {
      this.deprecated = var1;
   }

   public boolean isPlugAndPlay() {
      return this.plugAndPlay;
   }

   public void setPlugAndPlay(boolean var1) {
      this.plugAndPlay = var1;
   }

   public Boolean isHotRemoveSupported() {
      return this.hotRemoveSupported;
   }

   public void setHotRemoveSupported(Boolean var1) {
      this.hotRemoveSupported = var1;
   }
}
