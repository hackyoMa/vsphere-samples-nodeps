package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualPCIControllerOption",
   propOrder = {"numSCSIControllers", "numEthernetCards", "numVideoCards", "numSoundCards", "numVmiRoms", "numVmciDevices", "numPCIPassthroughDevices", "numSasSCSIControllers", "numVmxnet3EthernetCards", "numParaVirtualSCSIControllers", "numSATAControllers", "numNVMEControllers", "numVmxnet3VrdmaEthernetCards"}
)
public class VirtualPCIControllerOption extends VirtualControllerOption {
   @XmlElement(
      required = true
   )
   protected IntOption numSCSIControllers;
   @XmlElement(
      required = true
   )
   protected IntOption numEthernetCards;
   @XmlElement(
      required = true
   )
   protected IntOption numVideoCards;
   @XmlElement(
      required = true
   )
   protected IntOption numSoundCards;
   @XmlElement(
      required = true
   )
   protected IntOption numVmiRoms;
   protected IntOption numVmciDevices;
   protected IntOption numPCIPassthroughDevices;
   protected IntOption numSasSCSIControllers;
   protected IntOption numVmxnet3EthernetCards;
   protected IntOption numParaVirtualSCSIControllers;
   protected IntOption numSATAControllers;
   protected IntOption numNVMEControllers;
   protected IntOption numVmxnet3VrdmaEthernetCards;

   public IntOption getNumSCSIControllers() {
      return this.numSCSIControllers;
   }

   public void setNumSCSIControllers(IntOption var1) {
      this.numSCSIControllers = var1;
   }

   public IntOption getNumEthernetCards() {
      return this.numEthernetCards;
   }

   public void setNumEthernetCards(IntOption var1) {
      this.numEthernetCards = var1;
   }

   public IntOption getNumVideoCards() {
      return this.numVideoCards;
   }

   public void setNumVideoCards(IntOption var1) {
      this.numVideoCards = var1;
   }

   public IntOption getNumSoundCards() {
      return this.numSoundCards;
   }

   public void setNumSoundCards(IntOption var1) {
      this.numSoundCards = var1;
   }

   public IntOption getNumVmiRoms() {
      return this.numVmiRoms;
   }

   public void setNumVmiRoms(IntOption var1) {
      this.numVmiRoms = var1;
   }

   public IntOption getNumVmciDevices() {
      return this.numVmciDevices;
   }

   public void setNumVmciDevices(IntOption var1) {
      this.numVmciDevices = var1;
   }

   public IntOption getNumPCIPassthroughDevices() {
      return this.numPCIPassthroughDevices;
   }

   public void setNumPCIPassthroughDevices(IntOption var1) {
      this.numPCIPassthroughDevices = var1;
   }

   public IntOption getNumSasSCSIControllers() {
      return this.numSasSCSIControllers;
   }

   public void setNumSasSCSIControllers(IntOption var1) {
      this.numSasSCSIControllers = var1;
   }

   public IntOption getNumVmxnet3EthernetCards() {
      return this.numVmxnet3EthernetCards;
   }

   public void setNumVmxnet3EthernetCards(IntOption var1) {
      this.numVmxnet3EthernetCards = var1;
   }

   public IntOption getNumParaVirtualSCSIControllers() {
      return this.numParaVirtualSCSIControllers;
   }

   public void setNumParaVirtualSCSIControllers(IntOption var1) {
      this.numParaVirtualSCSIControllers = var1;
   }

   public IntOption getNumSATAControllers() {
      return this.numSATAControllers;
   }

   public void setNumSATAControllers(IntOption var1) {
      this.numSATAControllers = var1;
   }

   public IntOption getNumNVMEControllers() {
      return this.numNVMEControllers;
   }

   public void setNumNVMEControllers(IntOption var1) {
      this.numNVMEControllers = var1;
   }

   public IntOption getNumVmxnet3VrdmaEthernetCards() {
      return this.numVmxnet3VrdmaEthernetCards;
   }

   public void setNumVmxnet3VrdmaEthernetCards(IntOption var1) {
      this.numVmxnet3VrdmaEthernetCards = var1;
   }
}
