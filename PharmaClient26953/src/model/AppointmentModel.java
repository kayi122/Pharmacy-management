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
//import javax.persistence.*;

/**
 * @author USER
 */
public class AppointmentModel implements Serializable {
    private static final long serialVersionUID = 1L;
    private int appointmentId;
    
    private String appointmentDate;
    
    private String appointmentTime;
    private String status; // SCHEDULED, COMPLETED, CANCELLED
    private String reason;

    private PatientModel patient;
    
    private DoctorModel doctor;

    public AppointmentModel() {}

    public AppointmentModel(String appointmentDate, String appointmentTime, String status, String reason) {
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
        this.status = status;
        this.reason = reason;
    }

    // Getters and Setters
    public int getAppointmentId() { return appointmentId; }
    public void setAppointmentId(int appointmentId) { this.appointmentId = appointmentId; }
    
    public String getAppointmentDate() { return appointmentDate; }
    public void setAppointmentDate(String appointmentDate) { this.appointmentDate = appointmentDate; }
    
    public String getAppointmentTime() { return appointmentTime; }
    public void setAppointmentTime(String appointmentTime) { this.appointmentTime = appointmentTime; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
    
    public PatientModel getPatient() { return patient; }
    public void setPatient(PatientModel patient) { this.patient = patient; }
    
    public DoctorModel getDoctor() { return doctor; }
    public void setDoctor(DoctorModel doctor) { this.doctor = doctor; }
}