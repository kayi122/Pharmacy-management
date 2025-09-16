package service.impl;

import dao.CompanyDao;
import model.CompanyModel;
import service.CompanyService;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;

public class CompanyServiceImpl extends UnicastRemoteObject implements CompanyService {
    private CompanyDao companyDao;
    
    public CompanyServiceImpl() throws RemoteException {
        super();
        this.companyDao = new CompanyDao();
    }
    
    @Override
    public boolean saveCompany(CompanyModel company) throws RemoteException {
        try {
            return companyDao.saveCompany(company);
        } catch (Exception e) {
            throw new RemoteException("Error saving company", e);
        }
    }
    
    @Override
    public boolean updateCompany(CompanyModel company) throws RemoteException {
        try {
            return companyDao.updateCompany(company);
        } catch (Exception e) {
            throw new RemoteException("Error updating company", e);
        }
    }
    
    @Override
    public boolean deleteCompany(int companyId) throws RemoteException {
        try {
            return companyDao.deleteCompany(companyId);
        } catch (Exception e) {
            throw new RemoteException("Error deleting company", e);
        }
    }
    
    @Override
    public CompanyModel getCompanyById(int companyId) throws RemoteException {
        try {
            return companyDao.getCompanyById(companyId);
        } catch (Exception e) {
            throw new RemoteException("Error retrieving company", e);
        }
    }
    
    @Override
    public List<CompanyModel> getAllCompanies() throws RemoteException {
        try {
            return companyDao.getAllCompanies();
        } catch (Exception e) {
            throw new RemoteException("Error retrieving all companies", e);
        }
    }
    
    @Override
    public List<CompanyModel> searchCompaniesByName(String name) throws RemoteException {
        try {
            return companyDao.searchCompaniesByName(name);
        } catch (Exception e) {
            throw new RemoteException("Error searching companies", e);
        }
    }
}