package tn.esprit.autoloc.service;

public interface IEntityDescriptor<T, K> {

    boolean check(T entity, boolean isNew);

    String getEntityName();

    K getId(T entity);

    void setFields(T source, T target);
}