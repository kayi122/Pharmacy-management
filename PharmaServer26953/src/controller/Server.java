package controller;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import service.impl.AgentServiceImpl;
import service.impl.CompanyServiceImpl;
import service.impl.MedecineServiceImpl;
import service.impl.PatientServiceImpl;
import service.impl.DoctorServiceImpl;
import service.impl.AppointmentServiceImpl;

/**
 * @author USER
 */
public class Server {
    public static void main(String[] args) {
        try {
            System.setProperty("java.rmi.server.hostname", "127.0.0.1");
            Registry theRegistry = LocateRegistry.createRegistry(6000);
            
            // Bind all service implementations for Hospital Management System
            theRegistry.rebind("agent", new AgentServiceImpl());
            theRegistry.rebind("company", new CompanyServiceImpl());
            theRegistry.rebind("medicine", new MedecineServiceImpl());
            theRegistry.rebind("patient", new PatientServiceImpl());
            theRegistry.rebind("doctor", new DoctorServiceImpl());
            theRegistry.rebind("appointment", new AppointmentServiceImpl());
            
            System.out.println("===================================================");
            System.out.println("  Hospital Management System Server Started");
            System.out.println("===================================================");
            System.out.println("Server is running on port 6000");
            System.out.println("Server hostname: 127.0.0.1");
            System.out.println("Available services:");
            System.out.println("  - agent      : Agent management operations");
            System.out.println("  - company    : Company management operations");
            System.out.println("  - medicine   : Medicine management operations");
            System.out.println("  - patient    : Patient management operations");
            System.out.println("  - doctor     : Doctor management operations");
            System.out.println("  - appointment: Appointment management operations");
            System.out.println("===================================================");
            System.out.println("Server is ready to accept client connections...");
            
            // Keep the server running
            Thread.currentThread().join();
        } catch (Exception ex) {
            System.out.println("===================================================");
            System.out.println("  SERVER INITIALIZATION ERROR");
            System.out.println("===================================================");
            System.out.println("Error: " + ex.getMessage());
            System.out.println("Stack trace:");
            ex.printStackTrace();
            System.out.println("===================================================");
            System.out.println("Please check:");
            System.out.println("1. Port 6000 is not already in use");
            System.out.println("2. Database connection is properly configured");
            System.out.println("3. Hibernate configuration is correct");
            System.out.println("4. All required JAR files are in classpath");
            System.out.println("===================================================");
        }
    }
}