package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "FileInfo",
   propOrder = {"path", "friendlyName", "fileSize", "modification", "owner"}
)
@XmlSeeAlso({VmSnapshotFileInfo.class, VmLogFileInfo.class, FloppyImageFileInfo.class, VmNvramFileInfo.class, VmDiskFileInfo.class, VmConfigFileInfo.class, IsoImageFileInfo.class, FolderFileInfo.class})
public class FileInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String path;
   protected String friendlyName;
   protected Long fileSize;
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar modification;
   protected String owner;

   public String getPath() {
      return this.path;
   }

   public void setPath(String var1) {
      this.path = var1;
   }

   public String getFriendlyName() {
      return this.friendlyName;
   }

   public void setFriendlyName(String var1) {
      this.friendlyName = var1;
   }

   public Long getFileSize() {
      return this.fileSize;
   }

   public void setFileSize(Long var1) {
      this.fileSize = var1;
   }

   public XMLGregorianCalendar getModification() {
      return this.modification;
   }

   public void setModification(XMLGregorianCalendar var1) {
      this.modification = var1;
   }

   public String getOwner() {
      return this.owner;
   }

   public void setOwner(String var1) {
      this.owner = var1;
   }
}
