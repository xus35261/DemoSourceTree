import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.function.BiConsumer;

/**
 * Demo2
 *
 * @author xzx
 * @version 2025/10/06 17:24
 */
public class Demo2 {
  public static void main(String[] args) {

    Map<String, Integer> hashMap = new HashMap<>();
    hashMap.put("age", 12);
    hashMap.put("sex", 1);
    hashMap.put("sex1", 1);

    Set<String> keys = hashMap.keySet();
    for (String key : keys) {
      System.out.println(key + "=" + hashMap.get(key));
    }

    Set<Entry<String, Integer>> entries = hashMap.entrySet();
    for (Entry<String, Integer> entry : entries) {
      System.out.println(entry);
      System.out.println(entry.getKey());
      System.out.println(entry.getValue());
    }

    hashMap.forEach(
        new BiConsumer<String, Integer>() {
          @Override
          public void accept(String s, Integer integer) {
            System.out.println(s + "--" + integer);
          }
        });
  }
}
