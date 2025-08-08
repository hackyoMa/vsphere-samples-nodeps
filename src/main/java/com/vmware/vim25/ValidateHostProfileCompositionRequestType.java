package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ValidateHostProfileCompositionRequestType",
   propOrder = {"_this", "source", "targets", "toBeMerged", "toReplaceWith", "toBeDeleted", "enableStatusToBeCopied", "errorOnly"}
)
public class ValidateHostProfileCompositionRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference source;
   protected List<ManagedObjectReference> targets;
   protected HostApplyProfile toBeMerged;
   protected HostApplyProfile toReplaceWith;
   protected HostApplyProfile toBeDeleted;
   protected HostApplyProfile enableStatusToBeCopied;
   protected Boolean errorOnly;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public ManagedObjectReference getSource() {
      return this.source;
   }

   public void setSource(ManagedObjectReference var1) {
      this.source = var1;
   }

   public List<ManagedObjectReference> getTargets() {
      if (this.targets == null) {
         this.targets = new ArrayList();
      }

      return this.targets;
   }

   public HostApplyProfile getToBeMerged() {
      return this.toBeMerged;
   }

   public void setToBeMerged(HostApplyProfile var1) {
      this.toBeMerged = var1;
   }

   public HostApplyProfile getToReplaceWith() {
      return this.toReplaceWith;
   }

   public void setToReplaceWith(HostApplyProfile var1) {
      this.toReplaceWith = var1;
   }

   public HostApplyProfile getToBeDeleted() {
      return this.toBeDeleted;
   }

   public void setToBeDeleted(HostApplyProfile var1) {
      this.toBeDeleted = var1;
   }

   public HostApplyProfile getEnableStatusToBeCopied() {
      return this.enableStatusToBeCopied;
   }

   public void setEnableStatusToBeCopied(HostApplyProfile var1) {
      this.enableStatusToBeCopied = var1;
   }

   public Boolean isErrorOnly() {
      return this.errorOnly;
   }

   public void setErrorOnly(Boolean var1) {
      this.errorOnly = var1;
   }
}
