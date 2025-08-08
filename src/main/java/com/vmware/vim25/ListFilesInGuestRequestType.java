package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ListFilesInGuestRequestType",
   propOrder = {"_this", "vm", "auth", "filePath", "index", "maxResults", "matchPattern"}
)
public class ListFilesInGuestRequestType {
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
   protected String filePath;
   protected Integer index;
   protected Integer maxResults;
   protected String matchPattern;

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

   public String getFilePath() {
      return this.filePath;
   }

   public void setFilePath(String var1) {
      this.filePath = var1;
   }

   public Integer getIndex() {
      return this.index;
   }

   public void setIndex(Integer var1) {
      this.index = var1;
   }

   public Integer getMaxResults() {
      return this.maxResults;
   }

   public void setMaxResults(Integer var1) {
      this.maxResults = var1;
   }

   public String getMatchPattern() {
      return this.matchPattern;
   }

   public void setMatchPattern(String var1) {
      this.matchPattern = var1;
   }
}
