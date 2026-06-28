package plugins;

import java.io.File;
import java.lang.reflect.Modifier;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

//Factory class to discover plugins in /plugins and makes one Instance of non-abstract class
public class PluginFactory {

    private static final String PACKAGE = "plugins";

    public static List<Plugin> discoverPlugins() {
        List<Plugin> result = new ArrayList<>();
        try {
            String path = PACKAGE.replace('.', '/');
            URL url = PluginFactory.class.getClassLoader().getResource(path);
            if (url == null) return result;

            File dir = new File(url.toURI());
            File[] files = dir.listFiles((d, name) -> name.endsWith(".class") && !name.contains("$"));
            if (files == null) return result;

            for (File f : files) {
                String simpleName = f.getName().replace(".class", "");
                Plugin p = createPlugin(simpleName);
                if (p != null) result.add(p);
            }
        } catch (Exception _) {
        }

        return result;
    }

    public static Plugin createPlugin(String simpleName) {
        try {
            Class<?> clazz = Class.forName(PACKAGE + "." + simpleName);


            if (!Plugin.class.isAssignableFrom(clazz)){
                return null;
            }
            if (clazz.isInterface()){
                return null;
            }
            if (Modifier.isAbstract(clazz.getModifiers())){
                return null;
            }

            return (Plugin) clazz.getDeclaredConstructor().newInstance();
        } catch (Exception _) {
        }
        return null;
    }
}
