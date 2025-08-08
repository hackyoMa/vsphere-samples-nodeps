package com.vmware.vapi.security;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.vmware.vapi.internal.util.io.IoUtil;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import org.apache.commons.lang.Validate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class JsonAuthenticationConfig implements AuthenticationConfig {
   private static final Logger logger = LoggerFactory.getLogger(JsonAuthenticationConfig.class);
   private static final String AUTHENTICATION_SECTION_NAME = "authentication";
   private static final String PRODUCT_SECTION_NAME = "product";
   private static final String COMPONENT_SECTION_NAME = "component";
   private static final String SERVICES_SECTION_NAME = "services";
   private static final String PACKAGES_SECTION_NAME = "packages";
   private static final String OPERATIONS_SECTION_NAME = "operations";
   private static final String AUTHENTICATION_SCHEME_KEY = "authenticationScheme";
   private static final String SESSION_AWARE_TYPE_VALUE = "SessionAware";
   private static final String SCHEME_TYPE_KEY = "type";
   private static final String SCHEMES_SECTION = "schemes";
   private static final String LOAD_CONFIG_ERR_MSG = "Cannot load authentication config";
   private static final String FIND_CONFIG_ERR_MSG = "Cannot find authentication config file %s on the classpath";
   private Map<String, List<AuthenticationConfig.AuthnScheme>> ifaceRulesTable;
   private Map<String, List<AuthenticationConfig.AuthnScheme>> packageRulesTable;
   private Map<String, List<AuthenticationConfig.AuthnScheme>> operationRulesTable;

   public JsonAuthenticationConfig(String... resourceNames) {
      Validate.notNull(resourceNames);
      this.initRules(this.loadAndMergeConfig(resourceNames));
   }

   public JsonAuthenticationConfig(Reader... configReaders) {
      Validate.notNull(configReaders);
      this.initRules(this.loadAndMergeConfig(configReaders));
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

   private void initRules(JsonAuthenticationConfig.Rules rules) {
      this.ifaceRulesTable = Collections.unmodifiableMap(rules.ifaceTable);
      this.operationRulesTable = Collections.unmodifiableMap(rules.operationTable);
      this.packageRulesTable = Collections.unmodifiableMap(rules.packageTable);
   }

   private JsonAuthenticationConfig.Rules loadAndMergeConfig(String[] configs) {
      JsonAuthenticationConfig.Rules result = new JsonAuthenticationConfig.Rules();
      String[] arr$ = configs;
      int len$ = configs.length;

      for(int i$ = 0; i$ < len$; ++i$) {
         String config = arr$[i$];
         Validate.notNull(config);
         JsonAuthenticationConfig.Rules rules = this.loadConfig(config);
         result.mergeConfigs(rules);
      }

      return result;
   }

   private JsonAuthenticationConfig.Rules loadAndMergeConfig(Reader[] configs) {
      JsonAuthenticationConfig.Rules result = new JsonAuthenticationConfig.Rules();
      Reader[] arr$ = configs;
      int len$ = configs.length;

      for(int i$ = 0; i$ < len$; ++i$) {
         Reader config = arr$[i$];
         Validate.notNull(config);
         JsonAuthenticationConfig.Rules rules = this.loadConfig(config);
         result.mergeConfigs(rules);
      }

      return result;
   }

   private JsonAuthenticationConfig.Rules loadConfig(Reader configReader) {
      ObjectMapper mapper = new ObjectMapper();

      try {
         JsonNode rootNode = mapper.readTree(configReader);
         return this.constructAuthnMap(rootNode);
      } catch (IOException var4) {
         throw new RuntimeException("Cannot load authentication config", var4);
      }
   }

   private JsonAuthenticationConfig.Rules loadConfig(String authnConfig) {
      InputStreamReader configStream = new InputStreamReader(this.getInputStream(authnConfig));

      JsonAuthenticationConfig.Rules var3;
      try {
         var3 = this.loadConfig((Reader)configStream);
      } finally {
         IoUtil.silentClose(configStream);
      }

      return var3;
   }

   private JsonAuthenticationConfig.Rules constructAuthnMap(JsonNode rootNode) {
      assert rootNode != null;

      JsonNode authnNode = rootNode.get("authentication");
      JsonNode componentNode = authnNode.get("component");
      if (componentNode == null) {
         componentNode = authnNode.get("product");
      }

      assert componentNode != null;

      Map<String, AuthenticationConfig.AuthnScheme> schemes = this.loadSchemes(componentNode);
      JsonAuthenticationConfig.Rules rules = new JsonAuthenticationConfig.Rules();
      rules.packageTable = this.loadConfigSection(componentNode.get("packages"), schemes);
      rules.ifaceTable = this.loadConfigSection(componentNode.get("services"), schemes);
      rules.operationTable = this.loadConfigSection(componentNode.get("operations"), schemes);
      return rules;
   }

   private Map<String, AuthenticationConfig.AuthnScheme> loadSchemes(JsonNode componentNode) {
      Map<String, AuthenticationConfig.AuthnScheme> result = new HashMap();
      JsonNode schemesNode = componentNode.get("schemes");
      if (schemesNode == null) {
         logger.debug("No 'schemes' node found");
         return result;
      } else {
         Iterator schemesIterator = schemesNode.fields();

         while(schemesIterator.hasNext()) {
            Entry<String, JsonNode> scheme = (Entry)schemesIterator.next();
            logger.debug("Parsing authentication scheme: {}", scheme.getKey());
            result.put(scheme.getKey(), this.createAuthnScheme((JsonNode)scheme.getValue()));
         }

         return result;
      }
   }

   private AuthenticationConfig.AuthnScheme createAuthnScheme(JsonNode node) {
      assert node != null;

      List<String> schemes = new ArrayList();
      JsonNode type = node.findValue("type");
      Validate.notNull(type);
      if (type.textValue().equalsIgnoreCase("SessionAware")) {
         schemes.add("com.vmware.vapi.std.security.session_id");
      }

      JsonNode scheme = node.get("authenticationScheme");
      Validate.notNull(scheme);
      if (!scheme.textValue().trim().isEmpty()) {
         schemes.add(scheme.textValue());
      }

      return new AuthenticationConfig.AuthnScheme(schemes);
   }

   private Map<String, List<AuthenticationConfig.AuthnScheme>> loadConfigSection(JsonNode rootNode, Map<String, AuthenticationConfig.AuthnScheme> schemes) {
      assert rootNode != null && schemes != null;

      Map<String, List<AuthenticationConfig.AuthnScheme>> result = new HashMap();
      Iterator rules = rootNode.fields();

      while(rules.hasNext()) {
         Entry<String, JsonNode> rule = (Entry)rules.next();
         JsonNode schemeListNode = (JsonNode)rule.getValue();
         Validate.isTrue(schemeListNode.isArray());
         List<AuthenticationConfig.AuthnScheme> schemeList = new ArrayList();
         Iterator i$ = schemeListNode.iterator();

         while(i$.hasNext()) {
            JsonNode schemeName = (JsonNode)i$.next();
            AuthenticationConfig.AuthnScheme scheme = (AuthenticationConfig.AuthnScheme)schemes.get(schemeName.asText());
            if (scheme == null) {
               throw new RuntimeException("Unknown scheme name found " + schemeName);
            }

            schemeList.add(scheme);
         }

         result.put(rule.getKey(), schemeList);
      }

      return result;
   }

   private InputStream getInputStream(String resourceName) {
      InputStream result = null;
      result = this.getInputStream(resourceName, Thread.currentThread().getContextClassLoader());
      if (result != null) {
         return result;
      } else {
         result = this.getInputStream(resourceName, this.getClass().getClassLoader());
         if (result != null) {
            return result;
         } else {
            result = this.getClass().getResourceAsStream(resourceName);
            if (result != null) {
               return result;
            } else {
               throw new RuntimeException(String.format("Cannot find authentication config file %s on the classpath", resourceName));
            }
         }
      }
   }

   private InputStream getInputStream(String resourceName, ClassLoader cl) {
      return cl != null ? cl.getResourceAsStream(resourceName) : null;
   }

   private final class Rules {
      private Map<String, List<AuthenticationConfig.AuthnScheme>> ifaceTable;
      private Map<String, List<AuthenticationConfig.AuthnScheme>> packageTable;
      private Map<String, List<AuthenticationConfig.AuthnScheme>> operationTable;

      private Rules() {
         this.ifaceTable = new HashMap();
         this.packageTable = new HashMap();
         this.operationTable = new HashMap();
      }

      public void mergeConfigs(JsonAuthenticationConfig.Rules rules) {
         this.mergeRules(this.ifaceTable, rules.ifaceTable);
         this.mergeRules(this.operationTable, rules.operationTable);
         this.mergeRules(this.packageTable, rules.packageTable);
      }

      private void mergeRules(Map<String, List<AuthenticationConfig.AuthnScheme>> baseRules, Map<String, List<AuthenticationConfig.AuthnScheme>> newRules) {
         Iterator i$ = newRules.keySet().iterator();

         while(i$.hasNext()) {
            String entity = (String)i$.next();
            if (baseRules.containsKey(entity) && !((List)baseRules.get(entity)).equals(newRules.get(entity))) {
               String mergeErrMsg = String.format("Merge conflict for entity %s", entity);
               JsonAuthenticationConfig.logger.warn(mergeErrMsg);
               throw new RuntimeException(mergeErrMsg);
            }

            baseRules.put(entity, newRules.get(entity));
         }

      }

      // $FF: synthetic method
      Rules(Object x1) {
         this();
      }
   }
}
