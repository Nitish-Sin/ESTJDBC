package ass;
import java.sql.*;
import java.util.*;

public class assess {
	public static void main(String[] args) {
		String url = "jdbc:oracle:thin:@localhost:1521:xe";
		String user = "Nitish_GG";
		String password = "root";

		Scanner sc = new Scanner(System.in);

		try {
			Connection con = DriverManager.getConnection(url, user, password);
			System.out.println("Connected to Database Successfully!\n");

			while (true) {
				System.out.println("MAIN MENU");
				System.out.println("1. Fetch Employee Data ");
				System.out.println("2. Product CRUD Operations ");
				System.out.println("3. Student Management ");
				System.out.println("4. Exit");
				System.out.print("Enter choice: ");
				int ch = sc.nextInt();

				switch (ch) {
					case 1 -> fetchEmployeeData(con);
					case 2 -> productCRUD(con, sc);
					case 3 -> studentManagement(con, sc);
					case 4 -> {
						System.out.println("Exiting...");
						sc.close();
						con.close();
						return;
					}
					default -> System.out.println("Invalid choice!\n");
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	static void fetchEmployeeData(Connection con) {
		try {
			System.out.println("\n--- EMPLOYEE TABLE DATA ---");
			Statement stmt = con.createStatement();
			ResultSet rs = stmt.executeQuery("SELECT * FROM employeez");
			System.out.println("EmpID\tName\tSalary");
			while (rs.next()) {
				System.out.println(rs.getInt("EmpID") + "\t" + rs.getString("Name") + "\t" + rs.getDouble("Salary"));
			}
			rs.close();
			stmt.close();
			System.out.println("----------------------------\n");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	static void productCRUD(Connection con, Scanner sc) {
		while (true) {
			System.out.println("\n--- PRODUCT CRUD MENU ---");
			System.out.println("1. Add Product");
			System.out.println("2. View Products");
			System.out.println("3. Update Product");
			System.out.println("4. Delete Product");
			System.out.println("5. Go Back");
			System.out.print("Enter choice: ");
			int ch = sc.nextInt();

			try {
				switch (ch) {
					case 1 -> addProduct(con, sc);
					case 2 -> viewProducts(con);
					case 3 -> updateProduct(con, sc);
					case 4 -> deleteProduct(con, sc);
					case 5 -> { return; }
					default -> System.out.println("Invalid choice!");
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

	static void addProduct(Connection con, Scanner sc) throws SQLException {
		System.out.print("Enter Product ID: ");
		int id = sc.nextInt();
		sc.nextLine();
		System.out.print("Enter Product Name: ");
		String name = sc.nextLine();
		System.out.print("Enter Price: ");
		double price = sc.nextDouble();
		System.out.print("Enter Quantity: ");
		int qty = sc.nextInt();

		String sql = "INSERT INTO Product VALUES (?, ?, ?, ?)";
		PreparedStatement ps = con.prepareStatement(sql);
		ps.setInt(1, id);
		ps.setString(2, name);
		ps.setDouble(3, price);
		ps.setInt(4, qty);
		ps.executeUpdate();
		System.out.println("✅ Product added!");
	}

	static void viewProducts(Connection con) throws SQLException {
		Statement stmt = con.createStatement();
		ResultSet rs = stmt.executeQuery("SELECT * FROM Product");
		System.out.println("ProductID\tProductName\tPrice\tQuantity");
		while (rs.next()) {
			System.out.printf("%d\t\t%s\t\t%.2f\t%d%n",
					rs.getInt(1), rs.getString(2), rs.getDouble(3), rs.getInt(4));
		}
	}

	static void updateProduct(Connection con, Scanner sc) throws SQLException {
		System.out.print("Enter Product ID to update: ");
		int id = sc.nextInt();
		System.out.print("Enter new price: ");
		double price = sc.nextDouble();
		System.out.print("Enter new quantity: ");
		int qty = sc.nextInt();

		String sql = "UPDATE Product SET Price=?, Quantity=? WHERE ProductID=?";
		PreparedStatement ps = con.prepareStatement(sql);
		ps.setDouble(1, price);
		ps.setInt(2, qty);
		ps.setInt(3, id);

		if (ps.executeUpdate() > 0)
			System.out.println("✅ Updated!");
		else
			System.out.println("❌ Not found!");
	}

	static void deleteProduct(Connection con, Scanner sc) throws SQLException {
		System.out.print("Enter Product ID to delete: ");
		int id = sc.nextInt();

		String sql = "DELETE FROM Product WHERE ProductID=?";
		PreparedStatement ps = con.prepareStatement(sql);
		ps.setInt(1, id);

		if (ps.executeUpdate() > 0)
			System.out.println("✅ Deleted!");
		else
			System.out.println("❌ Not found!");
	}

	static void studentManagement(Connection con, Scanner sc) {
		while (true) {
			System.out.println("\n--- STUDENT MANAGEMENT MENU ---");
			System.out.println("1. Add Student");
			System.out.println("2. View All Students");
			System.out.println("3. Update Student Marks");
			System.out.println("4. Delete Student");
			System.out.println("5. Go Back");
			System.out.print("Enter choice: ");
			int ch = sc.nextInt();

			try {
				switch (ch) {
					case 1 -> addStudent(con, sc);
					case 2 -> viewStudents(con);
					case 3 -> updateStudent(con, sc);
					case 4 -> deleteStudent(con, sc);
					case 5 -> { return; }
					default -> System.out.println("Invalid choice!");
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

	static void addStudent(Connection con, Scanner sc) throws SQLException {
		System.out.print("Enter Student ID: ");
		int id = sc.nextInt();
		sc.nextLine();
		System.out.print("Enter Name: ");
		String name = sc.nextLine();
		System.out.print("Enter Department: ");
		String dept = sc.nextLine();
		System.out.print("Enter Marks: ");
		double marks = sc.nextDouble();

		String sql = "INSERT INTO Student VALUES (?, ?, ?, ?)";
		PreparedStatement ps = con.prepareStatement(sql);
		ps.setInt(1, id);
		ps.setString(2, name);
		ps.setString(3, dept);
		ps.setDouble(4, marks);
		ps.executeUpdate();
		System.out.println("✅ Student added!");
	}

	static void viewStudents(Connection con) throws SQLException {
		Statement stmt = con.createStatement();
		ResultSet rs = stmt.executeQuery("SELECT * FROM Student");
		System.out.println("StudentID\tName\tDepartment\tMarks");
		while (rs.next()) {
			System.out.printf("%d\t\t%s\t\t%s\t\t%.2f%n",
					rs.getInt(1), rs.getString(2), rs.getString(3), rs.getDouble(4));
		}
	}

	static void updateStudent(Connection con, Scanner sc) throws SQLException {
		System.out.print("Enter Student ID: ");
		int id = sc.nextInt();
		System.out.print("Enter new Marks: ");
		double marks = sc.nextDouble();

		String sql = "UPDATE Student SET Marks=? WHERE StudentID=?";
		PreparedStatement ps = con.prepareStatement(sql);
		ps.setDouble(1, marks);
		ps.setInt(2, id);

		if (ps.executeUpdate() > 0)
			System.out.println("✅ Marks Updated!");
		else
			System.out.println("❌ Student not found!");
	}

	static void deleteStudent(Connection con, Scanner sc) throws SQLException {
		System.out.print("Enter Student ID: ");
		int id = sc.nextInt();

		String sql = "DELETE FROM Student WHERE StudentID=?";
		PreparedStatement ps = con.prepareStatement(sql);
		ps.setInt(1, id);

		if (ps.executeUpdate() > 0)
			System.out.println("✅ Student Deleted!");
		else
			System.out.println("❌ Student not found!");
	}
}