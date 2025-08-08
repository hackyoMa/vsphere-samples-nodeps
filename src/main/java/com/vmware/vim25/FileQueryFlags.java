package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "FileQueryFlags",
   propOrder = {"fileType", "fileSize", "modification", "fileOwner"}
)
public class FileQueryFlags extends DynamicData {
   protected boolean fileType;
   protected boolean fileSize;
   protected boolean modification;
   protected Boolean fileOwner;

   public boolean isFileType() {
      return this.fileType;
   }

   public void setFileType(boolean var1) {
      this.fileType = var1;
   }

   public boolean isFileSize() {
      return this.fileSize;
   }

   public void setFileSize(boolean var1) {
      this.fileSize = var1;
   }

   public boolean isModification() {
      return this.modification;
   }

   public void setModification(boolean var1) {
      this.modification = var1;
   }

   public Boolean isFileOwner() {
      return this.fileOwner;
   }

   public void setFileOwner(Boolean var1) {
      this.fileOwner = var1;
   }
}
