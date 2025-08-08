package vmware.samples.tagging.helpers;

import com.vmware.cis.tagging.CategoryModel;
import com.vmware.cis.tagging.CategoryTypes;
import com.vmware.cis.tagging.TagTypes;
import java.util.HashSet;
import java.util.Set;

public class TaggingHelper {
   public static CategoryTypes.CreateSpec createTagCategorySpec(String name, String description, CategoryModel.Cardinality cardinality) {
      CategoryTypes.CreateSpec createSpec = new CategoryTypes.CreateSpec();
      createSpec.setName(name);
      createSpec.setDescription(description);
      createSpec.setCardinality(cardinality);
      Set<String> associableTypes = new HashSet();
      createSpec.setAssociableTypes(associableTypes);
      return createSpec;
   }

   public static TagTypes.CreateSpec createTagSpec(String name, String description, String categoryId) {
      TagTypes.CreateSpec createSpec = new TagTypes.CreateSpec();
      createSpec.setName(name);
      createSpec.setDescription(description);
      createSpec.setCategoryId(categoryId);
      return createSpec;
   }

   public static TagTypes.UpdateSpec updateTagSpec(String tagId, String description) {
      TagTypes.UpdateSpec updateSpec = new TagTypes.UpdateSpec();
      updateSpec.setDescription(description);
      return updateSpec;
   }
}
