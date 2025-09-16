package model;

import java.io.Serializable;
import javax.persistence.*;
import java.util.List;

/**
 * @author USER
 */
@Entity
@Table(name = "companies")
public class CompanyModel implements Serializable {
    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "company_id")
    private int CompId;
    
    @Column(name = "company_name", nullable = false, length = 150)
    private String CompName;
    
    @Column(name = "company_address", length = 200)
    private String CompAddress;
    
    @Column(name = "company_phone", length = 15)
    private String CompPhone;
    
    @Column(name = "company_experience")
    private int CompExp;
    
    // One-to-Many relationship with Medicine
    @OneToMany(mappedBy = "company", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<MedecineModel> medicines;

    public CompanyModel() {}

    public CompanyModel(int CompId, String CompName, String CompAddress, String CompPhone, int CompExp) {
        this.CompId = CompId;
        this.CompName = CompName;
        this.CompAddress = CompAddress;
        this.CompPhone = CompPhone;
        this.CompExp = CompExp;
    }

    // Getters and Setters
    public int getCompId() { return CompId; }
    public void setCompId(int CompId) { this.CompId = CompId; }
    
    public String getCompName() { return CompName; }
    public void setCompName(String CompName) { this.CompName = CompName; }
    
    public String getCompAddress() { return CompAddress; }
    public void setCompAddress(String CompAddress) { this.CompAddress = CompAddress; }
    
    public String getCompPhone() { return CompPhone; }
    public void setCompPhone(String CompPhone) { this.CompPhone = CompPhone; }
    
    public int getCompExp() { return CompExp; }
    public void setCompExp(int CompExp) { this.CompExp = CompExp; }
    
    public List<MedecineModel> getMedicines() { return medicines; }
    public void setMedicines(List<MedecineModel> medicines) { this.medicines = medicines; }
}