package edu.supmti.hadoop;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;
public class ReadHDFS {
    
    public static void main(String[] args) throws IOException {
        // Vérification des paramètres
        if (args.length < 1) {
            System.out.println("Usage: ReadHDFS <chemin_fichier_hdfs>");
            System.out.println("Exemple: ReadHDFS /user/root/purchases.txt");
            System.out.println("Exemple: ReadHDFS ./purchases.txt");
            System.exit(1);
        }

        String filePath = args[0];
        Configuration conf = new Configuration();
        FileSystem fs = null;
        FSDataInputStream inStream = null;
        BufferedReader br = null;
        
        try {
            fs = FileSystem.get(conf);
            Path hdfsPath = new Path(filePath);
            
            // Vérifier si le fichier existe
            if (!fs.exists(hdfsPath)) {
                System.out.println("ERREUR: Le fichier n'existe pas: " + filePath);
                System.exit(1);
            }
            
            // Obtenir les informations du fichier
            FileStatus fileStatus = fs.getFileStatus(hdfsPath);
            System.out.println("=== LECTURE DU FICHIER HDFS ===");
            System.out.println("Fichier: " + filePath);
            System.out.println("Taille: " + fileStatus.getLen() + " bytes");
            System.out.println("--------------------------------");
            
            // Lire le fichier
            inStream = fs.open(hdfsPath);
            InputStreamReader isr = new InputStreamReader(inStream);
            br = new BufferedReader(isr);
            
            String line = null;
            int lineNumber = 0;
            
            // Lire tout le fichier ligne par ligne
            while((line = br.readLine()) != null) {
                lineNumber++;
                System.out.println("Ligne " + lineNumber + ": " + line);
            }
            
            System.out.println("--------------------------------");
            System.out.println("LECTURE TERMINÉE - " + lineNumber + " lignes lues");
            
        } catch (IOException e) {
            System.err.println("Erreur lors de la lecture du fichier:");
            e.printStackTrace();
        } finally {
            // Fermeture propre des ressources
            if (br != null) {
                try {
                    br.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            if (inStream != null) {
                try {
                    inStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            if (fs != null) {
                try {
                    fs.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}