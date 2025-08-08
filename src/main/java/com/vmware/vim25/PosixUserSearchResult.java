package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "PosixUserSearchResult",
   propOrder = {"id", "shellAccess"}
)
public class PosixUserSearchResult extends UserSearchResult {
   protected int id;
   protected Boolean shellAccess;

   public int getId() {
      return this.id;
   }

   public void setId(int var1) {
      this.id = var1;
   }

   public Boolean isShellAccess() {
      return this.shellAccess;
   }

   public void setShellAccess(Boolean var1) {
      this.shellAccess = var1;
   }
}
