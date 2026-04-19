package socket;

import java.io.*;
import java.net.*;
import java.sql.Connection;
import dao.*;
import model.*;

public class ClientHandler implements Runnable {
    private Socket socket;
    private Connection conn;

    public ClientHandler(Socket socket, Connection conn) {
        this.socket = socket;
        this.conn = conn;
    }

    @Override
    public void run() {
       
        try {
           
          ObjectInputStream in = new ObjectInputStream(socket.getInputStream());
        ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
            Request request = (Request) in.readObject();
            String action = request.getAction();
            Object data = request.getData();

            InscriptionDAO insDao = new InscriptionDAO(conn);
            PaiementDAO paieDao = new PaiementDAO(conn);
            NoteDAO noteDao = new NoteDAO(conn);
            EtudiantDAO etuDao = new EtudiantDAO(conn);
            AdminDAO loginDao = new AdminDAO(conn);
            ClasseDAO classeDao = new ClasseDAO(conn);      
            FormationDAO formationDao = new FormationDAO(conn); 
            
            switch (action) {
                case "LOGIN":
                    Admin adminData = (Admin) data;
                    out.writeObject(loginDao.checkLogin(adminData.getLogin(), adminData.getPassword()));
                    break;
                case "ADD_ETUDIANT":
                    out.writeObject(etuDao.save((Etudiant) data));
                    break;
                case "GET_ALL_ETUDIANTS":
                    out.writeObject(etuDao.findAll());
                    break;
                case "ADD_CLASSE":
                    out.writeObject(classeDao.save((Classe) data));
                    break;
                case "GET_ALL_CLASSES":
                    out.writeObject(classeDao.findAll());
                    break;
                case "ADD_FORMATION":
                    out.writeObject(formationDao.save((Formation) data));
                    break;
                case "GET_ALL_FORMATIONS":
                    out.writeObject(formationDao.findAll());
                    break;
                case "ADD_INSCRIPTION":
                    out.writeObject(insDao.save((Inscription) data));
                    break;
                case "GET_ALL_INSCRIPTIONS":
                    out.writeObject(insDao.findAll());
                    break;
                case "DELETE_INSCRIPTION": // CAS MANQUANT AJOUTÉ
                    try {
                        int idInsc = Integer.parseInt(String.valueOf(data));
                        out.writeObject(insDao.delete(idInsc));
                    } catch (Exception e) {
                        out.writeObject(false);
                    }
                    break;
                case "ADD_PAIEMENT":
                    out.writeObject(paieDao.save((Paiement) data));
                    break;
                case "GET_ALL_PAIEMENTS":
                    out.writeObject(paieDao.findAll());
                    break;
              case "ADD_NOTE":
                out.writeObject(noteDao.save((Note) data));
                    break;
              case "DELETE_NOTE":
                    try {
                        int idToDelete = Integer.parseInt(String.valueOf(data));
                        out.writeObject(noteDao.delete(idToDelete));
                    } catch (Exception e) {
                        out.writeObject(false);
                    }
                    break;

                
                case "UPDATE_NOTE":
                    try {
                        Note noteToUpdate = (Note) data;
                        
                        out.writeObject(noteDao.update(noteToUpdate)); 
                    } catch (Exception e) {
                        System.err.println("Erreur lors de l'UPDATE : " + e.getMessage());
                        out.writeObject(false);
                    }
                    break;

                case "GET_ALL_NOTES":
                    out.writeObject(noteDao.getAll());
                    break;
            }
            
            out.flush(); 

        } catch (Exception e) {
            System.err.println("Erreur ClientHandler : " + e.getMessage());
            e.printStackTrace();
        } finally {
            try { 
                if (socket != null && !socket.isClosed()) {
                    socket.close(); 
                }
            } catch (IOException e) { 
                e.printStackTrace(); 
            }
        }
    }
}