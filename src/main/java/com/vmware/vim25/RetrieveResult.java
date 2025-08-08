package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "RetrieveResult",
   propOrder = {"token", "objects"}
)
public class RetrieveResult extends DynamicData {
   protected String token;
   @XmlElement(
      required = true
   )
   protected List<ObjectContent> objects;

   public String getToken() {
      return this.token;
   }

   public void setToken(String var1) {
      this.token = var1;
   }

   public List<ObjectContent> getObjects() {
      if (this.objects == null) {
         this.objects = new ArrayList();
      }

      return this.objects;
   }
}
