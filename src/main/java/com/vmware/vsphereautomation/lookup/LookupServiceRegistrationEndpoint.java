package com.vmware.vsphereautomation.lookup;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "LookupServiceRegistrationEndpoint",
   propOrder = {"url", "endpointType", "sslTrust", "endpointAttributes"}
)
public class LookupServiceRegistrationEndpoint extends DynamicData {
   @XmlElement(
      required = true
   )
   @XmlSchemaType(
      name = "anyURI"
   )
   protected String url;
   @XmlElement(
      required = true
   )
   protected LookupServiceRegistrationEndpointType endpointType;
   protected List<String> sslTrust;
   protected List<LookupServiceRegistrationAttribute> endpointAttributes;

   public String getUrl() {
      return this.url;
   }

   public void setUrl(String var1) {
      this.url = var1;
   }

   public LookupServiceRegistrationEndpointType getEndpointType() {
      return this.endpointType;
   }

   public void setEndpointType(LookupServiceRegistrationEndpointType var1) {
      this.endpointType = var1;
   }

   public List<String> getSslTrust() {
      if (this.sslTrust == null) {
         this.sslTrust = new ArrayList();
      }

      return this.sslTrust;
   }

   public List<LookupServiceRegistrationAttribute> getEndpointAttributes() {
      if (this.endpointAttributes == null) {
         this.endpointAttributes = new ArrayList();
      }

      return this.endpointAttributes;
   }
}
