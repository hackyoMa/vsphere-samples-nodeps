package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "FileFault",
   propOrder = {"file"}
)
@XmlSeeAlso({NetworkCopyFault.class, FileNotFound.class, FileLocked.class, CannotCreateFile.class, FileNameTooLong.class, FileNotWritable.class, CannotAccessFile.class, FileTooLarge.class, NotADirectory.class, TooManyConcurrentNativeClones.class, CannotDeleteFile.class, IncorrectFileType.class, NoDiskSpace.class, NotAFile.class, TooManyNativeClonesOnFile.class, TooManyNativeCloneLevels.class, FileAlreadyExists.class, DirectoryNotEmpty.class})
public class FileFault extends VimFault {
   @XmlElement(
      required = true
   )
   protected String file;

   public String getFile() {
      return this.file;
   }

   public void setFile(String var1) {
      this.file = var1;
   }
}
