package com.vmware.vapi.saml;

import com.vmware.vapi.internal.saml.ValidateUtil;
import com.vmware.vapi.saml.exception.SsoException;
import com.vmware.vapi.saml.exception.SsoRuntimeException;
import java.util.Arrays;
import java.util.IllegalFormatException;
import java.util.Locale;
import java.util.ResourceBundle;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BundleMessageSource {
   private static final String BASE_NAME = "com.vmware.vapi.internal.saml.messages.Messages";
   private final Logger _log = LoggerFactory.getLogger(BundleMessageSource.class);
   private final ResourceBundle _messages;

   public BundleMessageSource(Locale locale) {
      this._messages = ResourceBundle.getBundle("com.vmware.vapi.internal.saml.messages.Messages", locale);
   }

   public String get(BundleMessageSource.Key key) {
      ValidateUtil.validateNotNull(key, "key");
      return this._messages.getString(key._bundleKey);
   }

   public String createMessage(SsoException e) {
      return this.createMessage(e.getMessageKey(), e.getMessageDetails(), e.getMessage());
   }

   public String createMessage(SsoRuntimeException e) {
      return this.createMessage(e.getMessageKey(), e.getMessageDetails(), e.getMessage());
   }

   String createMessage(BundleMessageSource.Key messageKey, Object[] details, String fallbackMessage) {
      if (messageKey == null) {
         return fallbackMessage;
      } else {
         Object[] localizedDetails = new Object[details != null ? details.length : 0];

         for(int i = 0; i < localizedDetails.length; ++i) {
            if (details[i] instanceof BundleMessageSource.Key) {
               localizedDetails[i] = this.get((BundleMessageSource.Key)details[i]);
            } else {
               localizedDetails[i] = details[i];
            }
         }

         try {
            return String.format(this.get(messageKey), localizedDetails);
         } catch (IllegalFormatException var7) {
            String roughMessage = this.get(messageKey) + " " + Arrays.asList(localizedDetails);
            this._log.warn("Failed to create valid message for localized pattern&params: " + roughMessage);
            return roughMessage;
         }
      }
   }

   public Locale getLocale() {
      return this._messages.getLocale();
   }

   public static enum Key {
      MALFORMED_SAML_TOKEN("malformedSamlToken"),
      INVALID_SAML_TOKEN("invalidSamlToken"),
      INVALID_CREDENTIALS("invalidCredentials"),
      INVALID_REQUESTED_TIME_RANGE("invalidRequestedTimeRange"),
      RENEW_NEEDED("renewNeeded"),
      POTENITAL_TAMPERING_OF_REQUEST("potenitalTamperingOfRequest"),
      REQUEST_EXPIRED("requestExpired"),
      SIGNATURE_VALIDATION_FAULT("signatureValidationFault"),
      UNEXPECTED_SERVER_ERROR("unexpectedServerError"),
      TIME_SYNCHRONIZATION_ERROR("timeSynchronizationError"),
      UNEXPECTED_RESPONSE_FORMAT("unexpectedResponseFormat"),
      INTERNAL_CLIENT_ERROR("internalClientError"),
      BAD_SERVER_SSL_CERTIFICATE("serverSslCertficateIsNotTrusted"),
      FAILED_TO_CONNECT_TO_SERVER("failedToConnectToServer"),
      ACCOUNT_LOCKED("accountLocked"),
      EXPIRED_PASSWORD("expiredPassword"),
      REQUEST_AFFECTED_BY_TIME_SKEW("requestAffectedByTimeSkew"),
      INVALID_REQUEST("invalidRequest"),
      PARSER_ERROR("serializationError"),
      FAILED_TO_SIGN_REQUEST("failedToSignRequest");

      private final String _bundleKey;

      private Key(String bundleKey) {
         this._bundleKey = bundleKey;
      }
   }
}
