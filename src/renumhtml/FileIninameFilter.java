package renumhtml;

import java.io.File;
import java.io.FilenameFilter;

/**
 *
 * @author User
 */
public class FileIninameFilter implements FilenameFilter {
    private String sIni;
    
    public void setIniName(String ini) {
        sIni = ini;
    }
    
    @Override
    public boolean accept(File dir, String name) {
        return name.startsWith(sIni);
    }
    
}
