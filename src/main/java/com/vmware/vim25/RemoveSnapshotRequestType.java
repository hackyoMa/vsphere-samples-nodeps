package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "RemoveSnapshotRequestType",
   propOrder = {"_this", "removeChildren", "consolidate"}
)
public class RemoveSnapshotRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   protected boolean removeChildren;
   protected Boolean consolidate;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public boolean isRemoveChildren() {
      return this.removeChildren;
   }

   public void setRemoveChildren(boolean var1) {
      this.removeChildren = var1;
   }

   public Boolean isConsolidate() {
      return this.consolidate;
   }

   public void setConsolidate(Boolean var1) {
      this.consolidate = var1;
   }
}
