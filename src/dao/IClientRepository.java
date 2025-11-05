package dao;

import entities.Client;
import exception.RepositoryException;

public interface IClientRepository extends IRepository<Client> {
	/**
	 * @param id
	 * @throws RepositoryException
	 */
	void desactivateClient(int id) throws RepositoryException;
}
