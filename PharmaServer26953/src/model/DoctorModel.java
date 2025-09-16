package model;

import java.io.Serializable;
import javax.persistence.*;
import java.util.List;

/**
 * @author USER
 */
@Entity
@Table(name = "doctors")
public class DoctorModel implements Serializable {
    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "doctor_id")
    private int doctorId;
    
    @Column(name = "doctor_name", nullable = false, length = 100)
    private String doctorName;
    
    @Column(name = "specialization", length = 100)
    private String specialization;
    
    @Column(name = "doctor_phone", length = 15)
    private String doctorPhone;
    
    @Column(name = "doctor_email", length = 100)
    private String doctorEmail;
    
    @Column(name = "years_experience")
    private int yearsExperience;
    
    @Column(name = "consultation_fee")
    private double consultationFee;
    
    // One-to-Many relationship with appointments
    @OneToMany(mappedBy = "doctor", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<AppointmentModel> appointments;

    public DoctorModel() {}

    public DoctorModel(String doctorName, String specialization, String doctorPhone, String doctorEmail, int yearsExperience, double consultationFee) {
        this.doctorName = doctorName;
        this.specialization = specialization;
        this.doctorPhone = doctorPhone;
        this.doctorEmail = doctorEmail;
        this.yearsExperience = yearsExperience;
        this.consultationFee = consultationFee;
    }

    // Getters and Setters
    public int getDoctorId() { return doctorId; }
    public void setDoctorId(int doctorId) { this.doctorId = doctorId; }
    
    public String getDoctorName() { return doctorName; }
    public void setDoctorName(String doctorName) { this.doctorName = doctorName; }
    
    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }
    
    public String getDoctorPhone() { return doctorPhone; }
    public void setDoctorPhone(String doctorPhone) { this.doctorPhone = doctorPhone; }
    
    public String getDoctorEmail() { return doctorEmail; }
    public void setDoctorEmail(String doctorEmail) { this.doctorEmail = doctorEmail; }
    
    public int getYearsExperience() { return yearsExperience; }
    public void setYearsExperience(int yearsExperience) { this.yearsExperience = yearsExperience; }
    
    public double getConsultationFee() { return consultationFee; }
    public void setConsultationFee(double consultationFee) { this.consultationFee = consultationFee; }
    
    public List<AppointmentModel> getAppointments() { return appointments; }
    public void setAppointments(List<AppointmentModel> appointments) { this.appointments = appointments; }
}