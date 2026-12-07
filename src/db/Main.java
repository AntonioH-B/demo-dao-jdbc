package db;

import model.dao.DaoFactory;
import model.dao.DepartmentDao;
import model.dao.SellerDao;
import model.entities.Department;
import model.entities.Seller;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws ParseException {

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        SellerDao sellerDao = DaoFactory.createSellerDao();
        DepartmentDao departmentDao = DaoFactory.createDepartmentDao();

        IO.println("==== TEST 1: seller finById ====");

        Seller seller = sellerDao.findById(3);
        IO.println(seller);

        IO.println("\n==== TEST 2: seller finByDepartment ====");
        List<Seller> list = sellerDao.findByDepartment(new Department(2, null));
        for (Seller obj : list) {
            IO.println(obj);
        }

        IO.println("\n==== TEST 3: seller findAll ====");
        list = sellerDao.findAll();
        for (Seller obj : list) {
            IO.println(obj);
        }

        IO.println("\n==== TEST 4: seller insert ====");
        Seller newSeller = new Seller(null, "Greg", "Greg@gmail.com", new Date(), 4000.0, new Department(1, null));
        sellerDao.insert(newSeller);
        IO.println("Inserted! New id = " + newSeller.getId());

        IO.println("\n==== TEST 5: seller update ====");
        seller = sellerDao.findById(1);
        seller.setName("Martha Waine");
        sellerDao.update(seller);
        IO.println("Update completed");

        IO.println("\n==== TEST 6: seller delete ====");
        Scanner sc = new Scanner(System.in);
        IO.println("Enter id for delete test");
        int i = sc.nextInt();
        sellerDao.deleteById(i);
        IO.println("Delete completed");
        sc.close();

        IO.println("\n==== TEST 1: department insert ====");
        Department department = new Department(null, "Fridges");
        departmentDao.insert(department);
        IO.println("Inserted! New id = " + department.getId());


    }
}