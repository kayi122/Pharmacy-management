package model;

import java.io.Serializable;
//import javax.persistence.*;

/**
 * @author USER
 */
public class AgentModel implements Serializable {
    private static final long serialVersionUID = 1L;
    private int Aid;
    
    private String Aname;
    
    private int Aage;
    
    private String Aphone;
    
    private String Apassword;
    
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