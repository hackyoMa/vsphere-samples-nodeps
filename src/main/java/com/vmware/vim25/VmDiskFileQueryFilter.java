package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VmDiskFileQueryFilter",
   propOrder = {"diskType", "matchHardwareVersion", "controllerType", "thin", "encrypted"}
)
public class VmDiskFileQueryFilter extends DynamicData {
   protected List<String> diskType;
   @XmlElement(
      type = Integer.class
   )
   protected List<Integer> matchHardwareVersion;
   protected List<String> controllerType;
   protected Boolean thin;
   protected Boolean encrypted;

   public List<String> getDiskType() {
      if (this.diskType == null) {
         this.diskType = new ArrayList();
      }

      return this.diskType;
   }

   public List<Integer> getMatchHardwareVersion() {
      if (this.matchHardwareVersion == null) {
         this.matchHardwareVersion = new ArrayList();
      }

      return this.matchHardwareVersion;
   }

   public List<String> getControllerType() {
      if (this.controllerType == null) {
         this.controllerType = new ArrayList();
      }

      return this.controllerType;
   }

   public Boolean isThin() {
      return this.thin;
   }

   public void setThin(Boolean var1) {
      this.thin = var1;
   }

   public Boolean isEncrypted() {
      return this.encrypted;
   }

   public void setEncrypted(Boolean var1) {
      this.encrypted = var1;
   }
}
