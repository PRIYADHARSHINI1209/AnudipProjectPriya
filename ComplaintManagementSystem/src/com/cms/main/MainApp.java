package com.cms.main;
import com.cms.dao.ComplaintDAO;
import com.cms.model.Complaint;

public class MainApp {

	public static void main(String[] args) {
		ComplaintDAO dao = new ComplaintDAO();

        
        Complaint c1 = new Complaint("Alice", "Internet not working");
        Complaint c2 = new Complaint("Bob", "Power issue");

        dao.addComplaint(c1);
        dao.addComplaint(c2);

        // View complaints
        System.out.println("\nAll Complaints:");
        dao.viewComplaints();

        // Delete complaint with ID 1
        System.out.println("\nDeleting Complaint with ID = 1");
        dao.deleteComplaint(1);

        // View again after deletion
        System.out.println("\nAfter Deletion:");
        dao.viewComplaints();

	}

}
