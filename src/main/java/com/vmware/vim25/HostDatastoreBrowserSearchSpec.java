package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostDatastoreBrowserSearchSpec",
   propOrder = {"query", "details", "searchCaseInsensitive", "matchPattern", "sortFoldersFirst"}
)
public class HostDatastoreBrowserSearchSpec extends DynamicData {
   protected List<FileQuery> query;
   protected FileQueryFlags details;
   protected Boolean searchCaseInsensitive;
   protected List<String> matchPattern;
   protected Boolean sortFoldersFirst;

   public List<FileQuery> getQuery() {
      if (this.query == null) {
         this.query = new ArrayList();
      }

      return this.query;
   }

   public FileQueryFlags getDetails() {
      return this.details;
   }

   public void setDetails(FileQueryFlags var1) {
      this.details = var1;
   }

   public Boolean isSearchCaseInsensitive() {
      return this.searchCaseInsensitive;
   }

   public void setSearchCaseInsensitive(Boolean var1) {
      this.searchCaseInsensitive = var1;
   }

   public List<String> getMatchPattern() {
      if (this.matchPattern == null) {
         this.matchPattern = new ArrayList();
      }

      return this.matchPattern;
   }

   public Boolean isSortFoldersFirst() {
      return this.sortFoldersFirst;
   }

   public void setSortFoldersFirst(Boolean var1) {
      this.sortFoldersFirst = var1;
   }
}
