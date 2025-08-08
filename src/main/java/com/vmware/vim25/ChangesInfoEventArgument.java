package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ChangesInfoEventArgument",
   propOrder = {"modified", "added", "deleted"}
)
public class ChangesInfoEventArgument extends DynamicData {
   protected String modified;
   protected String added;
   protected String deleted;

   public String getModified() {
      return this.modified;
   }

   public void setModified(String var1) {
      this.modified = var1;
   }

   public String getAdded() {
      return this.added;
   }

   public void setAdded(String var1) {
      this.added = var1;
   }

   public String getDeleted() {
      return this.deleted;
   }

   public void setDeleted(String var1) {
      this.deleted = var1;
   }
}
