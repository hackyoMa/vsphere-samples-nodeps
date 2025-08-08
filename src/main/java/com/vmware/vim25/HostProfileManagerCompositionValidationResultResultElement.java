package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostProfileManagerCompositionValidationResultResultElement",
   propOrder = {"target", "status", "errors", "sourceDiffForToBeMerged", "targetDiffForToBeMerged", "toBeAdded", "toBeDeleted", "toBeDisabled", "toBeEnabled", "toBeReenableCC"}
)
public class HostProfileManagerCompositionValidationResultResultElement extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference target;
   @XmlElement(
      required = true
   )
   protected String status;
   protected List<LocalizableMessage> errors;
   protected HostApplyProfile sourceDiffForToBeMerged;
   protected HostApplyProfile targetDiffForToBeMerged;
   protected HostApplyProfile toBeAdded;
   protected HostApplyProfile toBeDeleted;
   protected HostApplyProfile toBeDisabled;
   protected HostApplyProfile toBeEnabled;
   protected HostApplyProfile toBeReenableCC;

   public ManagedObjectReference getTarget() {
      return this.target;
   }

   public void setTarget(ManagedObjectReference var1) {
      this.target = var1;
   }

   public String getStatus() {
      return this.status;
   }

   public void setStatus(String var1) {
      this.status = var1;
   }

   public List<LocalizableMessage> getErrors() {
      if (this.errors == null) {
         this.errors = new ArrayList();
      }

      return this.errors;
   }

   public HostApplyProfile getSourceDiffForToBeMerged() {
      return this.sourceDiffForToBeMerged;
   }

   public void setSourceDiffForToBeMerged(HostApplyProfile var1) {
      this.sourceDiffForToBeMerged = var1;
   }

   public HostApplyProfile getTargetDiffForToBeMerged() {
      return this.targetDiffForToBeMerged;
   }

   public void setTargetDiffForToBeMerged(HostApplyProfile var1) {
      this.targetDiffForToBeMerged = var1;
   }

   public HostApplyProfile getToBeAdded() {
      return this.toBeAdded;
   }

   public void setToBeAdded(HostApplyProfile var1) {
      this.toBeAdded = var1;
   }

   public HostApplyProfile getToBeDeleted() {
      return this.toBeDeleted;
   }

   public void setToBeDeleted(HostApplyProfile var1) {
      this.toBeDeleted = var1;
   }

   public HostApplyProfile getToBeDisabled() {
      return this.toBeDisabled;
   }

   public void setToBeDisabled(HostApplyProfile var1) {
      this.toBeDisabled = var1;
   }

   public HostApplyProfile getToBeEnabled() {
      return this.toBeEnabled;
   }

   public void setToBeEnabled(HostApplyProfile var1) {
      this.toBeEnabled = var1;
   }

   public HostApplyProfile getToBeReenableCC() {
      return this.toBeReenableCC;
   }

   public void setToBeReenableCC(HostApplyProfile var1) {
      this.toBeReenableCC = var1;
   }
}
