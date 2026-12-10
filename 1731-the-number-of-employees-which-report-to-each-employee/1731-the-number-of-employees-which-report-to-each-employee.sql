# Write your MySQL query statement below
select e.employee_id,e.name,count(e1.employee_id) as reports_count,
round(avg(e1.age)) as average_age
from employees e
join employees e1 on e1.reports_to = e.employee_id
group by e.employee_id
order by e.employee_id;