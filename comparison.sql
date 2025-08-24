create database opeartor;
show databases;
use dbname;
show tables;
create table one(id int,name varchar(20),department varchar(5),salary int);
insert into one values(1,'Naruto','Cse','25000'),(2,'Sasuke','Cse','35000'),(3,'sakura','IT','45000'),(4,'Rosy','Cse','253000');
select * from one where id=3;
select * from one;
select * from one where id>1;
select * from one where id>=1;
select * from one where id<2;
select * from one where id<=2;
select * from one where department!='Cse';
select * from one where id>1 and department='cse';
select * from one where id>1 or department='cse';
select * from one where not department ='Cse';
select * from one where department!='Cse';
select * from one where salary between 20000 and 40000;
alter table one add employ int ;
update one set employ=case
when id=1 then 11
when id=2 then 22
when id=3 then 33 when id=4 then 44 end;
select * from one where employ in(11,22);
select * from one where name like 's%';
select * from one where name like '%o';
select * from one where name like '_a%';
select * from one;
drop table one;



