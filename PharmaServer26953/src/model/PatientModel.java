/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
//package model;

/**
 *
 * @author USER
 */
package model;

import java.io.Serializable;
import javax.persistence.*;
import java.util.List;

/**
 * @author USER
 */
@Entity
@Table(name = "patients")
public class PatientModel implements Serializable {
    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "patient_id")
    private int patientId;
    
    @Column(name = "patient_name", nullable = false, length = 100)
    private String patientName;
    
    @Column(name = "patient_age")
    private int patientAge;
    
    @Column(name = "patient_phone", length = 15)
    private String patientPhone;
    
    @Column(name = "patient_gender", length = 10)
    private String patientGender;
    
    @Column(name = "patient_address", length = 200)
    private String patientAddress;
    
    @Column(name = "emergency_contact", length = 15)
    private String emergencyContact;
    
    // One-to-Many relationship with appointments
    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<AppointmentModel> appointments;

    public PatientModel() {}

    public PatientModel(String patientName, int patientAge, String patientPhone, String patientGender, String patientAddress, String emergencyContact) {
        this.patientName = patientName;
        this.patientAge = patientAge;
        this.patientPhone = patientPhone;
        this.patientGender = patientGender;
        this.patientAddress = patientAddress;
        this.emergencyContact = emergencyContact;
    }

    // Getters and Setters
    public int getPatientId() { return patientId; }
    public void setPatientId(int patientId) { this.patientId = patientId; }
    
    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }
    
    public int getPatientAge() { return patientAge; }
    public void setPatientAge(int patientAge) { this.patientAge = patientAge; }
    
    public String getPatientPhone() { return patientPhone; }
    public void setPatientPhone(String patientPhone) { this.patientPhone = patientPhone; }
    
    public String getPatientGender() { return patientGender; }
    public void setPatientGender(String patientGender) { this.patientGender = patientGender; }
    
    public String getPatientAddress() { return patientAddress; }
    public void setPatientAddress(String patientAddress) { this.patientAddress = patientAddress; }
    
    public String getEmergencyContact() { return emergencyContact; }
    public void setEmergencyContact(String emergencyContact) { this.emergencyContact = emergencyContact; }
    
    public List<AppointmentModel> getAppointments() { return appointments; }
    public void setAppointments(List<AppointmentModel> appointments) { this.appointments = appointments; }
}