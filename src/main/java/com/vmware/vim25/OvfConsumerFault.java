package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "OvfConsumerFault",
   propOrder = {"errorKey", "message", "params"}
)
public class OvfConsumerFault extends OvfConsumerCallbackFault {
   @XmlElement(
      required = true
   )
   protected String errorKey;
   @XmlElement(
      required = true
   )
   protected String message;
   protected List<KeyValue> params;

   public String getErrorKey() {
      return this.errorKey;
   }

   public void setErrorKey(String var1) {
      this.errorKey = var1;
   }

   public String getMessage() {
      return this.message;
   }

   public void setMessage(String var1) {
      this.message = var1;
   }

   public List<KeyValue> getParams() {
      if (this.params == null) {
         this.params = new ArrayList();
      }

      return this.params;
   }
}
