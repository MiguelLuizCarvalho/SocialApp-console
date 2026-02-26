package SocialApp.model;
import SocialApp.service.idSearch;

import java.util.ArrayList;
import java.util.Collection;

public class User {
    public static class Conta {
        public String nome;
        public String email;
        public int id;

        public ArrayList<Integer> followers = new ArrayList<>();

        public ArrayList<Integer> getSeguidoresQuantity() {
            return followers;
        }

        public Conta(String nome, String email, int id) {
            this.nome = nome;
            this.email = email;
            this.id = id;
        }
    }
}
