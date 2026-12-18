--liquibase formatted sql

--changeset student:002-add-product-archived
alter table products
    add column archived boolean not null default false;

--rollback alter table products drop column archived;