package application;

import model.dao.DaoFactory;
import model.dao.SellerDAO;
import model.entities.Seller;


public class Program {

    public static void main(String[] args) {

        SellerDAO sellerDAO = DaoFactory.createSellerDAO();

        System.out.println("=== TESTE 1: Seller findById ===");
        Seller seller = sellerDAO.findById(7);
        System.out.println(seller);
    }

}
