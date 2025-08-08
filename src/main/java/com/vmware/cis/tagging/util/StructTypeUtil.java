package com.vmware.cis.tagging.util;

import com.vmware.cis.tagging.CategoryDefinitions;
import com.vmware.cis.tagging.StructDefinitions;
import com.vmware.cis.tagging.TagAssociationDefinitions;
import com.vmware.cis.tagging.TagDefinitions;
import com.vmware.vapi.bindings.type.StructType;
import java.util.Map;
import org.apache.commons.lang.Validate;

public final class StructTypeUtil {
   public static void populateCanonicalNameToStructTypeMap(Map<String, StructType> mapping) {
      Validate.notNull(mapping);
      add(mapping, "com.vmware.cis.tagging.category_model", StructDefinitions.categoryModel);
      add(mapping, "com.vmware.cis.tagging.tag_model", StructDefinitions.tagModel);
      add(mapping, "com.vmware.cis.tagging.category.create_spec", CategoryDefinitions.createSpec);
      add(mapping, "com.vmware.cis.tagging.category.update_spec", CategoryDefinitions.updateSpec);
      add(mapping, "com.vmware.cis.tagging.tag.create_spec", TagDefinitions.createSpec);
      add(mapping, "com.vmware.cis.tagging.tag.update_spec", TagDefinitions.updateSpec);
      add(mapping, "com.vmware.cis.tagging.tag_association.batch_result", TagAssociationDefinitions.batchResult);
      add(mapping, "com.vmware.cis.tagging.tag_association.tag_to_objects", TagAssociationDefinitions.tagToObjects);
      add(mapping, "com.vmware.cis.tagging.tag_association.object_to_tags", TagAssociationDefinitions.objectToTags);
   }

   private static void add(Map<String, StructType> mapping, String key, StructType structType) {
      if (mapping.containsKey(key)) {
         throw new IllegalArgumentException("Two structures with the same canonical name detected: " + key + ". Unable to populate the map.");
      } else {
         mapping.put(key, structType);
      }
   }
}
