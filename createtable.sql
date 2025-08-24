create database dbname; 
show databases;
use dbname;
show tables;
create table studentdetails(id int,name varchar(20),department varchar(5),salary int);
insert into studentdetails values(1,'Naruto','Cse','25000'),(2,'Sasuke','Cse','35000'),(3,'sakura','IT','45000'),(4,'Rosy','Cse','253000');
select id,name from studentdetails;
delete from studentdetails where name='Naruto';
drop table studentdetails;
truncate table studentdetails;
select * from studentdetails;

