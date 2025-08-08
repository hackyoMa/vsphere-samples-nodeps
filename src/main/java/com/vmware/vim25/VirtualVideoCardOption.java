package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualVideoCardOption",
   propOrder = {"videoRamSizeInKB", "numDisplays", "useAutoDetect", "support3D", "use3DRendererSupported", "graphicsMemorySizeInKB", "graphicsMemorySizeSupported"}
)
public class VirtualVideoCardOption extends VirtualDeviceOption {
   protected LongOption videoRamSizeInKB;
   protected IntOption numDisplays;
   protected BoolOption useAutoDetect;
   protected BoolOption support3D;
   @XmlElement(
      name = "use3dRendererSupported"
   )
   protected BoolOption use3DRendererSupported;
   protected LongOption graphicsMemorySizeInKB;
   protected BoolOption graphicsMemorySizeSupported;

   public LongOption getVideoRamSizeInKB() {
      return this.videoRamSizeInKB;
   }

   public void setVideoRamSizeInKB(LongOption var1) {
      this.videoRamSizeInKB = var1;
   }

   public IntOption getNumDisplays() {
      return this.numDisplays;
   }

   public void setNumDisplays(IntOption var1) {
      this.numDisplays = var1;
   }

   public BoolOption getUseAutoDetect() {
      return this.useAutoDetect;
   }

   public void setUseAutoDetect(BoolOption var1) {
      this.useAutoDetect = var1;
   }

   public BoolOption getSupport3D() {
      return this.support3D;
   }

   public void setSupport3D(BoolOption var1) {
      this.support3D = var1;
   }

   public BoolOption getUse3DRendererSupported() {
      return this.use3DRendererSupported;
   }

   public void setUse3DRendererSupported(BoolOption var1) {
      this.use3DRendererSupported = var1;
   }

   public LongOption getGraphicsMemorySizeInKB() {
      return this.graphicsMemorySizeInKB;
   }

   public void setGraphicsMemorySizeInKB(LongOption var1) {
      this.graphicsMemorySizeInKB = var1;
   }

   public BoolOption getGraphicsMemorySizeSupported() {
      return this.graphicsMemorySizeSupported;
   }

   public void setGraphicsMemorySizeSupported(BoolOption var1) {
      this.graphicsMemorySizeSupported = var1;
   }
}
