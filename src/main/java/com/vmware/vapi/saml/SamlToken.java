package com.vmware.vapi.saml;

import java.security.cert.X509Certificate;
import java.util.Date;
import java.util.List;
import java.util.Set;

public interface SamlToken extends XmlPresentable {
   Date getStartTime();

   Date getExpirationTime();

   boolean isRenewable();

   boolean isDelegable();

   ConfirmationType getConfirmationType();

   PrincipalId getSubject();

   SubjectNameId getSubjectNameId();

   String getId();

   List<SamlToken.TokenDelegate> getDelegationChain();

   Set<String> getAudience();

   X509Certificate getConfirmationCertificate();

   List<Advice> getAdvice();

   List<PrincipalId> getGroupList();

   boolean isSolution();

   boolean equals(Object var1);

   int hashCode();

   public interface TokenDelegate {
      PrincipalId getSubject();

      Date getDelegationDate();
   }
}
