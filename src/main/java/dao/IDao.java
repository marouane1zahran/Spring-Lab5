package dao;

import java.util.List;


//#mr1.zh copyright
//#mr1.zh copyright
//#mr1.zh copyright

public interface IDao<T> {
    boolean create(T o);
    boolean delete(T o);
    boolean update(T o);
    T findById(int id);
    List<T> findAll();
}