package model;

import java.io.Serializable;
import javax.persistence.*;

/**
 * @author USER
 */
@Entity
@Table(name = "medicines")
public class MedecineModel implements Serializable {
    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "medicine_id")
    private int MedId;
    
    @Column(name = "medicine_name", nullable = false, length = 100)
    private String MedName;
    
    @Column(name = "medicine_price")
    private int MedPrice;
    
    @Column(name = "medicine_quantity")
    private int MedQty;
    
    @Column(name = "fabrication_date", length = 20)
    private String FabDate;
    
    @Column(name = "expiration_date", length = 20)
    private String ExpDate;
    
    @Column(name = "medicine_company", length = 100)
    private String MedComp;
    
    // Many-to-One relationship with Company
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id")
    private CompanyModel company;

    public MedecineModel() {}

    public MedecineModel(int MedId, String MedName, int MedPrice, int MedQty, String FabDate, String ExpDate, String MedComp) {
        this.MedId = MedId;
        this.MedName = MedName;
        this.MedPrice = MedPrice;
        this.MedQty = MedQty;
        this.FabDate = FabDate;
        this.ExpDate = ExpDate;
        this.MedComp = MedComp;
    }

    // Getters and Setters
    public int getMedId() { return MedId; }
    public void setMedId(int MedId) { this.MedId = MedId; }
    
    public String getMedName() { return MedName; }
    public void setMedName(String MedName) { this.MedName = MedName; }
    
    public int getMedPrice() { return MedPrice; }
    public void setMedPrice(int MedPrice) { this.MedPrice = MedPrice; }
    
    public int getMedQty() { return MedQty; }
    public void setMedQty(int MedQty) { this.MedQty = MedQty; }
    
    public String getFabDate() { return FabDate; }
    public void setFabDate(String FabDate) { this.FabDate = FabDate; }
    
    public String getExpDate() { return ExpDate; }
    public void setExpDate(String ExpDate) { this.ExpDate = ExpDate; }
    
    public String getMedComp() { return MedComp; }
    public void setMedComp(String MedComp) { this.MedComp = MedComp; }
    
    public CompanyModel getCompany() { return company; }
    public void setCompany(CompanyModel company) { this.company = company; }
}