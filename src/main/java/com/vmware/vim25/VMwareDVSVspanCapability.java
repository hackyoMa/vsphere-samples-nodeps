package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VMwareDVSVspanCapability",
   propOrder = {"mixedDestSupported", "dvportSupported", "remoteSourceSupported", "remoteDestSupported", "encapRemoteSourceSupported", "erspanProtocolSupported", "mirrorNetstackSupported"}
)
public class VMwareDVSVspanCapability extends DynamicData {
   protected boolean mixedDestSupported;
   protected boolean dvportSupported;
   protected boolean remoteSourceSupported;
   protected boolean remoteDestSupported;
   protected boolean encapRemoteSourceSupported;
   protected Boolean erspanProtocolSupported;
   protected Boolean mirrorNetstackSupported;

   public boolean isMixedDestSupported() {
      return this.mixedDestSupported;
   }

   public void setMixedDestSupported(boolean var1) {
      this.mixedDestSupported = var1;
   }

   public boolean isDvportSupported() {
      return this.dvportSupported;
   }

   public void setDvportSupported(boolean var1) {
      this.dvportSupported = var1;
   }

   public boolean isRemoteSourceSupported() {
      return this.remoteSourceSupported;
   }

   public void setRemoteSourceSupported(boolean var1) {
      this.remoteSourceSupported = var1;
   }

   public boolean isRemoteDestSupported() {
      return this.remoteDestSupported;
   }

   public void setRemoteDestSupported(boolean var1) {
      this.remoteDestSupported = var1;
   }

   public boolean isEncapRemoteSourceSupported() {
      return this.encapRemoteSourceSupported;
   }

   public void setEncapRemoteSourceSupported(boolean var1) {
      this.encapRemoteSourceSupported = var1;
   }

   public Boolean isErspanProtocolSupported() {
      return this.erspanProtocolSupported;
   }

   public void setErspanProtocolSupported(Boolean var1) {
      this.erspanProtocolSupported = var1;
   }

   public Boolean isMirrorNetstackSupported() {
      return this.mirrorNetstackSupported;
   }

   public void setMirrorNetstackSupported(Boolean var1) {
      this.mirrorNetstackSupported = var1;
   }
}
