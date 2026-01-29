package edu.supmti.hadoop;

import java.io.IOException;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;

public class HadoopFileStatus {
    public static void main(String[] args) {
        // Vérification des arguments
        if (args.length < 3) {
            System.out.println("Usage: hadoop jar <jar> <chemin_dossier> <ancien_nom> <nouveau_nom>");
            System.exit(1);
        }

        String dossier = args[0];
        String ancienNom = args[1];
        String nouveauNom = args[2];

        Configuration conf = new Configuration();
        
        try {
            FileSystem fs = FileSystem.get(conf);
            
            // Construction des chemins dynamiques
            Path filepath = new Path(dossier, ancienNom);
            Path newPath = new Path(dossier, nouveauNom);

            if (!fs.exists(filepath)) {
                System.out.println("Erreur : Le fichier " + filepath + " n'existe pas !");
                System.exit(1);
            }

            FileStatus status = fs.getFileStatus(filepath);
            System.out.println("=== Infos : " + filepath.getName() + " ===");
            System.out.println("Taille : " + status.getLen());
            
            // Renommage
            if (fs.rename(filepath, newPath)) {
                System.out.println("Succès : Renommé de " + ancienNom + " vers " + nouveauNom);
            } else {
                System.out.println("Échec du renommage.");
            }
            
            fs.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}