package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "MoveFileInGuestRequestType",
   propOrder = {"_this", "vm", "auth", "srcFilePath", "dstFilePath", "overwrite"}
)
public class MoveFileInGuestRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference vm;
   @XmlElement(
      required = true
   )
   protected GuestAuthentication auth;
   @XmlElement(
      required = true
   )
   protected String srcFilePath;
   @XmlElement(
      required = true
   )
   protected String dstFilePath;
   protected boolean overwrite;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public ManagedObjectReference getVm() {
      return this.vm;
   }

   public void setVm(ManagedObjectReference var1) {
      this.vm = var1;
   }

   public GuestAuthentication getAuth() {
      return this.auth;
   }

   public void setAuth(GuestAuthentication var1) {
      this.auth = var1;
   }

   public String getSrcFilePath() {
      return this.srcFilePath;
   }

   public void setSrcFilePath(String var1) {
      this.srcFilePath = var1;
   }

   public String getDstFilePath() {
      return this.dstFilePath;
   }

   public void setDstFilePath(String var1) {
      this.dstFilePath = var1;
   }

   public boolean isOverwrite() {
      return this.overwrite;
   }

   public void setOverwrite(boolean var1) {
      this.overwrite = var1;
   }
}
