package com.vmware.vapi.saml;

import com.vmware.vapi.internal.saml.ValidateUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class Advice {
   private final String _source;
   private final List<Advice.AdviceAttribute> _attributes;

   public Advice(String source, List<Advice.AdviceAttribute> attributes) {
      ValidateUtil.validateNotNull(source, "Advice source");
      ValidateUtil.validateNotEmpty(attributes, "Advice attributes");
      this._source = source;
      this._attributes = Collections.unmodifiableList(attributes);
   }

   public String getSource() {
      return this._source;
   }

   public List<Advice.AdviceAttribute> getAttributes() {
      return this._attributes;
   }

   public int hashCode() {
      return this._source.hashCode() + this._attributes.hashCode();
   }

   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof Advice)) {
         return false;
      } else {
         Advice advice = (Advice)o;
         return this._source.equals(advice._source) && this._attributes.equals(advice._attributes);
      }
   }

   public static final class AdviceAttribute {
      private final String _name;
      private final String _friendlyName;
      private final List<String> _value;

      public AdviceAttribute(String name) {
         this(name, new ArrayList());
      }

      public AdviceAttribute(String name, List<String> value) {
         this(name, (String)null, value);
      }

      public AdviceAttribute(String name, String friendlyName, List<String> value) {
         ValidateUtil.validateNotNull(name, "Advice attribute name");
         ValidateUtil.validateNotNull(value, "Attribute values");
         this._name = name;
         this._friendlyName = friendlyName;
         this._value = Collections.unmodifiableList(value);
      }

      public String getName() {
         return this._name;
      }

      public String getFriendlyName() {
         return this._friendlyName;
      }

      public List<String> getValue() {
         return this._value;
      }

      public int hashCode() {
         return this._name.hashCode() + this._value.hashCode() + (this._friendlyName != null ? this._friendlyName.hashCode() : 0);
      }

      public boolean equals(Object o) {
         if (o == this) {
            return true;
         } else if (!(o instanceof Advice.AdviceAttribute)) {
            return false;
         } else {
            Advice.AdviceAttribute adviceAttribute = (Advice.AdviceAttribute)o;
            return this._name.equals(adviceAttribute._name) && this._value.equals(adviceAttribute._value) && (this._friendlyName == null && adviceAttribute._friendlyName == null || this._friendlyName != null && this._friendlyName.equals(adviceAttribute._friendlyName));
         }
      }
   }
}
