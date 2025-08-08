package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "FileTooLarge",
   propOrder = {"datastore", "fileSize", "maxFileSize"}
)
public class FileTooLarge extends FileFault {
   @XmlElement(
      required = true
   )
   protected String datastore;
   protected long fileSize;
   protected Long maxFileSize;

   public String getDatastore() {
      return this.datastore;
   }

   public void setDatastore(String var1) {
      this.datastore = var1;
   }

   public long getFileSize() {
      return this.fileSize;
   }

   public void setFileSize(long var1) {
      this.fileSize = var1;
   }

   public Long getMaxFileSize() {
      return this.maxFileSize;
   }

   public void setMaxFileSize(Long var1) {
      this.maxFileSize = var1;
   }
}
