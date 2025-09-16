package model;

import java.io.Serializable;
//import javax.persistence.*;
import java.util.List;

/**
 * @author USER
 */
public class CompanyModel implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private int CompId;
    private String CompName;
    private String CompAddress;
    private String CompPhone;
    private int CompExp;
    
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