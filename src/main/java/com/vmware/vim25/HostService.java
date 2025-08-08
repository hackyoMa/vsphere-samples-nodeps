package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostService",
   propOrder = {"key", "label", "required", "uninstallable", "running", "ruleset", "policy", "sourcePackage"}
)
public class HostService extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String key;
   @XmlElement(
      required = true
   )
   protected String label;
   protected boolean required;
   protected boolean uninstallable;
   protected boolean running;
   protected List<String> ruleset;
   @XmlElement(
      required = true
   )
   protected String policy;
   protected HostServiceSourcePackage sourcePackage;

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public String getLabel() {
      return this.label;
   }

   public void setLabel(String var1) {
      this.label = var1;
   }

   public boolean isRequired() {
      return this.required;
   }

   public void setRequired(boolean var1) {
      this.required = var1;
   }

   public boolean isUninstallable() {
      return this.uninstallable;
   }

   public void setUninstallable(boolean var1) {
      this.uninstallable = var1;
   }

   public boolean isRunning() {
      return this.running;
   }

   public void setRunning(boolean var1) {
      this.running = var1;
   }

   public List<String> getRuleset() {
      if (this.ruleset == null) {
         this.ruleset = new ArrayList();
      }

      return this.ruleset;
   }

   public String getPolicy() {
      return this.policy;
   }

   public void setPolicy(String var1) {
      this.policy = var1;
   }

   public HostServiceSourcePackage getSourcePackage() {
      return this.sourcePackage;
   }

   public void setSourcePackage(HostServiceSourcePackage var1) {
      this.sourcePackage = var1;
   }
}
