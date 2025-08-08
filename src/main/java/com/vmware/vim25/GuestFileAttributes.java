package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "GuestFileAttributes",
   propOrder = {"modificationTime", "accessTime", "symlinkTarget"}
)
@XmlSeeAlso({GuestWindowsFileAttributes.class, GuestPosixFileAttributes.class})
public class GuestFileAttributes extends DynamicData {
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar modificationTime;
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar accessTime;
   protected String symlinkTarget;

   public XMLGregorianCalendar getModificationTime() {
      return this.modificationTime;
   }

   public void setModificationTime(XMLGregorianCalendar var1) {
      this.modificationTime = var1;
   }

   public XMLGregorianCalendar getAccessTime() {
      return this.accessTime;
   }

   public void setAccessTime(XMLGregorianCalendar var1) {
      this.accessTime = var1;
   }

   public String getSymlinkTarget() {
      return this.symlinkTarget;
   }

   public void setSymlinkTarget(String var1) {
      this.symlinkTarget = var1;
   }
}
