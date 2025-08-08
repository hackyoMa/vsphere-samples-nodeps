package com.vmware.vapi.l10n;

import java.util.Locale;
import java.util.ResourceBundle;
import org.apache.commons.lang.Validate;

public class SimpleBundleProvider implements ResourceBundleProvider {
   private String baseName;

   public SimpleBundleProvider(String baseName) {
      Validate.notNull(baseName);
      this.baseName = baseName;
   }

   public ResourceBundle getResourceBundle(String msgId, Locale locale) {
      return ResourceBundle.getBundle(this.baseName, locale);
   }
}
