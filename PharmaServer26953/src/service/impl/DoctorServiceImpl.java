package service.impl;

import dao.DoctorDao;
import model.DoctorModel;
import service.DoctorService;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;

public class DoctorServiceImpl extends UnicastRemoteObject implements DoctorService {
    private DoctorDao doctorDao;
    
    public DoctorServiceImpl() throws RemoteException {
        super();
        this.doctorDao = new DoctorDao();
    }
    
    @Override
    public boolean saveDoctor(DoctorModel doctor) throws RemoteException {
        try {
            return doctorDao.saveDoctor(doctor);
        } catch (Exception e) {
            throw new RemoteException("Error saving doctor", e);
        }
    }
    
    @Override
    public boolean updateDoctor(DoctorModel doctor) throws RemoteException {
        try {
            return doctorDao.updateDoctor(doctor);
        } catch (Exception e) {
            throw new RemoteException("Error updating doctor", e);
        }
    }
    
    @Override
    public boolean deleteDoctor(int doctorId) throws RemoteException {
        try {
            return doctorDao.deleteDoctor(doctorId);
        } catch (Exception e) {
            throw new RemoteException("Error deleting doctor", e);
        }
    }
    
    @Override
    public DoctorModel getDoctorById(int doctorId) throws RemoteException {
        try {
            return doctorDao.getDoctorById(doctorId);
        } catch (Exception e) {
            throw new RemoteException("Error retrieving doctor", e);
        }
    }
    
    @Override
    public List<DoctorModel> getAllDoctors() throws RemoteException {
        try {
            return doctorDao.getAllDoctors();
        } catch (Exception e) {
            throw new RemoteException("Error retrieving all doctors", e);
        }
    }
    
    @Override
    public List<DoctorModel> getDoctorsBySpecialization(String specialization) throws RemoteException {
        try {
            return doctorDao.getDoctorsBySpecialization(specialization);
        } catch (Exception e) {
            throw new RemoteException("Error retrieving doctors by specialization", e);
        }
    }
}