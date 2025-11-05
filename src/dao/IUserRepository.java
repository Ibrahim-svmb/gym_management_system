package dao;

import entities.User;
import exception.RepositoryException;

public interface IUserRepository extends IRepository<User>{
	/**
	 * @param id
	 * @throws RepositoryException
	 */
	void activateUser(int id) throws RepositoryException;

	void desactivateUser(int id) throws RepositoryException;
}
