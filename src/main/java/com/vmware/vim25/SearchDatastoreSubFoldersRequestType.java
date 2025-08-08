package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "SearchDatastoreSubFoldersRequestType",
   propOrder = {"_this", "datastorePath", "searchSpec"}
)
public class SearchDatastoreSubFoldersRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String datastorePath;
   protected HostDatastoreBrowserSearchSpec searchSpec;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getDatastorePath() {
      return this.datastorePath;
   }

   public void setDatastorePath(String var1) {
      this.datastorePath = var1;
   }

   public HostDatastoreBrowserSearchSpec getSearchSpec() {
      return this.searchSpec;
   }

   public void setSearchSpec(HostDatastoreBrowserSearchSpec var1) {
      this.searchSpec = var1;
   }
}
