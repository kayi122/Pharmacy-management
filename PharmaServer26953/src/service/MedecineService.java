package service;

import model.MedecineModel;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface MedecineService extends Remote {
    boolean saveMedicine(MedecineModel medicine) throws RemoteException;
    boolean updateMedicine(MedecineModel medicine) throws RemoteException;
    boolean deleteMedicine(int medicineId) throws RemoteException;
    MedecineModel getMedicineById(int medicineId) throws RemoteException;
    List<MedecineModel> getAllMedicines() throws RemoteException;
    List<MedecineModel> searchMedicinesByName(String name) throws RemoteException;
    List<MedecineModel> getMedicinesByCompany(String companyName) throws RemoteException;
}