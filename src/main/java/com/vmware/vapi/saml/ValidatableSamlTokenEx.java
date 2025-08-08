package com.vmware.vapi.saml;

import java.util.List;

public interface ValidatableSamlTokenEx extends ValidatableSamlToken {
   IssuerNameId getIssuerNameId();

   List<ValidatableSamlTokenEx.TokenDelegateEx> getDelegationChainEx();

   public interface TokenDelegateEx extends SamlToken.TokenDelegate {
      SubjectNameId getSubjectNameId();
   }
}
