package dao;

import entities.User;

public interface Responsables extends IRepository<User> {

	void creerUtilisateur();

	void statistiqueClient();

	void statistiqueAbonnement();
}
