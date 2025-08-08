package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VAppOvfSectionInfo",
   propOrder = {"key", "namespace", "type", "atEnvelopeLevel", "contents"}
)
public class VAppOvfSectionInfo extends DynamicData {
   protected Integer key;
   protected String namespace;
   protected String type;
   protected Boolean atEnvelopeLevel;
   protected String contents;

   public Integer getKey() {
      return this.key;
   }

   public void setKey(Integer var1) {
      this.key = var1;
   }

   public String getNamespace() {
      return this.namespace;
   }

   public void setNamespace(String var1) {
      this.namespace = var1;
   }

   public String getType() {
      return this.type;
   }

   public void setType(String var1) {
      this.type = var1;
   }

   public Boolean isAtEnvelopeLevel() {
      return this.atEnvelopeLevel;
   }

   public void setAtEnvelopeLevel(Boolean var1) {
      this.atEnvelopeLevel = var1;
   }

   public String getContents() {
      return this.contents;
   }

   public void setContents(String var1) {
      this.contents = var1;
   }
}
