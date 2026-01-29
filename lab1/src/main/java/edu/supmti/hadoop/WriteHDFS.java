package edu.supmti.hadoop;

import java.io.IOException;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;

public class WriteHDFS {
    public static void main(String[] args) {
        
        // On attend 2 arguments : le chemin du fichier et le message à écrire
        if (args.length < 2) {
            System.out.println("Usage: hadoop jar <jar> <chemin_fichier_sortie> <message>");
            System.exit(1);
        }

        String destination = args[0];
        String message = args[1];

        Configuration conf = new Configuration();

        try {
            FileSystem fs = FileSystem.get(conf);
            Path path = new Path(destination);

            // Vérifier si le fichier existe déjà pour ne pas l'écraser par erreur
            if (fs.exists(path)) {
                System.out.println("Attention : Le fichier " + destination + " existe déjà !");
                System.exit(1);
            }

            // Création du fichier
            System.out.println("Création du fichier en cours...");
            FSDataOutputStream outStream = fs.create(path);

            // Écriture des données
            outStream.writeUTF("Bonjour tout le monde !\n"); // Phrase fixe demandée par le TP
            outStream.writeUTF(message + "\n");             // Votre message personnalisé

            // Fermeture
            outStream.close();
            fs.close();
            
            System.out.println("Succès : Fichier créé avec succès sur HDFS !");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}