package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineVideoCard",
   propOrder = {"videoRamSizeInKB", "numDisplays", "useAutoDetect", "enable3DSupport", "use3DRenderer", "graphicsMemorySizeInKB"}
)
public class VirtualMachineVideoCard extends VirtualDevice {
   protected Long videoRamSizeInKB;
   protected Integer numDisplays;
   protected Boolean useAutoDetect;
   protected Boolean enable3DSupport;
   @XmlElement(
      name = "use3dRenderer"
   )
   protected String use3DRenderer;
   protected Long graphicsMemorySizeInKB;

   public Long getVideoRamSizeInKB() {
      return this.videoRamSizeInKB;
   }

   public void setVideoRamSizeInKB(Long var1) {
      this.videoRamSizeInKB = var1;
   }

   public Integer getNumDisplays() {
      return this.numDisplays;
   }

   public void setNumDisplays(Integer var1) {
      this.numDisplays = var1;
   }

   public Boolean isUseAutoDetect() {
      return this.useAutoDetect;
   }

   public void setUseAutoDetect(Boolean var1) {
      this.useAutoDetect = var1;
   }

   public Boolean isEnable3DSupport() {
      return this.enable3DSupport;
   }

   public void setEnable3DSupport(Boolean var1) {
      this.enable3DSupport = var1;
   }

   public String getUse3DRenderer() {
      return this.use3DRenderer;
   }

   public void setUse3DRenderer(String var1) {
      this.use3DRenderer = var1;
   }

   public Long getGraphicsMemorySizeInKB() {
      return this.graphicsMemorySizeInKB;
   }

   public void setGraphicsMemorySizeInKB(Long var1) {
      this.graphicsMemorySizeInKB = var1;
   }
}
