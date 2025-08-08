package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DatastoreFileEvent",
   propOrder = {"targetFile", "sourceOfOperation", "succeeded"}
)
@XmlSeeAlso({DatastoreFileDeletedEvent.class, DatastoreFileMovedEvent.class, DatastoreFileCopiedEvent.class})
public class DatastoreFileEvent extends DatastoreEvent {
   @XmlElement(
      required = true
   )
   protected String targetFile;
   protected String sourceOfOperation;
   protected Boolean succeeded;

   public String getTargetFile() {
      return this.targetFile;
   }

   public void setTargetFile(String var1) {
      this.targetFile = var1;
   }

   public String getSourceOfOperation() {
      return this.sourceOfOperation;
   }

   public void setSourceOfOperation(String var1) {
      this.sourceOfOperation = var1;
   }

   public Boolean isSucceeded() {
      return this.succeeded;
   }

   public void setSucceeded(Boolean var1) {
      this.succeeded = var1;
   }
}
