package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "GuestWindowsFileAttributes",
   propOrder = {"hidden", "readOnly", "createTime"}
)
public class GuestWindowsFileAttributes extends GuestFileAttributes {
   protected Boolean hidden;
   protected Boolean readOnly;
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar createTime;

   public Boolean isHidden() {
      return this.hidden;
   }

   public void setHidden(Boolean var1) {
      this.hidden = var1;
   }

   public Boolean isReadOnly() {
      return this.readOnly;
   }

   public void setReadOnly(Boolean var1) {
      this.readOnly = var1;
   }

   public XMLGregorianCalendar getCreateTime() {
      return this.createTime;
   }

   public void setCreateTime(XMLGregorianCalendar var1) {
      this.createTime = var1;
   }
}
