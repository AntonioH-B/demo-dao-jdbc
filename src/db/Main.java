
package db;

import model.dao.DaoFactory;
import model.dao.DepartmentDao;
import model.dao.SellerDao;
import model.entities.Department;
import model.entities.Seller;

import java.text.ParseException;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws ParseException {

        SellerDao sellerDao = DaoFactory.createSellerDao();
        DepartmentDao departmentDao = DaoFactory.createDepartmentDao();

        // SELLER TESTS

        System.out.println("==== TEST 1: seller findById ====");

        Seller seller = sellerDao.findById(3);
        System.out.println(seller);

        System.out.println("\n==== TEST 2: seller findByDepartment ====");

        List<Seller> list = sellerDao.findByDepartment(
                new Department(2, null)
        );

        for (Seller obj : list) {
            System.out.println(obj);
        }

        System.out.println("\n==== TEST 3: seller findAll ====");

        list = sellerDao.findAll();

        for (Seller obj : list) {
            System.out.println(obj);
        }

        System.out.println("\n==== TEST 4: seller insert ====");

        Seller newSeller = new Seller(
                null,
                "Greg",
                "Greg@gmail.com",
                new Date(),
                4000.0,
                new Department(1, null)
        );

        sellerDao.insert(newSeller);

        System.out.println("Inserted! New id = " + newSeller.getId());

        System.out.println("\n==== TEST 5: seller update ====");

        seller = sellerDao.findById(1);

        if (seller != null) {
            seller.setName("Martha Wayne");
            sellerDao.update(seller);
            System.out.println("Update completed");
        } else {
            System.out.println("Seller not found");
        }

        System.out.println("\n==== TEST 6: seller delete ====");

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter id for delete test: ");
        int id = sc.nextInt();

        sellerDao.deleteById(id);

        System.out.println("Delete completed");

        // DEPARTMENT TESTS

        System.out.println("\n==== TEST 7: department insert ====");

        Department department = new Department(null, "Fridges");

        departmentDao.insert(department);

        System.out.println("Inserted! New id = " + department.getId());

        System.out.println("\n==== TEST 8: department findById ====");

        Department department1 = departmentDao.findById(2);
        System.out.println(department1);

        System.out.println("\n==== TEST 9: department findAll ====");

        List<Department> departmentList = departmentDao.findAll();

        for (Department obj : departmentList) {
            System.out.println(obj);
        }

        System.out.println("\n==== TEST 10: department update ====");

        Department departmentToUpdate = departmentDao.findById(2);

        if (departmentToUpdate != null) {
            departmentToUpdate.setName("Updated Department");
            departmentDao.update(departmentToUpdate);
            System.out.println("Update completed");
        } else {
            System.out.println("Department not found");
        }

        System.out.println("\n==== TEST 11: department delete ====");

        System.out.print("Enter department id for delete test: ");
        int departmentId = sc.nextInt();

        departmentDao.deleteById(departmentId);

        System.out.println("Delete completed");

        sc.close();
    }
}
