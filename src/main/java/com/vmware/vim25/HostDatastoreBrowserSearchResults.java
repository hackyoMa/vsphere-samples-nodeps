package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostDatastoreBrowserSearchResults",
   propOrder = {"datastore", "folderPath", "file"}
)
public class HostDatastoreBrowserSearchResults extends DynamicData {
   protected ManagedObjectReference datastore;
   protected String folderPath;
   protected List<FileInfo> file;

   public ManagedObjectReference getDatastore() {
      return this.datastore;
   }

   public void setDatastore(ManagedObjectReference var1) {
      this.datastore = var1;
   }

   public String getFolderPath() {
      return this.folderPath;
   }

   public void setFolderPath(String var1) {
      this.folderPath = var1;
   }

   public List<FileInfo> getFile() {
      if (this.file == null) {
         this.file = new ArrayList();
      }

      return this.file;
   }
}
