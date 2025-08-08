package com.vmware.vapi.internal.saml;

import com.vmware.vapi.internal.saml.exception.ParserException;
import com.vmware.vapi.saml.PrincipalId;
import java.util.regex.Pattern;

public final class PrincipalIdParser {
   public static PrincipalId parseUpn(String upn) throws ParserException {
      ValidateUtil.validateNotEmpty(upn, "upn");
      String[] parts = splitInTwo(upn, '@');
      return new PrincipalId(parts[0], parts[1]);
   }

   public static PrincipalId parseGroupId(String groupId) throws ParserException {
      ValidateUtil.validateNotEmpty(groupId, "groupId");
      PrincipalId group;
      String[] parts;
      if (groupId.contains("\\")) {
         parts = splitInTwo(groupId, '\\');
         group = new PrincipalId(parts[1], parts[0]);
      } else {
         parts = splitInTwo(groupId, '/');
         group = new PrincipalId(parts[0], parts[1]);
      }

      return group;
   }

   private static String[] splitInTwo(String value, char separator) throws ParserException {
      Pattern splitter = Pattern.compile(Pattern.quote(String.valueOf(separator)));
      String[] split = splitter.split(value, 3);
      if (split.length == 2 && !split[0].isEmpty() && !split[1].isEmpty()) {
         return split;
      } else {
         throw new ParserException(String.format("Invalid principal value: `%s' (incorrect number of fields)", value));
      }
   }
}
