package in.anand.EncryptionSystem;

import javax.swing.filechooser.FileFilter;
import java.io.File;

public class SaveJavaFileFilter extends FileFilter {
    public boolean accept(File file) {
        if (file.getName().endsWith(".java")) return true;
        if (file.isDirectory()) return true;
        return false;
    }
    
    public String getDescription() {
        return "Java files (*.java)";
    }
}
