package model.dao;

import database.DataBase;
import model.dao.model.dao.impl.SellerDaoJDBC;

public class DaoFactory {

    public static SellerDAO createSellerDAO() {
        return new SellerDaoJDBC(DataBase.getConnection());
    }

}
