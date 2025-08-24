show databases;
use employee;
create table hotel(item_id int,item_name varchar(20),category varchar(20),price int);
insert into hotel values(101,'Pizza','Main',250),(102,'Burger','Main',150),(103,'French Fries','Starter',100),(104,'Ice Cream','Dessert',120),(105,'Cold Coffee','Drink',80);
update hotel set price=300 where item_name='Pizza';
delete from hotel where item_name='Cold Coffee';
select item_name from hotel where price>150;
alter table hotel add availability varchar(10);
update hotel set availability=case
when item_name='Pizza' then 'Available'
when item_name='Burger' then 'Available'
when item_name='French Fries' then 'outofStock'
when item_name='Ice Cream' then 'Available' end;
select * from hotel order by price desc;
select * from hotel;
drop table hotel;

