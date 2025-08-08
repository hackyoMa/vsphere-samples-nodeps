package com.vmware.vapi.saml;

import org.w3c.dom.Document;
import org.w3c.dom.Node;

public interface XmlPresentable {
   String toXml();

   Node importTo(Document var1);
}
