package service.impl;

import dao.MedecineDao;
import model.MedecineModel;
import service.MedecineService;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;

public class MedecineServiceImpl extends UnicastRemoteObject implements MedecineService {
    private MedecineDao medecineDao;
    
    public MedecineServiceImpl() throws RemoteException {
        super();
        this.medecineDao = new MedecineDao();
    }
    
    @Override
    public boolean saveMedicine(MedecineModel medicine) throws RemoteException {
        try {
            return medecineDao.saveMedicine(medicine);
        } catch (Exception e) {
            throw new RemoteException("Error saving medicine", e);
        }
    }
    
    @Override
    public boolean updateMedicine(MedecineModel medicine) throws RemoteException {
        try {
            return medecineDao.updateMedicine(medicine);
        } catch (Exception e) {
            throw new RemoteException("Error updating medicine", e);
        }
    }
    
    @Override
    public boolean deleteMedicine(int medicineId) throws RemoteException {
        try {
            return medecineDao.deleteMedicine(medicineId);
        } catch (Exception e) {
            throw new RemoteException("Error deleting medicine", e);
        }
    }
    
    @Override
    public MedecineModel getMedicineById(int medicineId) throws RemoteException {
        try {
            return medecineDao.getMedicineById(medicineId);
        } catch (Exception e) {
            throw new RemoteException("Error retrieving medicine", e);
        }
    }
    
    @Override
    public List<MedecineModel> getAllMedicines() throws RemoteException {
        try {
            return medecineDao.getAllMedicines();
        } catch (Exception e) {
            throw new RemoteException("Error retrieving all medicines", e);
        }
    }
    
    @Override
    public List<MedecineModel> searchMedicinesByName(String name) throws RemoteException {
        try {
            return medecineDao.searchMedicinesByName(name);
        } catch (Exception e) {
            throw new RemoteException("Error searching medicines", e);
        }
    }
    
    @Override
    public List<MedecineModel> getMedicinesByCompany(String companyName) throws RemoteException {
        try {
            return medecineDao.getMedicinesByCompany(companyName);
        } catch (Exception e) {
            throw new RemoteException("Error retrieving medicines by company", e);
        }
    }
}