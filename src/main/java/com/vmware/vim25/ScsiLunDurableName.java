package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ScsiLunDurableName",
   propOrder = {"namespace", "namespaceId", "data"}
)
public class ScsiLunDurableName extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String namespace;
   protected byte namespaceId;
   @XmlElement(
      type = Byte.class
   )
   protected List<Byte> data;

   public String getNamespace() {
      return this.namespace;
   }

   public void setNamespace(String var1) {
      this.namespace = var1;
   }

   public byte getNamespaceId() {
      return this.namespaceId;
   }

   public void setNamespaceId(byte var1) {
      this.namespaceId = var1;
   }

   public List<Byte> getData() {
      if (this.data == null) {
         this.data = new ArrayList();
      }

      return this.data;
   }
}
