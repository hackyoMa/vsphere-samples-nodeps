package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "BaseConfigInfoFileBackingInfo",
   propOrder = {"filePath", "backingObjectId", "parent", "deltaSizeInMB"}
)
@XmlSeeAlso({BaseConfigInfoDiskFileBackingInfo.class, BaseConfigInfoRawDiskMappingBackingInfo.class})
public class BaseConfigInfoFileBackingInfo extends BaseConfigInfoBackingInfo {
   @XmlElement(
      required = true
   )
   protected String filePath;
   protected String backingObjectId;
   protected BaseConfigInfoFileBackingInfo parent;
   protected Long deltaSizeInMB;

   public String getFilePath() {
      return this.filePath;
   }

   public void setFilePath(String var1) {
      this.filePath = var1;
   }

   public String getBackingObjectId() {
      return this.backingObjectId;
   }

   public void setBackingObjectId(String var1) {
      this.backingObjectId = var1;
   }

   public BaseConfigInfoFileBackingInfo getParent() {
      return this.parent;
   }

   public void setParent(BaseConfigInfoFileBackingInfo var1) {
      this.parent = var1;
   }

   public Long getDeltaSizeInMB() {
      return this.deltaSizeInMB;
   }

   public void setDeltaSizeInMB(Long var1) {
      this.deltaSizeInMB = var1;
   }
}
