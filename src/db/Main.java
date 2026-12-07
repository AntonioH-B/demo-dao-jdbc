package db;

import model.dao.DaoFactory;
import model.dao.SellerDao;
import model.entities.Department;
import model.entities.Seller;

import java.text.ParseException;
import java.text.SimpleDateFormat;

public class Main {
    public static void main(String[] args) throws ParseException {

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        Department obj = new Department(1, "Books");
        IO.println(obj);

        SellerDao sellerDao = DaoFactory.createSellerDao();

        Seller seller = new Seller(1, "João", "Joao@gmail.com", sdf.parse("12/09/2000"), 3000.0, obj);
        IO.println(seller);

    }
}