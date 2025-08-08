package com.vmware.vapi.security;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.apache.commons.lang.Validate;
import org.ini4j.Ini;
import org.ini4j.InvalidFileFormatException;
import org.ini4j.Profile.Section;

public final class IniFileAuthenticationConfig implements AuthenticationConfig {
   private static final String SERVICES_SECTION_NAME = "services";
   private static final String PACKAGES_SECTION_NAME = "packages";
   private static final String OPERATIONS_SECTION_NAME = "operations";
   private static final String AUTHENTICATION_SCHEME_KEY = "AuthenticationScheme";
   private static final String SESSIONFULL_TYPE_VALUE = "SessionFull";
   private static final String SCHEME_TYPE_KEY = "Type";
   private static final String SCHEME_PREFIX = "Scheme";
   private static final String LOAD_CONFIG_ERR_MSG = "Cannot load authentication config";
   private Map<String, List<AuthenticationConfig.AuthnScheme>> ifaceRulesTable;
   private Map<String, List<AuthenticationConfig.AuthnScheme>> packageRulesTable;
   private Map<String, List<AuthenticationConfig.AuthnScheme>> operationRulesTable;

   public IniFileAuthenticationConfig(String configFilename) {
      Validate.notEmpty(configFilename);
      this.loadConfig(configFilename);
   }

   public Map<String, List<AuthenticationConfig.AuthnScheme>> getPackageAuthenticationRules() {
      return this.packageRulesTable;
   }

   public Map<String, List<AuthenticationConfig.AuthnScheme>> getIFaceAuthenticationRules() {
      return this.ifaceRulesTable;
   }

   public Map<String, List<AuthenticationConfig.AuthnScheme>> getOperationAuthenticationRules() {
      return this.operationRulesTable;
   }

   private void loadConfig(String authnConfig) {
      assert authnConfig != null;

      InputStream iniStream = AuthenticationFilter.class.getResourceAsStream(authnConfig);

      try {
         Ini config = new Ini(iniStream);
         this.constructAuthnMap(config);
      } catch (InvalidFileFormatException var12) {
         throw new IllegalArgumentException("Invalid authentication config file format", var12);
      } catch (IOException var13) {
         throw new RuntimeException("Cannot load authentication config", var13);
      } finally {
         try {
            iniStream.close();
         } catch (IOException var11) {
            throw new RuntimeException("Cannot load authentication config", var11);
         }
      }

   }

   private void constructAuthnMap(Ini config) {
      assert config != null;

      Map<String, AuthenticationConfig.AuthnScheme> schemes = this.loadSchemes(config);
      this.packageRulesTable = Collections.unmodifiableMap(this.loadConfigSection(config, schemes, "packages"));
      this.ifaceRulesTable = Collections.unmodifiableMap(this.loadConfigSection(config, schemes, "services"));
      this.operationRulesTable = Collections.unmodifiableMap(this.loadConfigSection(config, schemes, "operations"));
   }

   private Map<String, AuthenticationConfig.AuthnScheme> loadSchemes(Ini config) {
      assert config != null;

      Map<String, AuthenticationConfig.AuthnScheme> schemeList = new HashMap();
      Iterator i$ = config.keySet().iterator();

      while(i$.hasNext()) {
         String sectionName = (String)i$.next();
         if (sectionName.startsWith("Scheme")) {
            List<String> schemes = new ArrayList();
            Section section = (Section)config.get(sectionName);
            String schemeType = (String)section.get("Type");
            Validate.notNull(schemeType);
            if (schemeType.trim().equalsIgnoreCase("SessionFull")) {
               schemes.add("com.vmware.vapi.std.security.session_id");
            }

            String scheme = (String)section.get("AuthenticationScheme");
            Validate.notNull(scheme);
            if (!scheme.trim().isEmpty()) {
               schemes.add(scheme);
            }

            schemeList.put(sectionName, new AuthenticationConfig.AuthnScheme(schemes));
         }
      }

      return schemeList;
   }

   private Map<String, List<AuthenticationConfig.AuthnScheme>> loadConfigSection(Ini config, Map<String, AuthenticationConfig.AuthnScheme> schemes, String sectionName) {
      assert config != null && schemes != null;

      Map<String, List<AuthenticationConfig.AuthnScheme>> result = new HashMap();
      Iterator i$ = config.keySet().iterator();

      while(true) {
         String currentSectionName;
         do {
            if (!i$.hasNext()) {
               return result;
            }

            currentSectionName = (String)i$.next();
         } while(!currentSectionName.trim().equalsIgnoreCase(sectionName));

         Section section = (Section)config.get(currentSectionName);

         String ifaceName;
         ArrayList schemeList;
         for(Iterator i1$ = section.keySet().iterator(); i1$.hasNext(); result.put(ifaceName.trim().toLowerCase(Locale.ENGLISH), schemeList)) {
            ifaceName = (String)i1$.next();
            String schemeListString = (String)section.get(ifaceName);
            Validate.notNull(schemeListString);
            schemeList = new ArrayList();
            if (!schemeListString.trim().isEmpty()) {
               this.parseSchemeList(schemes, schemeListString, schemeList);
            }
         }
      }
   }

   private void parseSchemeList(Map<String, AuthenticationConfig.AuthnScheme> schemes, String schemeListString, List<AuthenticationConfig.AuthnScheme> schemeList) {
      String[] arr$ = schemeListString.split(",");
      int len$ = arr$.length;

      for(int i$ = 0; i$ < len$; ++i$) {
         String schemeName = arr$[i$];
         AuthenticationConfig.AuthnScheme scheme = (AuthenticationConfig.AuthnScheme)schemes.get(schemeName.trim());
         if (scheme == null) {
            throw new RuntimeException("Unknown scheme name found " + schemeName);
         }

         schemeList.add(scheme);
      }

   }
}
