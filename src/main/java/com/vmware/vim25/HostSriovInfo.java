package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostSriovInfo",
   propOrder = {"sriovEnabled", "sriovCapable", "sriovActive", "numVirtualFunctionRequested", "numVirtualFunction", "maxVirtualFunctionSupported"}
)
public class HostSriovInfo extends HostPciPassthruInfo {
   protected boolean sriovEnabled;
   protected boolean sriovCapable;
   protected boolean sriovActive;
   protected int numVirtualFunctionRequested;
   protected int numVirtualFunction;
   protected int maxVirtualFunctionSupported;

   public boolean isSriovEnabled() {
      return this.sriovEnabled;
   }

   public void setSriovEnabled(boolean var1) {
      this.sriovEnabled = var1;
   }

   public boolean isSriovCapable() {
      return this.sriovCapable;
   }

   public void setSriovCapable(boolean var1) {
      this.sriovCapable = var1;
   }

   public boolean isSriovActive() {
      return this.sriovActive;
   }

   public void setSriovActive(boolean var1) {
      this.sriovActive = var1;
   }

   public int getNumVirtualFunctionRequested() {
      return this.numVirtualFunctionRequested;
   }

   public void setNumVirtualFunctionRequested(int var1) {
      this.numVirtualFunctionRequested = var1;
   }

   public int getNumVirtualFunction() {
      return this.numVirtualFunction;
   }

   public void setNumVirtualFunction(int var1) {
      this.numVirtualFunction = var1;
   }

   public int getMaxVirtualFunctionSupported() {
      return this.maxVirtualFunctionSupported;
   }

   public void setMaxVirtualFunctionSupported(int var1) {
      this.maxVirtualFunctionSupported = var1;
   }
}
