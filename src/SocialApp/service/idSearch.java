package SocialApp.service;
import SocialApp.model.User;

import java.util.ArrayList;


public class idSearch {
    public static User.Conta buscarPorId(ArrayList<User.Conta> idList, int idProcurando) {
        for (User.Conta conta : idList) {
            if (conta.id == idProcurando) {
                return conta;
            }
        }
        return null;
    }
}
