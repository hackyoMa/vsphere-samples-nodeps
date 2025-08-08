package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostSubSpecification",
   propOrder = {"name", "createdTime", "data", "binaryData"}
)
public class HostSubSpecification extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String name;
   @XmlElement(
      required = true
   )
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar createdTime;
   @XmlElement(
      type = Byte.class
   )
   protected List<Byte> data;
   protected byte[] binaryData;

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public XMLGregorianCalendar getCreatedTime() {
      return this.createdTime;
   }

   public void setCreatedTime(XMLGregorianCalendar var1) {
      this.createdTime = var1;
   }

   public List<Byte> getData() {
      if (this.data == null) {
         this.data = new ArrayList();
      }

      return this.data;
   }

   public byte[] getBinaryData() {
      return this.binaryData;
   }

   public void setBinaryData(byte[] var1) {
      this.binaryData = var1;
   }
}
