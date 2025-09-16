package model;

import java.io.Serializable;
import javax.persistence.*;

/**
 * @author USER
 */
@Entity
@Table(name = "agents")
public class AgentModel implements Serializable {
    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "agent_id")
    private int Aid;
    
    @Column(name = "agent_name", nullable = false, length = 100)
    private String Aname;
    
    @Column(name = "agent_age")
    private int Aage;
    
    @Column(name = "agent_phone", length = 15)
    private String Aphone;
    
    @Column(name = "agent_password", nullable = false)
    private String Apassword;
    
    @Column(name = "agent_gender", length = 10)
    private String Agender;

    public AgentModel() {}

    public AgentModel(int Aid, String Aname, int Aage, String Aphone, String Apassword, String Agender) {
        this.Aid = Aid;
        this.Aname = Aname;
        this.Aage = Aage;
        this.Aphone = Aphone;
        this.Apassword = Apassword;
        this.Agender = Agender;
    }

    // Getters and Setters
    public int getAid() { return Aid; }
    public void setAid(int Aid) { this.Aid = Aid; }
    
    public String getAname() { return Aname; }
    public void setAname(String Aname) { this.Aname = Aname; }
    
    public int getAage() { return Aage; }
    public void setAage(int Aage) { this.Aage = Aage; }
    
    public String getAphone() { return Aphone; }
    public void setAphone(String Aphone) { this.Aphone = Aphone; }
    
    public String getApassword() { return Apassword; }
    public void setApassword(String Apassword) { this.Apassword = Apassword; }
    
    public String getAgender() { return Agender; }
    public void setAgender(String Agender) { this.Agender = Agender; }
}